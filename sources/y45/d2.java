package y45;

import android.content.Context;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public abstract class d2 {
    public static MMWebView a(Context context) {
        com.tencent.mm.sdk.platformtools.m2.j("MMWebView", "TRACE_ORDER:MMWebView.java", null);
        CopyOnWriteArrayList copyOnWriteArrayList = MMWebView.E;
        WebView.H0(context, com.tencent.xweb.f1.WV_KIND_PINUS, com.tencent.mm.sdk.platformtools.a3.q() ? "mm" : "tools", null);
        return new MMWebView(context, null);
    }

    public static MMWebView b(Context context) {
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MMWebView", "TRACE_ORDER:MMWebView.java", null);
            CopyOnWriteArrayList copyOnWriteArrayList = MMWebView.E;
            WebView.H0(context, com.tencent.xweb.f1.WV_KIND_PINUS, com.tencent.mm.sdk.platformtools.a3.q() ? "mm" : "tools", null);
            return new MMWebView(context, null, 0, com.tencent.xweb.f1.WV_KIND_SYS);
        } catch (Exception unused) {
            return null;
        }
    }
}
