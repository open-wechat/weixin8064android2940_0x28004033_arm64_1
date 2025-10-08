package to2;

import g32.d3;
import wq4.ji2;

/* loaded from: classes2.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f366326d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f366327e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f366328f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ji2 f366329g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(int i16, r0 r0Var, int i17, ji2 ji2Var) {
        super(0);
        this.f366326d = i16;
        this.f366327e = r0Var;
        this.f366328f = i17;
        this.f366329g = ji2Var;
    }

    @Override // di5.a
    public Object invoke() {
        d3 d3Var = new d3(this.f366326d, 23, null, null, null, false, false, false, 0, false, null, null, null, 8176, null);
        r0 r0Var = this.f366327e;
        int i16 = this.f366328f;
        int i17 = this.f366326d;
        d3Var.f235415t = new n0(r0Var, i16, i17);
        d3Var.f235414s = new o0(i17, r0Var, this.f366329g);
        return d3Var;
    }
}
