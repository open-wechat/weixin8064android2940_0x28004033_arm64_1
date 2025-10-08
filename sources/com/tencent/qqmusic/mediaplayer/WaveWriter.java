package com.tencent.qqmusic.mediaplayer;

import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes11.dex */
public class WaveWriter {
    private static final int OUTPUT_STREAM_BUFFER = 16384;
    private static final String TAG = "WaveWriter";
    private int mBytesWritten = 0;
    private int mChannels;
    private File mOutFile;
    private BufferedOutputStream mOutStream;
    private int mSampleBits;
    private int mSampleRate;
    private ByteArrayOutputStream mTmpStream;

    public WaveWriter(String str, String str2, int i16, int i17, int i18) {
        this.mOutFile = new File(str + File.separator + str2);
        this.mSampleRate = i16;
        this.mChannels = i17;
        this.mSampleBits = i18;
    }

    private short[] interpolate(int i16, int i17, short[] sArr) {
        if (i16 == i17) {
            return sArr;
        }
        int iRound = Math.round((sArr.length / i16) * i17);
        float length = iRound / sArr.length;
        short[] sArr2 = new short[iRound];
        for (int i18 = 0; i18 < iRound; i18++) {
            int i19 = (int) (i18 / length);
            int length2 = i19 + 1;
            if (length2 >= sArr.length) {
                length2 = sArr.length - 1;
            }
            short s16 = sArr[length2];
            short s17 = sArr[i19];
            sArr2[i18] = (short) (((s16 - s17) * (r2 - i19)) + s17);
        }
        return sArr2;
    }

    private byte[] reSample(byte[] bArr, int i16, int i17, int i18) {
        byte[] bArr2;
        int i19 = i16 / 8;
        if (i19 <= 0) {
            return null;
        }
        int length = bArr.length / i19;
        short[] sArr = new short[length];
        int i26 = 0;
        int i27 = 0;
        for (int i28 = 0; i28 < length; i28++) {
            int i29 = 0;
            short s16 = 0;
            while (i29 < i19) {
                s16 = (short) (((short) ((bArr[i27] & 255) << (i29 * 8))) | s16);
                i29++;
                i27++;
            }
            sArr[i28] = s16;
        }
        short[] sArrInterpolate = interpolate(i17, i18, sArr);
        int length2 = sArrInterpolate.length;
        if (i19 == 1) {
            bArr2 = new byte[length2];
            while (i26 < length2) {
                bArr2[i26] = (byte) sArrInterpolate[i26];
                i26++;
            }
        } else {
            bArr2 = new byte[length2 * 2];
            while (i26 < sArrInterpolate.length) {
                int i36 = i26 * 2;
                short s17 = sArrInterpolate[i26];
                bArr2[i36] = (byte) (s17 & 255);
                bArr2[i36 + 1] = (byte) ((s17 >> 8) & 255);
                i26++;
            }
        }
        this.mSampleRate = i18;
        return bArr2;
    }

    private static void writeUnsignedShortLE(ByteArrayOutputStream byteArrayOutputStream, short s16) {
        byteArrayOutputStream.write(s16);
        byteArrayOutputStream.write(s16 >> 8);
    }

