package es0;

import j1.u2;
import o2.j2;

/* loaded from: classes12.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ int f223494d;

    /* renamed from: e */
    public final /* synthetic */ u2 f223495e;

    /* renamed from: f */
    public final /* synthetic */ boolean f223496f;

    /* renamed from: g */
    public final /* synthetic */ long f223497g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(int i16, u2 u2Var, boolean z16, long j16) {
        super(2);
        this.f223494d = i16;
        this.f223495e = u2Var;
        this.f223496f = z16;
        this.f223497g = j16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j2 SubcomposeLayout = (j2) obj;
        long j16 = ((i3.c) obj2).f266494a;
        kotlin.jvm.internal.o.g(SubcomposeLayout, "$this$SubcomposeLayout");
        float fH = i3.c.h(j16) / this.f223494d;
        return o2.u0.b(SubcomposeLayout, i3.c.h(j16), i3.c.g(j16), null, new l1(((o2.q0) ph5.n0.V(((o2.k0) SubcomposeLayout).b(0, q1.i.c(1758179946, true, new n1(this.f223495e, this.f223494d, this.f223496f, 0.1f, i3.c.g(j16) / 2.0f, this.f223497g, fH, fH * 0.2f))))).p(j16)), 4, null);
    }
}
