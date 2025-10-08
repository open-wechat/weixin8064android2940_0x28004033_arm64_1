package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class k9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l9 f101316d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9(l9 l9Var) {
        super(2);
        this.f101316d = l9Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        return ((f12.a1) ((dz0.qa) bv4.n0.c(dz0.qa.class))).Ca(this.f101316d.f101244s, iIntValue, iIntValue2);
    }
}
