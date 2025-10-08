package tr4;

import ai5.l;
import ai5.m;
import ai5.q;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.jvm.internal.o;
import vk5.d0;
import wk5.i0;

/* loaded from: classes6.dex */
public abstract class b {
    public static final File a(File dir) throws IOException {
        o.g(dir, "dir");
        File file = new File(vj0.b.h0());
        if (!file.isDirectory()) {
            return null;
        }
        List<File> listV = d0.v(d0.h(new l(file, m.f3722d), a.f366754d));
        if (listV.isEmpty()) {
            return null;
        }
        if (!dir.exists()) {
            dir.mkdirs();
        } else if (!dir.isDirectory()) {
            throw new IOException(dir.getAbsolutePath() + " is not a directory");
        }
        File fileG = q.g(dir, "wechat-logs.zip");
        try {
            OutputStream fileOutputStream = new FileOutputStream(fileG);
            ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream instanceof BufferedOutputStream ? (BufferedOutputStream) fileOutputStream : new BufferedOutputStream(fileOutputStream, 8192));
            try {
                for (File file2 : listV) {
                    ZipEntry zipEntry = new ZipEntry(i0.s(q.h(file2, file), File.separatorChar, '/', false, 4, null));
                    zipEntry.setMethod(8);
                    zipOutputStream.putNextEntry(zipEntry);
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    try {
                        ai5.a.b(fileInputStream, zipOutputStream, 0, 2, null);
                        ai5.b.a(fileInputStream, null);
                        zipOutputStream.closeEntry();
                    } finally {
                    }
                }
                ai5.b.a(zipOutputStream, null);
                return fileG;
            } finally {
            }
        } catch (Throwable th6) {
            if (fileG.exists()) {
                fileG.delete();
            }
            throw th6;
        }
    }
}
