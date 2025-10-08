package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class lw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f101467d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f101468e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lw(yx yxVar, boolean z16) {
        super(0);
        this.f101467d = yxVar;
        this.f101468e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        yx yxVar = this.f101467d;
        yxVar.C.f101792v = yxVar.D1;
        qy qyVarJ0 = yxVar.J0();
        boolean zF = qyVarJ0.f();
        boolean z16 = this.f101468e;
        if (zF) {
            qyVarJ0.i(new ly(qyVarJ0, z16));
        } else {
            qyVarJ0.f103018e.requestLoadMore(z16);
        }
        yxVar.D1 = null;
        return oh5.f0.f319900a;
    }
}
