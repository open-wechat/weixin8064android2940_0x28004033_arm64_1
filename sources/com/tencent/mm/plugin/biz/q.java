package com.tencent.mm.plugin.biz;

import android.content.Context;
import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import java.util.ArrayList;
import java.util.HashSet;
import nt0.a1;
import nt0.aa;
import rd5.t0;
import rg0.j1;
import rj1.f0;

@cv4.b
/* loaded from: classes7.dex */
public class q extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public static final long f88451d = com.tencent.mm.app.z.f51271b;

    public xu4.a0 aa() {
        c1 c1VarA;
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(aa.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(aa.class);
        }
        i0 i0VarL2 = ((aa) c1VarA).L2();
        if (i0VarL2 != null) {
            return (xu4.a0) i0VarL2;
        }
        m2.j("PluginBiz", "INewBizDataDB == null", null);
        return null;
    }

    public void da() {
        f0 f0Var = (f0) ((sj1.u) j1.s(sj1.u.class));
        f0Var.getClass();
        if (f0Var.j().h(String.valueOf("Biz_" + j1.b().j() + "_UserHasMigrateUnEncryptBizDb"))) {
            m2.j("PluginBiz", "user has migrated db", null);
        } else {
            ((t0) t0.f344539d).h(new p(this), "BrandServiceWorkerThread");
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        a1.f314078d.a();
        da();
        if (xt.h.f427540a == null) {
            xt.h.f427540a = new HashSet();
            xt.h.f427541b.alive();
            op4.g gVar = (op4.g) j1.s(op4.g.class);
            ((ArrayList) ((ti1.n) gVar).f364719d).add(xt.h.f427542c);
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        a1 a1Var = a1.f314078d;
        l44.a0 a0Var = (l44.a0) n0.c(l44.a0.class);
        if (a0Var != null) {
            a0Var.Bc(a1.f314084m);
        }
        xt.h.f427540a = null;
        xt.h.f427541b.dead();
        op4.e eVar = xt.h.f427542c;
        if (eVar != null) {
            ((ti1.n) ((op4.g) j1.s(op4.g.class))).c(eVar);
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
    }
}
