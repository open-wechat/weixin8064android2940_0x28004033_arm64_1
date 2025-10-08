package com.tencent.mm.plugin.finder.viewmodel.teenmode;

import android.app.Activity;
import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.app.l2;
import com.tencent.mm.autogen.events.AgreeAuthorizationChangeEvent;
import com.tencent.mm.plugin.finder.feed.ui.FinderTeenModeLimitUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderTeenModeTipsUI;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import d05.o0;
import dz0.w6;
import java.util.Calendar;
import java.util.HashSet;
import java.util.concurrent.Future;
import l44.a0;
import nt0.kc;
import pp2.f5;
import rd5.t0;
import rg0.j1;
import wk5.a;
import wq4.qq2;
import xo2.g;
import xo2.h;
import xo2.i;
import xo2.o;
import yp2.c;

/* loaded from: classes7.dex */
public final class FinderTeenModeLimitVM extends o0 implements l2, c {

    /* renamed from: i */
    public long f128536i;

    /* renamed from: m */
    public long f128537m;

    /* renamed from: n */
    public long f128538n;

    /* renamed from: o */
    public int f128539o;

    /* renamed from: p */
    public qq2 f128540p;

    /* renamed from: r */
    public final IListener f128542r;

    /* renamed from: e */
    public final o f128532e = new o();

    /* renamed from: f */
    public final HashSet f128533f = new HashSet();

    /* renamed from: g */
    public final HashSet f128534g = new HashSet();

    /* renamed from: h */
    public boolean f128535h = true;

    /* renamed from: q */
    public final h f128541q = new h(this);

    public FinderTeenModeLimitVM() {
        final b0 b0Var = b0.f50648d;
        this.f128542r = new IListener<AgreeAuthorizationChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.viewmodel.teenmode.FinderTeenModeLimitVM$authorAgreeChangeListener$1
            {
                this.__eventId = 1690927405;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                AgreeAuthorizationChangeEvent event = (AgreeAuthorizationChangeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                FinderTeenModeLimitVM finderTeenModeLimitVM = this.f128543d;
                if (finderTeenModeLimitVM.D3() && ((w6) ((f5) n0.c(f5.class))).Xe() && ((a0) n0.c(a0.class)).Hd() != null) {
                    int i16 = event.f51319g.f213554a;
                    if (i16 == 6 || i16 == 11) {
                        finderTeenModeLimitVM.I3(true, "AgreeAuthorization");
                    } else if (i16 == 5 || i16 == 10) {
                        finderTeenModeLimitVM.I3(false, "AgreeAuthorization");
                    }
                }
                return true;
            }
        };
    }

    public static final boolean A3(FinderTeenModeLimitVM finderTeenModeLimitVM, Activity activity) {
        finderTeenModeLimitVM.getClass();
        boolean z16 = (!(activity instanceof MMFinderUI) || (activity instanceof FinderTeenModeLimitUI) || (activity instanceof FinderTeenModeTipsUI)) ? false : true;
        boolean zContains = finderTeenModeLimitVM.f128534g.contains(activity.getClass());
        m2.j("FinderTeenModeLimitVM", "isFinderCountPage: isFinderUI=" + z16 + ", isExtraUi=" + zContains + ", activity=" + activity.getClass().getSimpleName(), null);
        return z16 || zContains;
    }

