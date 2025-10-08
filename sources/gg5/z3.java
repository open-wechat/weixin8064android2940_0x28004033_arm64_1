package gg5;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* loaded from: classes6.dex */
public abstract class z3 {
    public static void a(String str, String str2) {
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length <= 1) {
            return;
        }
        for (int i16 = 0; i16 < strArrSplit.length - 1; i16++) {
            str2 = str2 + strArrSplit[i16] + "/";
            File file = new File(str2);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
    }

    public static void b(ZipOutputStream zipOutputStream, File file, String str) throws IOException {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                if (file2 != null) {
                    if (file2.isDirectory()) {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(file.getName());
                        String str2 = File.separator;
                        sb6.append(str2);
                        sb6.append(file2.getName());
                        sb6.append(str2);
                        b(zipOutputStream, file2, sb6.toString());
                    } else {
                        b(zipOutputStream, file2, str);
                    }
                }
            }
            return;
        }
        byte[] bArr = new byte[2048];
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        zipOutputStream.putNextEntry(new ZipEntry(str + file.getName()));
        while (true) {
            int i16 = bufferedInputStream.read(bArr);
            if (i16 == -1) {
                bufferedInputStream.close();
                return;
            }
            zipOutputStream.write(bArr, 0, i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00e6 A[Catch: IOException -> 0x00e2, TRY_LEAVE, TryCatch #3 {IOException -> 0x00e2, blocks: (B:62:0x00db, B:66:0x00e6), top: B:72:0x00db }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(java.lang.String r9, java.lang.String r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gg5.z3.c(java.lang.String, java.lang.String):boolean");
    }

    public static boolean d(File[] fileArr, String str, int i16) throws IOException {
        StringBuilder sb6;
        ZipOutputStream zipOutputStream;
        boolean z16 = false;
        if (fileArr == null) {
            w3.g("ZipUtil", "zipFilesEx, fs is null");
            return false;
        }
        ZipOutputStream zipOutputStream2 = null;
        try {
            zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(str)));
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            zipOutputStream.setLevel(i16);
            for (File file : fileArr) {
                if (file != null && file.exists()) {
                    if (file.isDirectory()) {
                        b(zipOutputStream, file, file.getName() + File.separator);
                    } else {
                        b(zipOutputStream, file, "");
                    }
                }
            }
            z16 = true;
            zipOutputStream.flush();
            try {
                zipOutputStream.closeEntry();
                zipOutputStream.close();
            } catch (IOException e16) {
                e = e16;
                sb6 = new StringBuilder("zipFilesEx, error:");
                sb6.append(e);
                w3.c("ZipUtil", sb6.toString());
                return z16;
            }
        } catch (Throwable th7) {
            th = th7;
            zipOutputStream2 = zipOutputStream;
            try {
                w3.d("ZipUtil", "zipFilesEx, error", th);
                if (zipOutputStream2 != null) {
                    try {
                        zipOutputStream2.closeEntry();
                        zipOutputStream2.close();
                    } catch (IOException e17) {
                        e = e17;
                        sb6 = new StringBuilder("zipFilesEx, error:");
                        sb6.append(e);
                        w3.c("ZipUtil", sb6.toString());
                        return z16;
                    }
                }
                return z16;
            } catch (Throwable th8) {
                if (zipOutputStream2 != null) {
                    try {
                        zipOutputStream2.closeEntry();
                        zipOutputStream2.close();
                    } catch (IOException e18) {
                        w3.c("ZipUtil", "zipFilesEx, error:" + e18);
                    }
                }
                throw th8;
            }
        }
        return z16;
    }
}
