package gg5;

import android.content.Context;
import android.net.Uri;
import java.io.File;

/* loaded from: classes6.dex */
public class f2 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        boolean z16 = true;
        boolean z17 = lVar != null;
        File externalCacheDir = context.getExternalCacheDir();
        File[] fileArrListFiles = externalCacheDir.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            b1.g(context, "\u8bf7\u786e\u8ba4\u5e94\u7528\u6743\u9650\uff0c\u518d\u786e\u8ba4\u6307\u5b9a\u76ee\u5f55\u4e0b\u5b58\u5728\u6587\u4ef6", z17);
            z16 = false;
        } else {
            String str = externalCacheDir.getAbsolutePath() + File.separator + "xweb_dump";
            v.h(str);
            w3.f("XWebSavePageHelper", "clearSavedPage, delete dir:" + str);
        }
        return !z16 ? wf5.a.a() : wf5.a.b();
    }
}