    public qq2 B3() {
        if (this.f128540p == null) {
            m2.j("FinderTeenModeLimitVM", "getTeenModeManageInfo: parse from config storage", null);
            try {
                qq2 qq2Var = new qq2();
                String strV = j1.u().d().v(y2.USERINFO_FINDER_SYNC_TEEN_MODE_MANAGE_CONFIG_STRING_SYNC, "");
                kotlin.jvm.internal.o.d(strV);
                if (strV.length() > 0) {
                    qq2Var.parseFrom(x8.h(strV));
                    this.f128540p = qq2Var;
                }
            } catch (Throwable th6) {
                m2.n("FinderTeenModeLimitVM", th6, "getTeenModeManageInfo: parse teen mode config fail, ", new Object[0]);
            }
        }
        qq2 qq2Var2 = this.f128540p;
        return qq2Var2 == null ? new qq2() : qq2Var2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004b, code lost:
    
        if (r4 < 0) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int C3() {
        /*
            r7 = this;
            wq4.qq2 r0 = r7.B3()
            r1 = 1
            int r2 = r0.getInteger(r1)
            r3 = 0
            int r0 = r0.getInteger(r3)
            if (r0 <= 0) goto L4e
            if (r2 <= 0) goto L4e
            java.util.Calendar r4 = java.util.Calendar.getInstance()
            r5 = 5
            r4.set(r5, r1)
            java.util.Calendar r6 = java.util.Calendar.getInstance()
            r6.set(r5, r1)
            r6.set(r1, r0)
            r0 = 2
            r6.set(r0, r2)
            int r2 = r4.get(r1)
            int r5 = r6.get(r1)
            int r2 = r2 - r5
            int r4 = r4.get(r0)
            int r0 = r6.get(r0)
            int r4 = r4 - r0
            r0 = 100
            if (r2 < 0) goto L41
            if (r2 >= r0) goto L41
            goto L42
        L41:
            r1 = r3
        L42:
            if (r1 == 0) goto L49
            if (r4 >= 0) goto L4f
        L46:
            int r2 = r2 + (-1)
            goto L4f
        L49:
            if (r2 != r0) goto L4e
            if (r4 >= 0) goto L4e
            goto L46
        L4e:
            r2 = -1
        L4f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.teenmode.FinderTeenModeLimitVM.C3():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean D3() {
        /*
            r7 = this;
            com.tencent.mm.plugin.finder.storage.a20 r0 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            o32.g r0 = r0.G()
            java.lang.Object r0 = r0.p()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L18
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            r0 = r1
            goto L19
        L18:
            r0 = r2
        L19:
            if (r0 != 0) goto L25
            boolean r0 = vs4.c.a()
            if (r0 != 0) goto L25
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            r0 = r1
            goto L26
        L25:
            r0 = r2
        L26:
            if (r0 == 0) goto L3f
            oh5.g r0 = com.tencent.mm.plugin.finder.storage.a20.f118998dd
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            q32.a r0 = (q32.a) r0
            java.lang.Object r0 = r0.p()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L3f
            return r2
        L3f:
            java.lang.Class<eo4.e> r0 = eo4.e.class
            wg0.a r0 = rg0.j1.s(r0)
            eo4.e r0 = (eo4.e) r0
            com.tencent.mm.plugin.zero.a r0 = (com.tencent.mm.plugin.zero.a) r0
            ho.j r0 = r0.b()
            java.lang.String r3 = "FinderOpenCheckAntiAddictSwitch"
            int r0 = r0.b(r3, r2)
            if (r0 == r2) goto L73
            oh5.g r0 = com.tencent.mm.plugin.finder.storage.a20.f119065i6
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            o32.g r0 = (o32.g) r0
            java.lang.Object r0 = r0.p()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != r2) goto L6d
            r0 = r2
            goto L6e
        L6d:
            r0 = r1
        L6e:
            if (r0 == 0) goto L71
            goto L73
        L71:
            r0 = r1
            goto L74
        L73:
            r0 = r2
        L74:
            java.lang.Class<pp2.ia> r3 = pp2.ia.class
            bv4.m r3 = bv4.n0.c(r3)
            pp2.ia r3 = (pp2.ia) r3
            com.tencent.mm.plugin.finder.storage.ad0 r3 = (com.tencent.mm.plugin.finder.storage.ad0) r3
            boolean r3 = r3.aa()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "isEnableLimit switch:"
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r5 = ", teenModeAndViewAll:"
            r4.append(r5)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            r5 = 0
            java.lang.String r6 = "FinderTeenModeLimitVM"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r4, r5)
            if (r0 == 0) goto La3
            if (r3 == 0) goto La3
            r1 = r2
        La3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.teenmode.FinderTeenModeLimitVM.D3():boolean");
    }

    public final boolean E3() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(kc.c());
        int i16 = calendar.get(11);
        g gVar = g.f425724a;
        int iB = gVar.b();
        int iA = gVar.a();
        int i17 = iA >= 1 ? iA - 1 : 0;
        m2.j("FinderTeenModeLimitVM", "isInDayHour22_6 now hour:" + i16 + ", start:" + iB + ", end:" + iA + ", realEnd:" + i17, null);
        if (!(iB <= i16 && i16 < 25)) {
            if (!(i16 >= 0 && i16 <= i17)) {
                return false;
            }
        }
        return true;
    }

    public final void F3(boolean z16) {
        if (this.f128535h) {
            ((t0) t0.f344539d).B(new i(this, z16));
        }
    }

    public void G3() {
        if (this.f128537m > 0) {
            this.f128536i += kc.c() - this.f128537m;
            j1.u().d().x(y2.USERINFO_FINDER_TEEN_MODE_ENJOY_TIME_LONG_SYNC, Long.valueOf(this.f128536i));
            this.f128537m = kc.c();
        }
    }

    public final void I3(boolean z16, String source) {
        kotlin.jvm.internal.o.g(source, "source");
        m2.j("FinderTeenModeLimitVM", "startEnjoyFinder: source=" + source + ", isCurFew=" + z16, null);
        this.f128537m = kc.c();
        if (z16) {
            j1.u().d().x(y2.USERINFO_FINDER_TEEN_MODE_ENJOY_IS_CURFEW_CLOSE_BOOLEAN_SYNC, Boolean.TRUE);
            j1.u().d().x(y2.USERINFO_FINDER_TEEN_MODE_ENJOY_CURFEW_CLOSE_TIME_LONG_SYNC, Long.valueOf(this.f128537m));
        }
        this.f128536i = 0L;
        j1.u().d().x(y2.USERINFO_FINDER_TEEN_MODE_ENJOY_TIME_LONG_SYNC, Long.valueOf(this.f128536i));
        j1.u().d().x(y2.USERINFO_FINDER_LAST_SHOW_TEENAGER_REST_TIME_LONG_SYNC, 0L);
    }

    public final void J3() {
        o oVar = this.f128532e;
        Future future = oVar.f425735a;
        boolean z16 = false;
        if (future != null) {
            future.cancel(false);
            oVar.f425735a = null;
            z16 = true;
        }
        if (z16) {
            m2.j("FinderTeenModeLimitVM", "stopCheckTeenModeTimer enjoyFinderMs" + this.f128536i, null);
        }
    }

    public void K3(qq2 info, String source) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(source, "source");
        StringBuilder sb6 = new StringBuilder("updateTeenModeManageConfig: source=");
        sb6.append(source);
        sb6.append(", size=");
        sb6.append(info.getList(2).size());
        sb6.append(", birthY=");
        sb6.append(info.getInteger(0));
        sb6.append(", birthM=");
        sb6.append(info.getInteger(1));
        sb6.append(", visible_info_flag=");
        long j16 = info.getLong(3);
        a.a(2);
        String string = Long.toString(j16, 2);
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        m2.j("FinderTeenModeLimitVM", sb6.toString(), null);
        this.f128540p = info;
        j1.u().d().x(y2.USERINFO_FINDER_SYNC_TEEN_MODE_MANAGE_CONFIG_STRING_SYNC, x8.l(info.toByteArray()));
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        m2.j("FinderTeenModeLimitVM", "FinderTeenModeLimitVM onAppBackground", null);
        J3();
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
    }
}
