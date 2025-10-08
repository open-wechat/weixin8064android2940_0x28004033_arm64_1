package com.tencent.mm.plugin.webview.webcompt;

/* loaded from: classes6.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f177748d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f177749e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f177750f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f177751g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(f1 f1Var, String str, String str2, String str3) {
        super(0);
        this.f177748d = f1Var;
        this.f177749e = str;
        this.f177750f = str2;
        this.f177751g = str3;
    }

    @Override // di5.a
    public Object invoke() {
        f1 f1Var = this.f177748d;
        com.tencent.mm.plugin.appbrand.jsruntime.r rVarF = f1Var.f(this.f177749e);
        if (rVarF != null) {
            f1Var.h(rVarF, "WeixinWebCompt._dispatch('" + this.f177750f + "', " + this.f177751g + ')');
        }
        return oh5.f0.f319900a;
    }
}
