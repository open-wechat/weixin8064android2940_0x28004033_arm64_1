package com.tencent.mm.plugin.webview.webcompt;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f177687d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.r f177688e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(f1 f1Var, com.tencent.mm.plugin.appbrand.jsruntime.r rVar) {
        super(1);
        this.f177687d = f1Var;
        this.f177688e = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        i0 ex5 = (i0) obj;
        kotlin.jvm.internal.o.g(ex5, "ex");
        StringBuilder sb6 = new StringBuilder("WeixinWebCompt.onError(");
        lf0.g gVar = new lf0.g();
        gVar.o("retCode", ex5.f177635d);
        gVar.h("webComptName", a.c(ex5.f177636e));
        gVar.h("error", a.c(ex5.f177637f));
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        h0 h0Var = f1.f177608e;
        m2.e("MicroMsg.WebComponent", "CreateJSContextException:".concat(string), null);
        sb6.append(string);
        sb6.append(')');
        this.f177687d.h(this.f177688e, sb6.toString());
        return oh5.f0.f319900a;
    }
}
