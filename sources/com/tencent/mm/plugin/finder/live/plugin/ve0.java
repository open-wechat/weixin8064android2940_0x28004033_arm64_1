package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class ve0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ef0 f108673d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve0(ef0 ef0Var) {
        super(1);
        this.f108673d = ef0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ef0 ef0Var = this.f108673d;
        if (zBooleanValue) {
            aj0.c.e(ef0Var.f106920g, aj0.b.L4, null, 2, null);
        } else {
            aj0.c.e(ef0Var.f106920g, aj0.b.M4, null, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
