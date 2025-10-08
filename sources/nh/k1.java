package nh;

import com.tencent.mm.sdk.platformtools.a3;
import yg.l3;

/* loaded from: classes11.dex */
public class k1 extends d1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f311280b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(xg.f0 f0Var, String str, String str2) {
        super(f0Var, str);
        this.f311280b = str2;
    }

    @Override // nh.d1
    public void a() {
        String str = this.f311280b;
        f(str);
        b(true, true);
        c();
        if (a3.q() || ("AppBrand".equals(str) && a3.m())) {
            e();
        }
        g(60000L);
        d();
        h(Math.max(d.f311220m, 10000L));
        if (nl.o.f()) {
            yg.c1 c1Var = this.f311236a;
            c1Var.F(j.class);
            c1Var.H(yg.r1.class, 5000L);
            c1Var.H(yg.w1.class, 5000L);
            c1Var.H(l3.class, 5000L);
        }
    }
}
