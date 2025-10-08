package com.tencent.liteav.base.util;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes8.dex */
public final class e {
    public static long a(File file, int i16) {
        long jA = 0;
        if (i16 <= 0) {
            return 0L;
        }
        try {
            for (File file2 : file.listFiles()) {
                jA += file2.isDirectory() ? a(file2, i16 - 1) : file2.length();
            }
        } catch (Exception e16) {
            LiteavLog.i("FileUtil", "getFolderSize exception " + e16.toString());
        }
        return jA;
    }

    public static void a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int i16 = inputStream.read(bArr);
            if (i16 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i16);
            }
        }
    }

    public static void a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
