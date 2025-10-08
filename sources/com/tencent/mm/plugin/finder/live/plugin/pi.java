package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class pi extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f107853d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi(rk rkVar) {
        super(3);
        this.f107853d = rkVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj).floatValue();
        ((Boolean) obj2).booleanValue();
        if (((Boolean) obj3).booleanValue()) {
            float fAbs = Math.abs(fFloatValue);
            rk rkVar = this.f107853d;
            if (fAbs > ((Number) ((oh5.n) rkVar.f108146y1).getValue()).intValue()) {
                rkVar.x1().f();
            }
        }
        return oh5.f0.f319900a;
    }
}
