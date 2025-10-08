package re2;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import md2.k4;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.dd;
import qe2.z2;
import rd5.t0;
import tw4.u7;
import wq4.tr1;
import wq4.wr1;
import wq4.xr1;
import x52.nl;
import yc2.c4;
import yc2.g1;
import yc2.h0;
import yc2.p0;
import zd2.v0;

/* loaded from: classes3.dex */
public final class s implements a {

    /* renamed from: d */
    public final Context f344603d;

    /* renamed from: e */
    public final tb2.e f344604e;

    /* renamed from: f */
    public final aj0.c f344605f;

    /* renamed from: g */
    public final String f344606g;

    /* renamed from: h */
    public b f344607h;

    /* renamed from: i */
    public String f344608i;

    /* renamed from: m */
    public int f344609m;

    /* renamed from: n */
    public final int f344610n;

    /* renamed from: o */
    public volatile boolean f344611o;

    /* renamed from: p */
    public final int f344612p;

    /* renamed from: q */
    public final int f344613q;

    /* renamed from: r */
    public final String f344614r;

    /* renamed from: s */
    public final Runnable f344615s;

    /* renamed from: t */
    public int f344616t;

    /* renamed from: u */
    public final e4 f344617u;

    public s(Context context, tb2.e liveData, aj0.c statusMonitor) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f344603d = context;
        this.f344604e = liveData;
        this.f344605f = statusMonitor;
        this.f344606g = "FinderLiveLotteryBubblePresenter";
        this.f344608i = "";
        this.f344610n = 10;
        nl nlVar = nl.f420402a;
        this.f344612p = ((Number) ((o32.g) ((oh5.n) nl.T1).getValue()).p()).intValue();
        this.f344613q = ((Number) ((o32.g) ((oh5.n) nl.U1).getValue()).p()).intValue();
        this.f344614r = "LOTTERY_BUBBLE_CLOSE_TAG";
        this.f344615s = new h(this);
        this.f344617u = new e4("LiveLotteryBubble::Timer", (d4) new n(this), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final re2.d0 c(re2.s r11, xd2.x r12) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: re2.s.c(re2.s, xd2.x):re2.d0");
    }

    public final void e() {
        boolean z16;
        dd finderLiveAssistant;
        String string;
        tr1 tr1Var;
        tr1 tr1Var2;
        wr1 wr1Var;
        tb2.e eVar = this.f344604e;
        xd2.x xVar = ((z2) eVar.a(z2.class)).f336339m;
        if (xVar == null || (tr1Var2 = xVar.f422778d) == null || (wr1Var = (wr1) tr1Var2.getCustom(12)) == null || !wr1Var.getBoolean(2)) {
            z16 = true;
        } else {
            String string2 = wr1Var.getString(1);
            boolean z17 = string2 == null || string2.length() == 0;
            Context context = this.f344603d;
            u7.m(context, z17 ? context.getResources().getString(R.string.drx) : wr1Var.getString(1));
            z16 = false;
        }
        if (!z16) {
            m2.j(this.f344606g, "customerOpenCard checkEnableOpenCard false!", null);
            return;
        }
        xd2.x xVar2 = ((z2) eVar.a(z2.class)).f336339m;
        boolean z18 = xVar2 != null && xVar2.f422775a == 3;
        aj0.c cVar = this.f344605f;
        if (z18) {
            v();
            aj0.b bVar = aj0.b.f3764h3;
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_LOTTERY_CARD_SHOW_STATUS", false);
            cVar.statusChange(bVar, bundle);
            return;
        }
        k0 k0Var = cVar instanceof k0 ? (k0) cVar : null;
        if (k0Var == null || (finderLiveAssistant = k0Var.getFinderLiveAssistant()) == null) {
            return;
        }
        xd2.x xVar3 = ((z2) eVar.a(z2.class)).f336339m;
        if (xVar3 == null || (tr1Var = xVar3.f422778d) == null || (string = tr1Var.getString(0)) == null) {
            string = "";
        }
        ((qb2.e4) finderLiveAssistant).K(string, null, new i(this));
    }

    public final void f(String str) {
        m2.j(this.f344606g, str + ":endTimer remainTimeSecond:" + this.f344616t + ", timerLotteryId:" + this.f344608i, null);
        this.f344617u.d();
    }

    public final int i(boolean z16, tr1 tr1Var, int i16) {
        int i17 = i16 * 1000;
        if (z16) {
            return i17;
        }
        int iE = kc.e();
        int integer = iE - (tr1Var != null ? tr1Var.getInteger(2) : iE);
        if (integer <= 0) {
            return i17;
        }
        if (1 <= integer && integer < i16) {
            return (i16 - integer) * 1000;
        }
        m2.j(this.f344606g, "getBubbleStayDuration serverTime:" + iE + ",finishDuration:" + integer, null);
        return 0;
    }

