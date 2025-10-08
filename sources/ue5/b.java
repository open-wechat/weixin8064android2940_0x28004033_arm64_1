package ue5;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* loaded from: classes10.dex */
public class b extends a {
    @Override // ue5.a
    public int a(InputStream inputStream, InputStream inputStream2, File file) throws IOException {
        int i16;
        if (inputStream == null) {
            return 3;
        }
        if (file == null) {
            return 4;
        }
        if (inputStream2 == null) {
            return 2;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i17 = inputStream.read(bArr, 0, 8192);
            if (i17 == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i17);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        byte[] bArr2 = new byte[8192];
        while (true) {
            int i18 = inputStream2.read(bArr2, 0, 8192);
            if (i18 == -1) {
                break;
            }
            byteArrayOutputStream2.write(bArr2, 0, i18);
        }
        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
        int length = byteArray.length;
        int length2 = byteArray2.length;
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byteArray2, 0, length2));
        dataInputStream.skip(8L);
        long j16 = dataInputStream.readLong();
        long j17 = dataInputStream.readLong();
        int i19 = (int) dataInputStream.readLong();
        dataInputStream.close();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArray2, 0, length2);
        byteArrayInputStream.skip(32L);
        DataInputStream dataInputStream2 = new DataInputStream(new GZIPInputStream(byteArrayInputStream));
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(byteArray2, 0, length2);
        byteArrayInputStream2.skip(j16 + 32);
        GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream2);
        ByteArrayInputStream byteArrayInputStream3 = new ByteArrayInputStream(byteArray2, 0, length2);
        byteArrayInputStream3.skip(j17 + j16 + 32);
        GZIPInputStream gZIPInputStream2 = new GZIPInputStream(byteArrayInputStream3);
        byte[] bArr3 = new byte[i19];
        int[] iArr = new int[3];
        int i26 = 0;
        int i27 = 0;
        while (i26 < i19) {
            for (int i28 = 0; i28 <= 2; i28++) {
                iArr[i28] = dataInputStream2.readInt();
            }
            int i29 = iArr[0];
            if (i26 + i29 > i19) {
                throw new IOException("Corrupt by wrong patch file.");
            }
            if (!ne5.b.a(gZIPInputStream, bArr3, i26, i29)) {
                throw new IOException("Corrupt by wrong patch file.");
            }
            int i36 = 0;
            while (true) {
                i16 = iArr[0];
                if (i36 >= i16) {
                    break;
                }
                int i37 = i27 + i36;
                if (i37 >= 0 && i37 < length) {
                    int i38 = i26 + i36;
                    bArr3[i38] = (byte) (bArr3[i38] + byteArray[i37]);
                }
                i36++;
            }
            int i39 = i26 + i16;
            int i46 = i27 + i16;
            int i47 = iArr[1];
            if (i39 + i47 > i19) {
                throw new IOException("Corrupt by wrong patch file.");
            }
            if (!ne5.b.a(gZIPInputStream2, bArr3, i39, i47)) {
                throw new IOException("Corrupt by wrong patch file.");
            }
            i26 = i39 + iArr[1];
            i27 = i46 + iArr[2];
        }
        dataInputStream2.close();
        gZIPInputStream.close();
        gZIPInputStream2.close();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr3);
            return 1;
        } finally {
            fileOutputStream.close();
        }
    }
}
