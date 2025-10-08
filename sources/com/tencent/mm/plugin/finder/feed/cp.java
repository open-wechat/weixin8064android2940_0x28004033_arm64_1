package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class cp extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gp f100645d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cp(gp gpVar) {
        super(2);
        this.f100645d = gpVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        return ((f12.a1) ((dz0.qa) bv4.n0.c(dz0.qa.class))).Ca(this.f100645d.n(), iIntValue, iIntValue2);
    }
}
