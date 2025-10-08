package gg5;

import android.content.Context;
import java.io.File;

/* loaded from: classes6.dex */
public abstract class v3 {
    public static boolean a(Context context, File file, boolean z16) {
        ig5.a aVar;
        if (file == null) {
            b1.g(context, "\u8bf7\u786e\u8ba4\u5e94\u7528\u6743\u9650\uff0c\u5728\u6743\u9650\u7ba1\u7406\u6253\u5f00\u5e94\u7528\u7684\u8bfb\u5199\u5b58\u50a8\u6743\u9650", z16);
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            b1.g(context, "\u8bf7\u786e\u8ba4\u5e94\u7528\u6743\u9650\uff0c\u518d\u786e\u8ba4\u6307\u5b9a\u76ee\u5f55\u4e0b\u5b58\u5728\u6587\u4ef6", z16);
            return false;
        }
        String str = file.getPath() + File.separator + "apkxwebtest";
        try {
            File[] fileArrListFiles2 = new File(str).listFiles();
            if (fileArrListFiles2 == null || fileArrListFiles2.length == 0) {
                b1.g(context, "\u76ee\u5f55(" + str + ")\u4e0b\u6ca1\u6709\u6587\u4ef6\uff0c\u8bf7\u786e\u8ba4\u5e94\u7528\u6743\u9650\uff0c\u5728\u6743\u9650\u7ba1\u7406\u6253\u5f00\u5e94\u7528\u7684\u8bfb\u5199\u5b58\u50a8\u6743\u9650", z16);
                return false;
            }
            for (File file2 : fileArrListFiles2) {
                if (file2.getName().endsWith(".zip")) {
                    aVar = ig5.a.ZIP;
                    w3.f("XWebLocalPackageInstaller", "loadPackageFromDir, found local zip package in apkxwebtest");
                } else if (file2.getName().endsWith(".7z")) {
                    aVar = ig5.a.SEVEN_ZIP;
                    w3.f("XWebLocalPackageInstaller", "loadPackageFromDir, found local 7zip package in apkxwebtest");
                } else {
                    aVar = null;
                }
                if (aVar != null) {
                    return b(context, file2.getAbsolutePath(), file2.getName(), aVar, z16);
                }
            }
            b1.g(context, "apkxwebtest\u76ee\u5f55\u4e0b\u6ca1\u6709 .zip\u6216.7z\u6587\u4ef6\uff0c\u8bf7\u5148\u6309\u6b65\u9aa4\u5c06\u5185\u6838\u5305\u4f20\u5165\u5230\u624b\u673a\u5185\u90e8\u5b58\u50a8\u4e2d", z16);
            return false;
        } catch (Exception unused) {
            b1.g(context, "\u6ca1\u6709\u627e\u5230\u76ee\u5f55(" + str + ")\uff0c\u8bf7\u786e\u8ba4\u5e94\u7528\u6743\u9650\uff0c\u5728\u6743\u9650\u7ba1\u7406\u6253\u5f00\u5e94\u7528\u7684\u8bfb\u5199\u5b58\u50a8\u6743\u9650", z16);
            return false;
        }
    }

    public static boolean b(Context context, String str, String str2, ig5.a aVar, boolean z16) {
        Integer numC;
        w3.f("XWebLocalPackageInstaller", "loadPackageFromFile, filePath:" + str + ", fileName:" + str2);
        eg5.d dVar = new eg5.d(str, str2, aVar);
        ig5.a aVar2 = ig5.a.SEVEN_ZIP;
        int i16 = dVar.f221244h;
        if (!v.d(str, aVar2 == aVar ? t3.c(i16) : t3.e(i16))) {
            b1.g(context, "\u5b89\u88c5\u5931\u8d25\uff0c\u5185\u6838\u6587\u4ef6\u62f7\u8d1d\u5931\u8d25", z16);
            return false;
        }
        try {
            numC = eg5.x.c(dVar);
        } catch (Exception e16) {
            b1.g(context, "\u5b89\u88c5\u5931\u8d25\uff0c\u5931\u8d25\u539f\u56e0\u770b\u65e5\u5fd7", z16);
            w3.d("XWebLocalPackageInstaller", "loadPackageFromFile, handle files fail, error", e16);
        }
        if (numC.intValue() == 0) {
            b1.g(context, "\u5b89\u88c5\u5185\u6838\u5305" + str2 + "\u6210\u529f", z16);
            return true;
        }
        b1.g(context, "\u5b89\u88c5\u5185\u6838\u5305" + str2 + "\u5931\u8d25\uff0c\u9519\u8bef\u7801=" + numC, z16);
        return false;
    }
}
