package hy2;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* loaded from: classes6.dex */
public abstract class c {
    public static final void a(Context context, File patchDir) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(context, "<this>");
        kotlin.jvm.internal.o.g(patchDir, "patchDir");
        File cacheDir = context.getCacheDir();
        kotlin.jvm.internal.o.f(cacheDir, "getCacheDir(...)");
        File fileG = ai5.q.g(ai5.q.g(cacheDir, "broken-tinker"), "broken.archive");
        File parentFile = fileG.getParentFile();
        if (parentFile != null) {
            if (!parentFile.isDirectory()) {
                parentFile.delete();
            }
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
        }
        ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(fileG));
        try {
            vk5.f fVar = new vk5.f((vk5.g) vk5.d0.h(new ai5.l(patchDir, ai5.m.f3722d), b.f265622d));
            while (fVar.hasNext()) {
                File file = (File) fVar.next();
                String strH = ai5.q.h(file, patchDir);
                String separator = File.separator;
                kotlin.jvm.internal.o.f(separator, "separator");
                zipOutputStream.putNextEntry(new ZipEntry(patchDir.getName() + '/' + wk5.i0.r(strH, separator, "/", false)));
                InputStream fileInputStream = new FileInputStream(file);
                BufferedInputStream bufferedInputStream = fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192);
                try {
                    ai5.a.b(bufferedInputStream, zipOutputStream, 0, 2, null);
                    ai5.b.a(bufferedInputStream, null);
                    zipOutputStream.closeEntry();
                } finally {
                }
            }
            ai5.b.a(zipOutputStream, null);
        } finally {
        }
    }
}
