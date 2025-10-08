package c5;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* loaded from: classes11.dex */
public abstract class c {
    public static byte[] a(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th6) {
            deflater.end();
            throw th6;
        }
    }

    public static byte[] b(InputStream inputStream, int i16) throws IOException {
        byte[] bArr = new byte[i16];
        int i17 = 0;
        while (i17 < i16) {
            int i18 = inputStream.read(bArr, i17, i16 - i17);
            if (i18 < 0) {
                throw new IllegalStateException("Not enough bytes to read: " + i16);
            }
            i17 += i18;
        }
        return bArr;
    }

    public static byte[] c(InputStream inputStream, int i16, int i17) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i17];
            byte[] bArr2 = new byte[2048];
            int i18 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i18 < i16) {
                int i19 = inputStream.read(bArr2);
                if (i19 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i16 + " bytes");
                }
                inflater.setInput(bArr2, 0, i19);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i17 - iInflate);
                    i18 += i19;
                } catch (DataFormatException e16) {
                    throw new IllegalStateException(e16.getMessage());
                }
            }
            if (i18 == i16) {
                if (inflater.finished()) {
                    return bArr;
                }
                throw new IllegalStateException("Inflater did not finish");
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i16 + " actual=" + i18);
        } finally {
            inflater.end();
        }
    }

    public static long d(InputStream inputStream, int i16) throws IOException {
        byte[] bArrB = b(inputStream, i16);
        long j16 = 0;
        for (int i17 = 0; i17 < i16; i17++) {
            j16 += (bArrB[i17] & 255) << (i17 * 8);
        }
        return j16;
    }

    public static int e(InputStream inputStream) {
        return (int) d(inputStream, 2);
    }

    public static void f(OutputStream outputStream, long j16, int i16) throws IOException {
        byte[] bArr = new byte[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            bArr[i17] = (byte) ((j16 >> (i17 * 8)) & 255);
        }
        outputStream.write(bArr);
    }

    public static void g(OutputStream outputStream, int i16) throws IOException {
        f(outputStream, i16, 2);
    }
}
