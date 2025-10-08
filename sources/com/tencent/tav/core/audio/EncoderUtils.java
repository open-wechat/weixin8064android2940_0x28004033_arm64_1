package com.tencent.tav.core.audio;

import com.tencent.tav.decoder.logger.Logger;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes11.dex */
class EncoderUtils {
    private static final int FREQ_IDX = 4;
    public static final int INDEX_START = 1;
    private static final int PROFILE = 2;

    public static void addADTStoPacket(byte[] bArr, int i16) {
        byte[] bArrGenerateADTSHeader = generateADTSHeader(bArr.length, i16);
        System.arraycopy(bArrGenerateADTSHeader, 0, bArr, 0, bArrGenerateADTSHeader.length);
    }

    public static void close(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Throwable unused) {
        }
    }

    public static void deleteAllTmpFiles(String str, int i16, String str2) {
        Logger.d("EncoderUtils", "deleteAllTmpFiles " + i16 + " sessionId = " + str2);
        for (int i17 = 1; i17 <= i16; i17++) {
            File file = new File(getAudioOutSaveFilePath(str, i17, str2));
            Logger.d("EncoderUtils", "delete file " + file.getAbsolutePath() + " deleteResult = " + file.delete());
        }
    }

    public static byte[] generateADTSHeader(int i16, int i17) {
        return new byte[]{-1, -7, (byte) ((i17 >> 2) + 80), (byte) (((i17 & 3) << 6) + (i16 >> 11)), (byte) ((i16 & 2047) >> 3), (byte) (((i16 & 7) << 5) + 31), -4};
    }

    public static String getAudioOutSaveFilePath(String str, int i16, String str2) {
        int iLastIndexOf = str.lastIndexOf(".");
        if (iLastIndexOf <= 0) {
            return str + "_" + str2 + "_" + i16;
        }
        return str.substring(0, iLastIndexOf) + "_" + str2 + "_" + i16 + str.substring(iLastIndexOf);
    }

    private static boolean isValidFile(File file) {
        return file.createNewFile() || (file.exists() && file.isFile());
    }

    public static boolean mergeAllFiles(String str, int i16, String str2) throws IOException {
        Logger.d("EncoderUtils", "mergeAllFiles " + i16 + " sessionId = " + str2);
        try {
            File file = new File(str);
            file.delete();
            if (!isValidFile(file)) {
                return false;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            for (int i17 = 1; i17 <= i16; i17++) {
                randomAccessFile.write(readFromFile(getAudioOutSaveFilePath(str, i17, str2)));
            }
            close(randomAccessFile);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static byte[] readFromFile(String str) {
        FileInputStream fileInputStream = new FileInputStream(str);
        try {
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            return bArr;
        } finally {
            close(fileInputStream);
        }
    }
}
