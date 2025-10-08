package vi4;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.WebViewTransHelper;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class e1 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ WebViewTransHelper f382837d;

    public e1(WebViewTransHelper webViewTransHelper) {
        this.f382837d = webViewTransHelper;
    }

    @Override // androidx.lifecycle.k0
    public final void onChanged(Object obj) {
        m2.j("MicroMsg.WebViewTransHelper", "liveDataMerger -> " + obj, null);
        boolean z16 = obj instanceof y;
        WebViewTransHelper webViewTransHelper = this.f382837d;
        if (z16) {
            Context context = webViewTransHelper.f171711d.getContext();
            kotlin.jvm.internal.o.d(context);
            if (obj != y.f382923e && obj != y.f382925g) {
                if (webViewTransHelper.c().f382876v.getValue() == y.f382924f) {
                    tw4.e1.B(context, context.getString(R.string.l6t), null, context.getString(R.string.lyh), context.getString(R.string.lyg), true, new h1(webViewTransHelper), null);
                    return;
                } else {
                    tw4.e1.r(context, context.getString(R.string.l6v), "");
                    return;
                }
            }
            webViewTransHelper.h(null);
        }
        WebViewTransHelper.a(webViewTransHelper);
    }
}
