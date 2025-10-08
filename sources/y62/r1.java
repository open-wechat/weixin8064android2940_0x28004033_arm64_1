package y62;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.MMActivity;
import wq4.mg1;
import wq4.ng1;

/* loaded from: classes.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f431584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kd2.g0 f431585e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ng1 f431586f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(t1 t1Var, kd2.g0 g0Var, ng1 ng1Var) {
        super(0);
        this.f431584d = t1Var;
        this.f431585e = g0Var;
        this.f431586f = ng1Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        t1 t1Var = this.f431584d;
        t1Var.b4(2);
        kd2.g0 g0Var = this.f431585e;
        t1Var.a4(2, t1Var.f431744p, Long.valueOf(g0Var.f288470c));
        ng1 ng1Var = this.f431586f;
        long integer = ng1Var.getInteger(2);
        kotlinx.coroutines.q2 q2Var = t1Var.f431747s;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        if (integer > 0) {
            t1 t1Var2 = this.f431584d;
            t1Var2.f431747s = ld2.u.p(t1Var2, null, null, new q1(integer, t1Var2, null), 3, null);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(np2.c.e(t1Var.B3()))) {
            Intent intent = new Intent();
            intent.putExtra("key_router_to_profile", false);
            intent.putExtra("key_create_scene", 3);
            dz0.na naVar = (dz0.na) bv4.n0.c(dz0.na.class);
            Context contextB3 = t1Var.B3();
            MMActivity mMActivityA3 = t1Var.A3();
            ((com.tencent.mm.plugin.finder.assist.j0) naVar).ob(contextB3, mMActivityA3 != null ? mMActivityA3.getIntent() : null);
            z16 = false;
        } else {
            z16 = true;
        }
        if (z16) {
            q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
            if (bVarV2 != null && bVarV2.E0()) {
                md2.j4.f304079a.O();
            } else {
                mg1 mg1Var = (mg1) ng1Var.getCustom(8);
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                ld2.u.p(t1Var, kotlinx.coroutines.internal.b0.f293133a, null, new n1(mg1Var, g0Var, t1Var, null), 2, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
