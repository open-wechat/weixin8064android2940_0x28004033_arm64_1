package th4;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.ef0;

/* loaded from: classes6.dex */
public final class l extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f364608d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseWebSearchWebView f364609e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f364610f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar, BaseWebSearchWebView baseWebSearchWebView, c0 c0Var) {
        super(0);
        this.f364608d = nVar;
        this.f364609e = baseWebSearchWebView;
        this.f364610f = c0Var;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f364608d;
        FrameLayout frameLayout = nVar.f364616h;
        BaseWebSearchWebView baseWebSearchWebView = this.f364609e;
        frameLayout.addView(baseWebSearchWebView);
        if (!this.f364610f.f292771d) {
            ef0 ef0Var = nVar.f364613e;
            m2.j(nVar.f364615g, "start to load url %s", ef0Var.f398153g);
            baseWebSearchWebView.addJavascriptInterface(nVar.f364618m, "emojiWebSearchJSApi");
            baseWebSearchWebView.loadUrl(ef0Var.f398153g);
        }
        return f0.f319900a;
    }
}
