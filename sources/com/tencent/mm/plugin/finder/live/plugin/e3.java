package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f106464d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(l3 l3Var) {
        super(1);
        this.f106464d = l3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "onReplayCancelCallBack triggered with isEnabled=" + zBooleanValue, null);
        if (zBooleanValue) {
            l3 l3Var = this.f106464d;
            d3 d3Var = new d3(l3Var);
            l3Var.getClass();
            ld2.u.n(l3Var, null, null, new r2(l3Var, d3Var, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