    public boolean k() {
        xr1 xr1Var;
        xd2.x xVar = ((z2) this.f344604e.a(z2.class)).f336339m;
        tr1 tr1Var = xVar != null ? xVar.f422778d : null;
        boolean z16 = (tr1Var == null || (xr1Var = (xr1) tr1Var.getCustom(14)) == null || xr1Var.getInteger(0) != 1) ? false : true;
        nl nlVar = nl.f420402a;
        return z16 && (((Number) nl.T5.p()).intValue() == 1);
    }

    public void n(Object obj) {
        b callback = (b) obj;
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j(this.f344606g, "onAttach", null);
        this.f344607h = callback;
        c0 c0Var = (c0) callback;
        m2.j(c0Var.f344568m, "initView!", null);
        View viewP = c0Var.p(R.id.f84);
        if (viewP != null) {
            viewP.setOnClickListener(new v(c0Var));
        }
        c0Var.H();
    }

    public void o() throws JSONException, NumberFormatException {
        k4 k4Var = k4.f304092a;
        Context context = this.f344603d;
        tb2.e eVar = this.f344604e;
        String string = context.getString(R.string.ec5);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = this.f344603d.getString(R.string.ec3);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        if (k4Var.D(context, eVar, string, string2, new j(this))) {
            return;
        }
        r();
    }

    @Override // gj2.a
    public void onDetach() {
        m2.j(this.f344606g, "onDetach", null);
        b bVar = this.f344607h;
        if (bVar != null) {
            ((c0) bVar).C();
        }
        this.f344607h = null;
        f("onDetach");
        ((t0) t0.f344539d).A(this.f344614r);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r() throws JSONException, NumberFormatException {
        String string;
        String string2;
        ul2.t tVar;
        ul2.u uVar;
        e();
        tb2.e eVar = this.f344604e;
        boolean zC4 = ((v0) eVar.a(v0.class)).C4();
        aj0.c cVar = this.f344605f;
        if (zC4) {
            k0 k0Var = cVar instanceof k0 ? (k0) cVar : null;
            if (k0Var != null && (tVar = (ul2.t) k0Var.getPlugin(ul2.t.class)) != null && (uVar = tVar.f374017r) != null) {
                uVar.a();
                uVar.c(2019);
            }
        }
        if (cVar.getLiveRole() == 1) {
            ((h0) n0.c(h0.class)).hc(g1.f433890r, "");
            return;
        }
        if (cVar.getLiveRole() == 0) {
            b bVar = this.f344607h;
            g62.a aVar = bVar instanceof g62.a ? (g62.a) bVar : null;
            int i16 = (aVar != null && aVar.t()) == true ? 2 : 1;
            xd2.x xVar = ((z2) eVar.a(z2.class)).f336339m;
            tr1 tr1Var = xVar != null ? xVar.f422778d : null;
            JSONObject jSONObject = new JSONObject();
            if (tr1Var == null || (string = tr1Var.getString(0)) == null) {
                string = "";
            }
            jSONObject.put("lotteryid", string);
            jSONObject.put("is_flash_pic", k() ? 1 : 0);
            bv4.m mVarC = n0.c(p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            p0.Md((p0) mVarC, c4.f433781f, (tr1Var == null || (string2 = tr1Var.getString(4)) == null) ? "" : string2, null, i16, jSONObject, 4, null);
        }
    }

    public final void s(int i16) {
        f("onTimerEnd");
        xd2.x xVar = ((z2) this.f344604e.a(z2.class)).f336339m;
        if (xVar != null && xVar.f422775a == 1) {
            t(true, false, 2, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x05a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t(boolean r18, boolean r19, int r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 1545
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: re2.s.t(boolean, boolean, int, boolean):void");
    }

    public final void v() {
        dd finderLiveAssistant;
        String string;
        tr1 tr1Var;
        aj0.c cVar = this.f344605f;
        k0 k0Var = cVar instanceof k0 ? (k0) cVar : null;
        if (k0Var == null || (finderLiveAssistant = k0Var.getFinderLiveAssistant()) == null) {
            return;
        }
        xd2.x xVar = ((z2) ((v0) this.f344604e.a(v0.class)).business(z2.class)).f336339m;
        if (xVar == null || (tr1Var = xVar.f422778d) == null || (string = tr1Var.getString(0)) == null) {
            string = "";
        }
        ((qb2.e4) finderLiveAssistant).K(string, null, new q(this));
    }
}
