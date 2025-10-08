package ne5;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.zip.GZIPInputStream;

/* loaded from: classes10.dex */
public abstract class a {
    public static int a(RandomAccessFile randomAccessFile, File file, File file2, int i16) throws IOException {
        if (randomAccessFile == null || randomAccessFile.length() <= 0) {
            return 3;
        }
        if (file == null) {
            return 4;
        }
        if (file2 == null || file2.length() <= 0) {
            return 2;
        }
        int length = (int) file2.length();
        byte[] bArr = new byte[length];
        FileInputStream fileInputStream = new FileInputStream(file2);
        try {
            b.a(fileInputStream, bArr, 0, length);
            fileInputStream.close();
            int length2 = (int) randomAccessFile.length();
            if (length2 <= 0) {
                return 3;
            }
            if (length > 0) {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr, 0, length));
                dataInputStream.skip(8L);
                long j16 = dataInputStream.readLong();
                long j17 = dataInputStream.readLong();
                int i17 = (int) dataInputStream.readLong();
                dataInputStream.close();
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr, 0, length);
                byteArrayInputStream.skip(32L);
                DataInputStream dataInputStream2 = new DataInputStream(new GZIPInputStream(byteArrayInputStream));
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArr, 0, length);
                int i18 = length2;
                byteArrayInputStream2.skip(j16 + 32);
                GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream2);
                ByteArrayInputStream byteArrayInputStream3 = new ByteArrayInputStream(bArr, 0, length);
                byteArrayInputStream3.skip(j17 + j16 + 32);
                GZIPInputStream gZIPInputStream2 = new GZIPInputStream(byteArrayInputStream3);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    int[] iArr = new int[3];
                    int i19 = 0;
                    int i26 = 0;
                    while (i19 < i17) {
                        for (int i27 = 0; i27 <= 2; i27++) {
                            iArr[i27] = dataInputStream2.readInt();
                        }
                        int i28 = iArr[0];
                        if (i19 + i28 > i17) {
                            fileOutputStream.close();
                        } else {
                            byte[] bArr2 = new byte[i28];
                            if (b.a(gZIPInputStream, bArr2, 0, i28)) {
                                int i29 = iArr[0];
                                byte[] bArr3 = new byte[i29];
                                if (randomAccessFile.read(bArr3, 0, i29) < iArr[0]) {
                                    fileOutputStream.close();
                                } else {
                                    int i36 = 0;
                                    while (i36 < iArr[0]) {
                                        int i37 = i26 + i36;
                                        int i38 = i18;
                                        if (i37 >= 0 && i37 < i38) {
                                            bArr2[i36] = (byte) (bArr2[i36] + bArr3[i36]);
                                        }
                                        i36++;
                                        i18 = i38;
                                    }
                                    int i39 = i18;
                                    fileOutputStream.write(bArr2);
                                    int i46 = iArr[0];
                                    int i47 = i19 + i46;
                                    int i48 = i26 + i46;
                                    int i49 = iArr[1];
                                    if (i47 + i49 > i17) {
                                        fileOutputStream.close();
                                    } else {
                                        byte[] bArr4 = new byte[i49];
                                        if (b.a(gZIPInputStream2, bArr4, 0, i49)) {
                                            fileOutputStream.write(bArr4);
                                            fileOutputStream.flush();
                                            i19 = i47 + iArr[1];
                                            i26 = i48 + iArr[2];
                                            randomAccessFile.seek(i26);
                                            i18 = i39;
                                        } else {
                                            fileOutputStream.close();
                                        }
                                    }
                                }
                            } else {
                                fileOutputStream.close();
                            }
                        }
                        randomAccessFile.close();
                        fileOutputStream.close();
                    }
                    dataInputStream2.close();
                    gZIPInputStream.close();
                    gZIPInputStream2.close();
                    return 1;
                } finally {
                    randomAccessFile.close();
                    fileOutputStream.close();
                }
            }
            return 2;
        } catch (Throwable th6) {
            fileInputStream.close();
            throw th6;
        }
    }
}
