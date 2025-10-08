package com.tencent.mm.plugin.webview.webcompt;

/* loaded from: classes6.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ r1 f177689d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(r1 r1Var) {
        super(1);
        this.f177689d = r1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        i0 ex5 = (i0) obj;
        kotlin.jvm.internal.o.g(ex5, "ex");
        StringBuilder sb6 = new StringBuilder("WeixinWebCompt.onError({retCode: 20002, webComptName:");
        r1 r1Var = this.f177689d;
        sb6.append(a.c(r1Var.f177706b));
        sb6.append(", error:'refresh a8key failed'})");
        r1.a(r1Var, sb6.toString());
        return oh5.f0.f319900a;
    }
}
