package ni0;

import android.app.Activity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.l2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import ei0.j1;
import md2.k4;
import nt0.kc;
import org.json.JSONException;
import vt.i0;
import wt.e0;
import zh1.x;

/* loaded from: classes3.dex */
public final class h implements l2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f311557d;

    public h(s sVar) {
        this.f311557d = sVar;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) throws JSONException {
        boolean z16;
        m2.j("MicroMsg.LiveCoreVisitor", "onAppBackground setMute", null);
        s sVar = this.f311557d;
        sVar.O1 = true;
        if (sVar.b1()) {
            sVar.Z0(true);
        }
        Activity activityS0 = sVar.S0(sVar.F1);
        String name = activityS0 != null ? activityS0.getClass().getName() : null;
        m2.j("MicroMsg.LiveCoreVisitor", "check hideMiniWindow: " + sVar.U0() + " activity " + name, null);
        boolean z17 = false;
        if (sVar.U0()) {
            try {
                if (!(sVar instanceof di0.b) && name != null) {
                    qi0.o oVar = qi0.o.f337218a;
                    String strR = is4.a.r(a3.f181960a, R.string.f48230ge5);
                    kotlin.jvm.internal.o.f(strR, "getString(...)");
                    String strR2 = is4.a.r(a3.f181960a, R.string.ge6);
                    kotlin.jvm.internal.o.f(strR2, "getString(...)");
                    String strR3 = is4.a.r(a3.f181960a, R.string.f48230ge5);
                    kotlin.jvm.internal.o.f(strR3, "getString(...)");
                    oVar.a(strR, strR2, strR3, name);
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.LiveCoreVisitor", "Try to start Live foreground service but failed. Activity name " + name + " exception: " + e16, null);
            }
            sVar.f221494p.getClass();
            ((i0) ((e0) n0.c(e0.class))).da().T(true);
            qi0.c cVar = qi0.c.f337183a;
            x xVar = ((com.tencent.mm.plugin.ball.service.d) qi0.c.f337184b.f337192a).f87724h;
            if (xVar != null) {
                xVar.z(false);
            }
            z16 = true;
        } else {
            z16 = false;
        }
        j1 j1Var = sVar.f221497q;
        if (j1Var != null) {
            sd2.t tVar = ((sd2.m) j1Var).f354890a.f354898b;
            boolean z18 = !z16;
            tVar.getClass();
            if (k4.f304092a.A1() || tVar.f354909e <= 0) {
                return;
            }
            if (kc.c() - tVar.f354909e < 1000) {
                m2.j("Finder.FinderLiveMiniWindowReporter", "enterBackground in 1s, skip report enter and exit", null);
                z17 = true;
            } else {
                tVar.c(false);
            }
            tVar.f354906b = 1;
            tVar.f354905a = kc.c();
            tVar.f354910f = 0L;
            if (z18 && !z17) {
                tVar.b();
            }
            m2.j("Finder.FinderLiveMiniWindowReporter", "enterBackground shouldReportEnter:" + z18 + ", skipReport:" + z17, null);
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) throws JSONException {
        boolean z16;
        StringBuilder sb6 = new StringBuilder("onAppForeground cacheMute:");
        s sVar = this.f311557d;
        sb6.append(sVar.N1);
        m2.j("MicroMsg.LiveCoreVisitor", sb6.toString(), null);
        sVar.O1 = false;
        if (sVar.U0() && !(sVar instanceof di0.b)) {
            qi0.o.f337218a.b();
        }
        if (sVar.b1()) {
            sVar.a1(sVar.N1);
        }
        StringBuilder sb7 = new StringBuilder("check resumeMiniWindow: ");
        sb7.append(sVar.U0());
        sb7.append(", ");
        vh0.p pVar = sVar.D;
        sb7.append(pVar.f());
        m2.j("MicroMsg.LiveCoreVisitor", sb7.toString(), null);
        if (sVar.U0() && pVar.f()) {
            sVar.f221494p.getClass();
            ((i0) ((e0) n0.c(e0.class))).da().T(false);
            qi0.c cVar = qi0.c.f337183a;
            x xVar = ((com.tencent.mm.plugin.ball.service.d) qi0.c.f337184b.f337192a).f87724h;
            if (xVar != null) {
                xVar.B0(false);
            }
            z16 = true;
        } else {
            z16 = false;
        }
        j1 j1Var = sVar.f221497q;
        if (j1Var != null) {
            sd2.t tVar = ((sd2.m) j1Var).f354890a.f354898b;
            boolean z17 = !z16;
            tVar.getClass();
            if (k4.f304092a.A1() || tVar.f354909e <= 0) {
                return;
            }
            if (z17) {
                tVar.c(false);
            }
            tVar.f354906b = 0;
            tVar.f354905a = kc.c();
            tVar.f354910f = 0L;
            tVar.b();
            m2.j("Finder.FinderLiveMiniWindowReporter", "enterForgound shouldReportExit:" + z17, null);
        }
    }
}
