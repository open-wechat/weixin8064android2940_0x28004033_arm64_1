package es0;

import j1.d5;

/* loaded from: classes12.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ b1 f223476d;

    /* renamed from: e */
    public final /* synthetic */ d5 f223477e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f223478f;

    /* renamed from: g */
    public final /* synthetic */ int f223479g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(b1 b1Var, d5 d5Var, di5.l lVar, int i16) {
        super(2);
        this.f223476d = b1Var;
        this.f223477e = d5Var;
        this.f223478f = lVar;
        this.f223479g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f223479g | 1;
        d5 d5Var = this.f223477e;
        di5.l lVar = this.f223478f;
        z0.c(this.f223476d, d5Var, lVar, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
