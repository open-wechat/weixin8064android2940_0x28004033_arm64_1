package com.tencent.mm.plugin.finder.activity.poi.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.repairer.config.global.RepairerConfigLocationPoiDrawer;
import com.tencent.mm.ui.MMFragmentActivity;
import fk2.f3;
import wq4.al2;
import wq4.kw5;
import wq4.zg2;
import wq4.zw5;

/* loaded from: classes2.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kw5 f96227d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f96228e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(kw5 kw5Var, u0 u0Var) {
        super(0);
        this.f96227d = kw5Var;
        this.f96228e = u0Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        zw5 zw5Var;
        kw5 kw5Var = this.f96227d;
        if (kw5Var != null) {
            u0 u0Var = this.f96228e;
            kw5Var.set(1, Float.valueOf(u0Var.f96287o));
            kw5Var.set(0, Float.valueOf(u0Var.f96288p));
            kw5Var.set(3, u0Var.f96290r);
            kw5Var.set(4, u0Var.f96289q);
            kw5Var.set(16, Boolean.TRUE);
            bv4.m mVarC = bv4.n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            f3 f3Var = (f3) mVarC;
            com.tencent.mm.plugin.finder.activity.poi.ui.l lVar = com.tencent.mm.plugin.finder.activity.poi.ui.l.f96169d;
            long j16 = u0Var.f96285m;
            AppCompatActivity context = u0Var.getActivity();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            kw5 kw5Var2 = u0Var.f96292t;
            f3.Ze(f3Var, lVar, j16, al2VarJ3, kw5Var2 != null ? kw5Var2.getString(5) : null, u0Var.f96286n, u0Var.M3(), 0L, 64, null);
            zg2 zg2Var = (zg2) u0Var.f11289d;
            if (zg2Var == null || (zw5Var = (zw5) zg2Var.getCustom(4)) == null) {
                i16 = 5;
            } else {
                int i17 = zw5Var.f416448h;
                if (i17 == 0) {
                    i17 = 5;
                }
                i16 = i17;
            }
            RepairerConfigLocationPoiDrawer repairerConfigLocationPoiDrawer = new RepairerConfigLocationPoiDrawer();
            int iC = qy1.d.g().c(repairerConfigLocationPoiDrawer);
            q22.d dVar = q22.d.f332549a;
            if (iC == 1 || v55.c1.f378898a.g(repairerConfigLocationPoiDrawer) == 1) {
                dVar.c(u0Var.getContext(), null, 11, kw5Var, (64 & 16) != 0 ? true : true, (64 & 32) != 0 ? 15 : i16, (64 & 64) != 0, (64 & 128) != 0 ? false : false);
            } else {
                dVar.b(u0Var.getContext(), kw5Var, true, false, i16);
            }
        }
        return oh5.f0.f319900a;
    }
}
