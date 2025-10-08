package oe2;

import com.tencent.mm.R;

/* loaded from: classes15.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p3 f319155d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(p3 p3Var) {
        super(0);
        this.f319155d = p3Var;
    }

    @Override // di5.a
    public Object invoke() {
        ij0.a aVar = new ij0.a();
        aVar.f270450c = new u0();
        aVar.f270451d = new r0(null, 1, null);
        aVar.f270452e = new kj0.a();
        aVar.f270449b = new i0(t4.f319112f);
        aVar.f270453f = new j0();
        l0 l0Var = new l0(100.0f, Integer.valueOf(R.color.UN_BW_0_Alpha_0_2));
        l0Var.f311842c = nj0.c.f311838f;
        aVar.a(l0Var);
        aVar.b(this.f319155d.B3());
        return new ij0.b(aVar);
    }
}