    private void writeWaveHeader() throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.mOutFile, "rw");
        randomAccessFile.seek(0L);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        int i16 = (this.mSampleBits + 7) / 8;
        try {
            dataOutputStream.writeBytes("RIFF");
            dataOutputStream.writeInt(Integer.reverseBytes(this.mBytesWritten + 36));
            dataOutputStream.writeBytes("WAVE");
            dataOutputStream.writeBytes("fmt ");
            dataOutputStream.writeInt(Integer.reverseBytes(16));
            dataOutputStream.writeShort(Short.reverseBytes((short) 1));
            dataOutputStream.writeShort(Short.reverseBytes((short) this.mChannels));
            dataOutputStream.writeInt(Integer.reverseBytes(this.mSampleRate));
            dataOutputStream.writeInt(Integer.reverseBytes(this.mSampleRate * this.mChannels * i16));
            dataOutputStream.writeShort(Short.reverseBytes((short) (this.mChannels * i16)));
            dataOutputStream.writeShort(Short.reverseBytes((short) this.mSampleBits));
            dataOutputStream.writeBytes("data");
            dataOutputStream.writeInt(Integer.reverseBytes(this.mBytesWritten));
            byteArrayOutputStream.flush();
            randomAccessFile.write(byteArrayOutputStream.toByteArray());
        } finally {
            byteArrayOutputStream.close();
            dataOutputStream.close();
            randomAccessFile.close();
        }
    }

    public byte[] changeStereoToMono(byte[] bArr) {
        int i16 = this.mChannels;
        if (i16 != 2) {
            return bArr;
        }
        int i17 = this.mSampleBits / 8;
        long length = (bArr.length / i16) / i17;
        byte[] bArr2 = new byte[(int) (i17 * length)];
        for (int i18 = 0; i18 < length; i18++) {
            for (int i19 = 0; i19 < i17; i19++) {
                int i26 = this.mChannels;
                bArr2[(i18 * i17) + i19] = (byte) ((bArr[((i18 * i26) * i17) + i19] + bArr[(((i26 * i18) + 1) * i17) + i19]) / 2);
            }
        }
        this.mChannels = 1;
        return bArr2;
    }

    public void closeWaveFile() throws IOException {
        BufferedOutputStream bufferedOutputStream = this.mOutStream;
        if (bufferedOutputStream != null) {
            bufferedOutputStream.flush();
            this.mOutStream.close();
        }
        ByteArrayOutputStream byteArrayOutputStream = this.mTmpStream;
        if (byteArrayOutputStream != null) {
            byteArrayOutputStream.flush();
            this.mTmpStream.close();
        }
        writeWaveHeader();
    }

    public boolean createWaveFile() throws IOException {
        if (this.mOutFile.exists()) {
            this.mOutFile.delete();
        }
        this.mOutFile.getParentFile().mkdirs();
        if (!this.mOutFile.createNewFile()) {
            return false;
        }
        this.mOutStream = new BufferedOutputStream(new FileOutputStream(this.mOutFile), 16384);
        this.mTmpStream = new ByteArrayOutputStream();
        this.mOutStream.write(new byte[44]);
        return true;
    }

    public int getChannels() {
        return this.mChannels;
    }

    public boolean reSampler() {
        try {
            byte[] bArrReSample = reSample(this.mTmpStream.toByteArray(), this.mSampleBits, this.mSampleRate, 8000);
            if (bArrReSample == null) {
                return false;
            }
            Logger.d(TAG, "mTmpStream length = " + this.mTmpStream.toByteArray().length);
            byte[] bArrChangeStereoToMono = changeStereoToMono(bArrReSample);
            Logger.d(TAG, "monoData length = " + bArrChangeStereoToMono.length);
            byte[] bArrReSample2 = reSample(bArrChangeStereoToMono, this.mSampleBits, 8000, 4000);
            if (bArrReSample2 == null) {
                return false;
            }
            Logger.d(TAG, "resultData length = " + bArrReSample2.length);
            this.mBytesWritten = bArrReSample2.length;
            this.mOutStream.write(bArrReSample2);
            return true;
        } catch (Throwable th6) {
            Logger.e(TAG, th6);
            return false;
        }
    }

    public boolean reSamplerTo8K() {
        try {
            byte[] bArrReSample = reSample(this.mTmpStream.toByteArray(), this.mSampleBits, this.mSampleRate, 8000);
            if (bArrReSample == null) {
                return false;
            }
            Logger.d(TAG, "mTmpStream length = " + this.mTmpStream.toByteArray().length);
            byte[] bArrChangeStereoToMono = changeStereoToMono(bArrReSample);
            Logger.d(TAG, "resultData length = " + bArrChangeStereoToMono.length);
            this.mBytesWritten = bArrChangeStereoToMono.length;
            this.mOutStream.write(bArrChangeStereoToMono);
            return true;
        } catch (Throwable th6) {
            Logger.e(TAG, th6);
            return false;
        }
    }

    public void setSampleByte(int i16) {
        this.mSampleBits = i16;
    }

    public void write(short[] sArr, int i16, int i17) {
        if (i16 > i17) {
            throw new IndexOutOfBoundsException(String.format("offset %d is greater than length %d", Integer.valueOf(i16), Integer.valueOf(i17)));
        }
        while (i16 < i17) {
            writeUnsignedShortLE(this.mTmpStream, sArr[i16]);
            this.mBytesWritten += 2;
            i16++;
        }
    }

    public void writeDone() throws IOException {
        try {
            this.mOutStream.write(this.mTmpStream.toByteArray());
        } catch (IOException e16) {
            Logger.e(TAG, e16);
        }
    }

    public void write(short[] sArr, short[] sArr2, int i16, int i17) {
        if (this.mChannels != 2) {
            return;
        }
        if (i16 > i17) {
            throw new IndexOutOfBoundsException(String.format("offset %d is greater than length %d", Integer.valueOf(i16), Integer.valueOf(i17)));
        }
        while (i16 < i17) {
            writeUnsignedShortLE(this.mTmpStream, sArr[i16]);
            writeUnsignedShortLE(this.mTmpStream, sArr2[i16]);
            this.mBytesWritten += 4;
            i16++;
        }
    }

    public WaveWriter(File file, int i16, int i17, int i18) {
        this.mOutFile = file;
        this.mSampleRate = i16;
        this.mChannels = i17;
        this.mSampleBits = i18;
    }
}
