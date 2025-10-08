package gg5;

import android.app.AlertDialog;
import android.content.Context;
import android.net.Uri;
import com.tencent.xweb.WebView;
import java.io.File;

/* loaded from: classes6.dex */
public class e2 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        if (lVar != null && lVar.getWebView() != null) {
            WebView webView = lVar.getWebView();
            File externalCacheDir = context.getExternalCacheDir();
            File[] fileArrListFiles = externalCacheDir.listFiles();
            boolean z16 = true;
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                b1.g(context, "\u8bf7\u786e\u8ba4\u5e94\u7528\u6743\u9650\uff0c\u518d\u786e\u8ba4\u6307\u5b9a\u76ee\u5f55\u4e0b\u5b58\u5728\u6587\u4ef6", true);
            } else {
                String str = externalCacheDir.getAbsolutePath() + File.separator + "xweb_dump";
                try {
                    File[] fileArrListFiles2 = new File(str).listFiles();
                    if (fileArrListFiles2 == null || fileArrListFiles2.length == 0) {
                        b1.g(context, "xweb_dump\u76ee\u5f55\u4e0b\u6ca1\u6709.zip\u6587\u4ef6", true);
                    } else {
                        for (int i16 = 0; i16 < fileArrListFiles2.length; i16++) {
                            if (fileArrListFiles2[i16].getName().endsWith(".zip")) {
                                String absolutePath = fileArrListFiles2[i16].getAbsolutePath();
                                String name = fileArrListFiles2[i16].getName();
                                new AlertDialog.Builder(context).setTitle("\u63d0\u793a").setMessage("\u786e\u5b9a\u52a0\u8f7d:" + name + "?").setPositiveButton("\u786e\u5b9a", new wf5.k0(webView, str, absolutePath, name)).setNegativeButton("\u53d6\u6d88", new wf5.j0()).show();
                                break;
                            }
                        }
                        b1.g(context, "xweb_dump\u76ee\u5f55\u4e0b\u6ca1\u6709.zip\u6587\u4ef6", true);
                    }
                } catch (Exception unused) {
                    b1.g(context, "\u6ca1\u6709\u627e\u5230xweb_dump\u76ee\u5f55", true);
                }
            }
            z16 = false;
            if (z16) {
                return wf5.a.b();
            }
        }
        return wf5.a.a();
    }
}
