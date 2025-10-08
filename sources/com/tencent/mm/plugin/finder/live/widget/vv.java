package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.coroutines.Continuation;
import wq4.o60;

/* loaded from: classes3.dex */
public final class vv implements kotlinx.coroutines.flow.k {

    /* renamed from: d */
    public final /* synthetic */ fw f113472d;

    public vv(fw fwVar) {
        this.f113472d = fwVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        View viewQ3;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup viewGroup;
        View viewF3;
        View viewQ32;
        ViewGroup.LayoutParams layoutParams2;
        o60 o60Var = (o60) obj;
        fw fwVar = this.f113472d;
        if (((zd2.v0) fwVar.business(zd2.v0.class)).P4()) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LAST_POST_PAGE_MODE_INT_SYNC, new Integer(o60Var.f406326d));
            boolean z16 = false;
            boolean z17 = o60Var == o60.CREATELIVEPAGEMODE_SIMPLE_MODE;
            TextView textView = (TextView) fwVar.F3(R.id.tec);
            if (textView != null) {
                textView.setText(z17 ? fwVar.B3().getString(R.string.nm3) : fwVar.B3().getString(R.string.nlz));
            }
            View viewF32 = fwVar.F3(R.id.teb);
            if (viewF32 != null) {
                viewF32.setOnClickListener(new bw(fwVar));
            }
            if (z17) {
                if (fwVar.I3() && (viewQ32 = fwVar.Q3()) != null) {
                    View viewQ33 = fwVar.Q3();
                    if (viewQ33 == null || (layoutParams2 = viewQ33.getLayoutParams()) == null) {
                        layoutParams2 = null;
                    } else {
                        layoutParams2.height = ((Number) ((oh5.n) fwVar.f111838r).getValue()).intValue();
                    }
                    viewQ32.setLayoutParams(layoutParams2);
                }
                View viewF33 = fwVar.F3(R.id.t1j);
                if (viewF33 != null) {
                    fwVar.N3(viewF33);
                }
                View viewQ34 = fwVar.Q3();
                if (viewQ34 != null) {
                    fwVar.O3(viewQ34);
                }
                fwVar.R3();
            } else {
                if (fwVar.I3() && (viewQ3 = fwVar.Q3()) != null) {
                    View viewQ35 = fwVar.Q3();
                    if (viewQ35 == null || (layoutParams = viewQ35.getLayoutParams()) == null) {
                        layoutParams = null;
                    } else {
                        View viewF34 = fwVar.F3(R.id.t1j);
                        layoutParams.height = viewF34 != null ? viewF34.getHeight() : 0;
                    }
                    viewQ3.setLayoutParams(layoutParams);
                }
                View viewF35 = fwVar.F3(R.id.t1j);
                if (viewF35 != null) {
                    fwVar.O3(viewF35);
                }
                View viewQ36 = fwVar.Q3();
                if (viewQ36 != null) {
                    fwVar.N3(viewQ36);
                }
            }
            if (fwVar.I3()) {
                if (z17) {
                    ViewGroup viewGroup2 = (ViewGroup) fwVar.F3(R.id.eqg);
                    if (viewGroup2 != null) {
                        fwVar.N3(viewGroup2);
                    }
                    View viewP3 = fwVar.P3();
                    if (viewP3 != null) {
                        fwVar.O3(viewP3);
                    }
                    fwVar.R3();
                } else {
                    ViewGroup viewGroup3 = (ViewGroup) fwVar.F3(R.id.eqg);
                    if (viewGroup3 != null) {
                        fwVar.O3(viewGroup3);
                    }
                    View viewP32 = fwVar.P3();
                    if (viewP32 != null) {
                        fwVar.N3(viewP32);
                    }
                }
                ViewGroup viewGroup4 = (ViewGroup) fwVar.F3(R.id.t1l);
                if (viewGroup4 != null) {
                    viewGroup4.postDelayed(new cw(fwVar), 600L);
                }
            }
            dk dkVar = fwVar.f111836p;
            if (dkVar != null) {
                dkVar.dismiss();
            }
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.FINDER_LIVE_SIMPLE_POST_MODE_GUIDE_INT_SYNC;
            int iR = r2VarD.r(y2Var, 0);
            com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.FINDER_LIVE_SIMPLE_POST_MODE_GUIDE_TIME_INT_SYNC;
            int iR2 = r2VarD2.r(y2Var2, 0);
            if (iR <= 3 && nt0.kc.e() - iR2 > fwVar.f111837q) {
                z16 = true;
            }
            if (z17 && z16 && (viewF3 = fwVar.F3(R.id.teb)) != null) {
                com.tencent.mm.plugin.finder.live.view.kc kcVar = fwVar.f208501e;
                com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
                if (k0Var != null) {
                    dk dkVar2 = new dk(fwVar.B3());
                    String string = fwVar.B3().getString(R.string.nm4);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    TextView textView2 = dkVar2.f111596b;
                    textView2.setText(string);
                    textView2.setGravity(3);
                    dkVar2.f111603i = fwVar.B3().getColor(R.color.UN_BW_0_Alpha_0_9);
                    dkVar2.f111602h = fwVar.B3().getColor(R.color.ab0);
                    dkVar2.f111598d = viewF3;
                    dkVar2.f111604j = xj.f113636e;
                    dkVar2.f111605k = 130;
                    dkVar2.setOutsideTouchable(true);
                    dkVar2.setFocusable(true);
                    dkVar2.b();
                    fwVar.f111836p = dkVar2;
                    dkVar2.c(k0Var.getViewScope());
                    rg0.j1.u().d().x(y2Var, Integer.valueOf(iR + 1));
                    rg0.j1.u().d().x(y2Var2, Integer.valueOf(nt0.kc.e()));
                    bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    pp2.qa qaVar = (pp2.qa) mVarC;
                    yc2.a1 a1Var = yc2.a1.f433727e;
                    pp2.qa.wf(qaVar, 61L, null, null, 4, null);
                }
            }
            if (!fwVar.I3() && (viewGroup = (ViewGroup) fwVar.F3(R.id.t1i)) != null) {
                viewGroup.postDelayed(new dw(fwVar), 600L);
            }
            if (z17 && !fwVar.f111835o && !((zd2.v0) fwVar.business(zd2.v0.class)).Y3()) {
                com.tencent.mm.sdk.platformtools.m2.j(fwVar.f111833m, "first user simple mode + video", null);
                if (((Number) x52.nl.f420553s6.p()).intValue() == 1) {
                    if (th0.q.Q1 == null) {
                        th0.q.Q1 = new th0.q(ci0.a.f23895a.a());
                    }
                    th0.q qVar = th0.q.Q1;
                    kotlin.jvm.internal.o.d(qVar);
                    if (!qVar.U()) {
                        ah0.v.T(qb2.nc.f334681a.e() == null ? 200L : 0L, new uv(fwVar));
                    }
                }
                fwVar.f111835o = true;
            }
        }
        return oh5.f0.f319900a;
    }
}
