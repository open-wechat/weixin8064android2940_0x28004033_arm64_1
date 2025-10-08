package gg5;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class m3 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        if (context == null || context.getApplicationInfo() == null || context.getApplicationInfo().dataDir == null) {
            w3.c("XWebCleaner", "clearAllVersion failed, context is null");
        } else {
            File file = new File(context.getApplicationInfo().dataDir);
            if (file.exists()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null) {
                    w3.c("XWebCleaner", "clearAllVersion failed, files is null");
                } else {
                    for (File file2 : fileArrListFiles) {
                        String name = file2.getName();
                        if (name.startsWith("app_xwalk_") && file2.isDirectory()) {
                            w3.f("XWebCleaner", "clearAllVersion, version:".concat(name));
                            int iE = d1.e(file2);
                            if (iE > 0) {
                                d1.h(iE);
                            }
                            v.h(file2.getAbsolutePath());
                        }
                        if (name.equals("app_xweb_data") && file2.isDirectory()) {
                            File[] fileArrListFiles2 = file2.listFiles();
                            if (fileArrListFiles2 == null) {
                                w3.c("XWebCleaner", "clearAllVersion, subFiles is null");
                            } else {
                                for (File file3 : fileArrListFiles2) {
                                    String name2 = file3.getName();
                                    if (name2.startsWith("xweb_") && file3.isDirectory()) {
                                        w3.f("XWebCleaner", "clearAllVersion, version:".concat(name2));
                                        int iE2 = d1.e(file3);
                                        if (iE2 > 0) {
                                            d1.h(iE2);
                                        }
                                        v.h(file3.getAbsolutePath());
                                    }
                                }
                            }
                        }
                    }
                    eg5.k kVar = XWalkEnvironment.f321767a;
                    o3.e(-1, null, "armeabi-v7a");
                    o3.e(-1, null, "arm64-v8a");
                }
            } else {
                w3.c("XWebCleaner", "clearAllVersion failed, dataDir not exist");
            }
        }
        return wf5.a.b();
    }
}
