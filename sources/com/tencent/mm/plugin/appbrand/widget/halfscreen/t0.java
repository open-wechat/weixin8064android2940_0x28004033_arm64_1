package com.tencent.mm.plugin.appbrand.widget.halfscreen;

/* loaded from: classes8.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ u0 f85966d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(u0 u0Var) {
        super(1);
        this.f85966d = u0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        u0 u0Var = this.f85966d;
        if (!zBooleanValue) {
            return u0Var.f85968a.f79175w2.s(100L);
        }
        if (u0Var.f85968a.f79175w2.q()) {
            return null;
        }
        yd1.h hVar = u0Var.f85968a.f79175w2.f85929e;
        return hVar.d(hVar.h(), 255, 100L);
    }
}
