package com.tencent.mm.plugin.webview.core;

/* loaded from: classes6.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g1 f171728d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(g1 g1Var) {
        super(0);
        this.f171728d = g1Var;
    }

    @Override // di5.a
    public Object invoke() throws NumberFormatException {
        long j16;
        try {
            String strA = rj.v.a((int) this.f171728d.f171807a);
            kotlin.jvm.internal.o.f(strA, "getString(...)");
            j16 = Long.parseLong(strA);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPageErrorMonitor", "uin parse error", null);
            j16 = 0;
        }
        return Long.valueOf(j16);
    }
}
