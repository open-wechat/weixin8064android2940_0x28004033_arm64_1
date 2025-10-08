package fl3;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class z3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final z3 f231539d = new z3();

    public z3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        xu4.a0 a0Var = rg0.j1.u().f345459f;
        if (a0Var.z()) {
            try {
                a0Var.f427745b.e("DROP TABLE LiveDemoDBInfo");
            } catch (Exception e16) {
                ql3.f.INSTANCE.idkeyStat(181L, 11L, 1L, false);
                com.tencent.mm.sdk.platformtools.m2.e(a0Var.f427744a, "drop table Error :" + e16.getMessage(), null);
            }
        } else {
            String str = a0Var.f427744a;
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e(str, "DB IS CLOSED ! {%s}", new com.tencent.mm.sdk.platformtools.c4());
        }
        return oh5.f0.f319900a;
    }
}
