package com.tencent.mm.plugin.multitask;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes9.dex */
public final class s1 implements m0 {

    /* renamed from: d, reason: collision with root package name */
    public static final r1 f141691d = new r1(null);

    /* renamed from: e, reason: collision with root package name */
    public static volatile s1 f141692e;

    @Override // com.tencent.mm.plugin.multitask.m0
    public void a() {
        l93.t tVarA = l93.t.f296880o.a();
        m2.j("MicroMsg.MultiTaskNewUIManager", "initMultiTaskFloatBall: " + ((vg0.c) rg0.j1.p().a()).f381488a, null);
        if (((i1) bv4.n0.c(i1.class)).ga()) {
            if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(a3.f181960a)) {
                long jCurrentTimeMillis = System.currentTimeMillis() - r4.H("multi_task_ui_storage").p("multi_task_float_ball_create_time", 0L);
                if (jCurrentTimeMillis < tVarA.o()) {
                    zs4.b.g(new l93.s(tVarA, tVarA.o() - jCurrentTimeMillis));
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.multitask.m0
    public float c() {
        Float f16;
        l93.t tVarA = l93.t.f296880o.a();
        if (!tVarA.p() || (f16 = (Float) tVarA.f296889n.get(tVarA.f296888m)) == null) {
            return 0.0f;
        }
        return f16.floatValue();
    }

    @Override // com.tencent.mm.plugin.multitask.m0
    public void e(int i16) {
        l93.t.f296880o.a().f296887i = i16;
    }

    @Override // b93.f
    public void g(boolean z16, boolean z17) {
        l93.t.f296880o.a().g(z16, z17);
    }

    @Override // c93.c
    public void h(MultiTaskInfo multiTaskInfo, k75.a aVar) {
        l93.t.f296880o.a().h(multiTaskInfo, aVar);
    }

    @Override // com.tencent.mm.plugin.multitask.m0
    public void i(Boolean bool, Boolean bool2) {
        l93.t.f296880o.a().g(bool != null ? bool.booleanValue() : false, bool2 != null ? bool2.booleanValue() : false);
    }

    @Override // com.tencent.mm.plugin.multitask.m0
    public void j(Boolean bool, Boolean bool2) {
        l93.t tVarA = l93.t.f296880o.a();
        Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
        Boolean boolValueOf2 = Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
        m2.j("MicroMsg.MultiTaskNewUIManager", "hideFloatBall isFloatBallContainerExisted: %s", Boolean.valueOf(tVarA.p()));
        zs4.b.g(new l93.n(tVarA, boolValueOf, boolValueOf2));
    }
}
