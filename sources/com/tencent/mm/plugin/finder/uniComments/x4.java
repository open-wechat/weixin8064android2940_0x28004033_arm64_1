package com.tencent.mm.plugin.finder.uniComments;

/* loaded from: classes2.dex */
public final class x4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f122677d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a5 f122678e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(boolean z16, a5 a5Var) {
        super(0);
        this.f122677d = z16;
        this.f122678e = a5Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f122677d;
        a5 a5Var = this.f122678e;
        if (!z16 || a5Var.l().getFooterMode() != 2) {
            ((u4) a5Var.f122422s).invoke();
        }
        return oh5.f0.f319900a;
    }
}
