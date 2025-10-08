package ik4;

import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f270648d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f270649e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f270650f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(x xVar, String str, JSONObject jSONObject) {
        super(0);
        this.f270648d = xVar;
        this.f270649e = str;
        this.f270650f = jSONObject;
    }

    @Override // di5.a
    public Object invoke() {
        BaseWebSearchWebView webView;
        b bVarJ = this.f270648d.j();
        if (bVarJ != null && (webView = bVarJ.getWebView()) != null) {
            vh4.l0.f381858a.a(webView, this.f270649e, this.f270650f);
        }
        return oh5.f0.f319900a;
    }
}
