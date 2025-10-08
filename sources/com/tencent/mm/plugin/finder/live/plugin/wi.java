package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class wi extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f108874d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi(rk rkVar) {
        super(2);
        this.f108874d = rkVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ah0.v.V(new vi(this.f108874d, ((Number) obj2).intValue(), zBooleanValue));
        return oh5.f0.f319900a;
    }
}
