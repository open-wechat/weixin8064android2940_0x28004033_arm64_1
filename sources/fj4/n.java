package fj4;

import ah0.v;
import com.tencent.mm.plugin.webview.ui.tools.newjsapi.g0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;
import wk5.i0;
import wq4.sz2;

/* loaded from: classes6.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f229851d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f229852e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f229853f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ sz2 f229854g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(h0 h0Var, p pVar, String str, sz2 sz2Var, Continuation continuation) {
        super(2, continuation);
        this.f229851d = h0Var;
        this.f229852e = pVar;
        this.f229853f = str;
        this.f229854g = sz2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f229851d, this.f229852e, this.f229853f, this.f229854g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n nVar = (n) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        nVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        p pVar = this.f229852e;
        String url = pVar.c().f171880a.getUrl();
        h0 h0Var = this.f229851d;
        h0Var.f292782d = url;
        boolean z16 = true;
        if (i0.n(this.f229853f, (String) h0Var.f292782d, true)) {
            StringBuilder sb6 = new StringBuilder("WebView-Trace Spa notify auth\uff1a");
            sz2 sz2Var = this.f229854g;
            sb6.append(sz2Var.f410298d);
            m2.j("MicroMsg.BizMpVideoInterceptor", sb6.toString(), null);
            pVar.c().f0().a(sz2Var.f410298d);
            gj4.m jsApiHandler = pVar.c().g0();
            kotlin.jvm.internal.o.g(jsApiHandler, "jsApiHandler");
            String str = com.tencent.mm.plugin.webview.ui.tools.newjsapi.h0.f176081e;
            if (str != null && str.length() != 0) {
                z16 = false;
            }
            if (z16) {
                m2.j("MicroMsg.JsApiDoAuthCurrentUrl", "lastCallBackID is null", null);
            } else {
                v.V(new g0(jsApiHandler, "doAuthCurrentUrl:ok"));
            }
        } else {
            m2.e("MicroMsg.BizMpVideoInterceptor", "WebView-Trace Spa auth host not match", null);
        }
        return f0.f319900a;
    }
}
