package com.tencent.mm.plugin.vlog.model;

/* loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.q f165562d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(di5.q qVar) {
        super(2);
        this.f165562d = qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        this.f165562d.invoke(Boolean.valueOf(zBooleanValue), Integer.valueOf(iIntValue), null);
        return oh5.f0.f319900a;
    }
}
