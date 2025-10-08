package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

/* loaded from: classes9.dex */
public final class b5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c5 f114667d;

    /* renamed from: e */
    public final /* synthetic */ long f114668e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(c5 c5Var, long j16) {
        super(1);
        this.f114667d = c5Var;
        this.f114668e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f it = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SpecialColumnListConvert", "#rvScrollListener-onScrollStateChanged load end", null);
        this.f114667d.f114689d = false;
        qh2.o.f337059a.e(6, System.currentTimeMillis() - this.f114668e, true);
        return oh5.f0.f319900a;
    }
}
