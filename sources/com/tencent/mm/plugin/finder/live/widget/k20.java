package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import wq4.ey3;
import wq4.fv6;
import wq4.gc1;
import wq4.gk1;
import wq4.hk1;
import wq4.ok1;
import wq4.qx2;
import wq4.uy0;

/* loaded from: classes3.dex */
public final class k20 {
    public static final n00 R = new n00(null);
    public static long S = 0;
    public static int T = 0;
    public static String U = "";
    public static gk1 V;
    public boolean A;
    public boolean B;
    public int C;
    public final int D;
    public final int E;
    public gc1 F;
    public long G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public boolean f112261J;
    public final int K;
    public String L;
    public String M;
    public j11.w0 N;
    public final Map O;
    public boolean P;
    public long Q;

    /* renamed from: a */
    public final ViewGroup f112262a;

    /* renamed from: b */
    public final aj0.c f112263b;

    /* renamed from: c */
    public final com.tencent.mm.plugin.finder.live.plugin.i f112264c;

    /* renamed from: d */
    public TextView f112265d;

    /* renamed from: e */
    public TextView f112266e;

    /* renamed from: f */
    public TextView f112267f;

    /* renamed from: g */
    public TextView f112268g;

    /* renamed from: h */
    public TextView f112269h;

    /* renamed from: i */
    public TextView f112270i;

    /* renamed from: j */
    public ImageView f112271j;

    /* renamed from: k */
    public TextView f112272k;

    /* renamed from: l */
    public TextView f112273l;

    /* renamed from: m */
    public View f112274m;

    /* renamed from: n */
    public View f112275n;

    /* renamed from: o */
    public com.tencent.mm.ui.widget.dialog.v1 f112276o;

    /* renamed from: p */
    public FrameLayout f112277p;

    /* renamed from: q */
    public LinearLayout f112278q;

    /* renamed from: r */
    public GradientDrawable f112279r;

    /* renamed from: s */
    public FrameLayout f112280s;

    /* renamed from: t */
    public MMRoundCornerImageView f112281t;

    /* renamed from: u */
    public TextView f112282u;

    /* renamed from: v */
    public WeImageView f112283v;

    /* renamed from: w */
    public final x00 f112284w;

    /* renamed from: x */
    public long f112285x;

    /* renamed from: y */
    public boolean f112286y;

    /* renamed from: z */
    public boolean f112287z;

    public k20(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f112262a = root;
        this.f112263b = statusMonitor;
        this.f112264c = basePlugin;
        this.f112284w = new x00(this);
        this.C = -1;
        this.D = 1;
        this.E = 2;
        this.K = 1;
        this.O = new LinkedHashMap();
    }

    public static final void a(k20 k20Var, ok1 ok1Var) throws JSONException, Resources.NotFoundException {
        k20Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "showBottomSheet", null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "team up, show bottom sheet after check", null);
        com.tencent.mm.ui.widget.dialog.v1 v1Var = k20Var.f112276o;
        if (v1Var != null) {
            kotlin.jvm.internal.o.d(v1Var);
            if (v1Var.f()) {
                return;
            }
        }
        Context context = k20Var.f112262a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        k20Var.s(context);
        k20Var.q(ok1Var);
        com.tencent.mm.plugin.finder.live.plugin.i iVar = k20Var.f112264c;
        boolean z16 = ((zd2.v0) iVar.P0(zd2.v0.class)).p4() == null;
        int iIntValue = ((Number) x52.nl.f420481j6.p()).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "[openHalf] playTogetherJumpInfo is null:" + z16 + ", localSwitchValue:" + iIntValue, null);
        if (z16 || iIntValue == 2) {
            com.tencent.mm.ui.widget.dialog.v1 v1Var2 = k20Var.f112276o;
            if (v1Var2 != null) {
                v1Var2.q();
            }
        } else {
            y62.sg sgVar = (y62.sg) iVar.T0(y62.sg.class);
            if (sgVar != null) {
                sgVar.X3(ey3.ClickController, null);
            }
        }
        ok1 ok1Var2 = ((zd2.v0) iVar.P0(zd2.v0.class)).C2;
        switch (((zd2.v0) iVar.P0(zd2.v0.class)).f444247x2) {
            case 2:
                bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                yc2.p0.sd((yc2.p0) mVarC, 9, 0, null, ok1Var2 != null ? yc2.q0.b(ok1Var2) : null, 6, null);
                break;
            case 3:
                bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                yc2.p0.sd((yc2.p0) mVarC2, 11, 0, null, ok1Var2 != null ? yc2.q0.b(ok1Var2) : null, 6, null);
                break;
            case 4:
                bv4.m mVarC3 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                yc2.p0.sd((yc2.p0) mVarC3, 7, 0, null, ok1Var2 != null ? yc2.q0.b(ok1Var2) : null, 6, null);
                break;
            case 5:
                bv4.m mVarC4 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                yc2.p0.sd((yc2.p0) mVarC4, 5, 0, null, ok1Var2 != null ? yc2.q0.b(ok1Var2) : null, 6, null);
                break;
            case 6:
                bv4.m mVarC5 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
                yc2.p0.sd((yc2.p0) mVarC5, 3, 0, null, ok1Var2 != null ? yc2.q0.b(ok1Var2) : null, 6, null);
                break;
            case 7:
                bv4.m mVarC6 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC6, "getService(...)");
                yc2.p0.sd((yc2.p0) mVarC6, 23, 0, null, ok1Var2 != null ? yc2.q0.b(ok1Var2) : null, 6, null);
                break;
            case 8:
                bv4.m mVarC7 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC7, "getService(...)");
                yc2.p0.sd((yc2.p0) mVarC7, 29, 0, null, ok1Var2 != null ? yc2.q0.b(ok1Var2) : null, 6, null);
                break;
        }
    }

    public static final void m(String str, k20 k20Var, int i16) {
        if (str != null) {
            if (!(str.length() > 0)) {
                str = null;
            }
            if (str != null) {
                aj0.c cVar = k20Var.f112263b;
                aj0.b bVar = aj0.b.T1;
                Bundle bundle = new Bundle();
                bundle.putString("PARAM_FINDER_LIVE_GIFT_ID", str);
                bundle.putBoolean("PARAM_FINDER_LIVE_SHOW_SEND_BTN", false);
                bundle.putBoolean("PARAM_FINDER_LIVE_IS_GAME_TEAM_UP_GIFT", true);
                bundle.putInt("PARAM_FINDER_LIVE_GAME_TEAM_UP_GIFT_MODE", i16);
                cVar.statusChange(bVar, bundle);
            }
        }
    }

    public final void b(di5.p pVar) {
        Context context = this.f112262a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strE = np2.c.e(context);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "team up, cgi check join team, userName = " + strE, null);
        if (strE == null || strE.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveVisitorGameTeamWidget", "team up, userName is null", null);
            pVar.invoke(Boolean.TRUE, null);
            return;
        }
        Object obj = ((LinkedHashMap) this.O).get(strE);
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        if (((Boolean) obj).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "team up, is adult, not send cgi", null);
            pVar.invoke(Boolean.TRUE, null);
        } else {
            com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f112264c;
            new g32.r1(((zd2.x0) iVar.P0(zd2.x0.class)).f444313m, ((zd2.x0) iVar.P0(zd2.x0.class)).f444317q.getLong(0), com.tencent.mm.protobuf.g.b(((zd2.x0) iVar.P0(zd2.x0.class)).f444314n), ((zd2.x0) iVar.P0(zd2.x0.class)).f444321u, 1).j().K(new y00(pVar, this, strE));
        }
    }

    public final void c(int i16, String str) {
        fv6 fv6Var;
        if (e()) {
            com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f112264c;
            ok1 ok1Var = ((zd2.v0) iVar.P0(zd2.v0.class)).C2;
            gk1 gk1Var = V;
            StringBuilder sb6 = new StringBuilder("checkCanJumpGame lastLiveId:");
            sb6.append(S);
            sb6.append(", curMode:");
            sb6.append(i16);
            sb6.append(", lastClickGameTeamMode:");
            sb6.append(T);
            sb6.append(", lastClickGameInfo:");
            String string = null;
            sb6.append(gk1Var != null ? gk1Var.getString(3) : null);
            sb6.append(", gameTeamInfo:");
            String str2 = "";
            sb6.append(ah0.b0.g(ok1Var == null ? "" : ok1Var));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", sb6.toString(), null);
            if (i16 == T) {
                ok1 ok1Var2 = ((zd2.v0) iVar.P0(zd2.v0.class)).C2;
                int i17 = T;
                if ((i17 == 0 || i17 == 1 || ok1Var2 == null) || ok1Var == null) {
                    return;
                }
                if (((zd2.v0) iVar.P0(zd2.v0.class)).f444247x2 != T) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "anchor teamUpMode change. svrGameTeamUpMode = " + ((zd2.v0) iVar.P0(zd2.v0.class)).f444247x2 + ", lastClickGameTeamMode = " + T, null);
                    return;
                }
                int integer = ok1Var.getInteger(0);
                ViewGroup viewGroup = this.f112262a;
                if (integer == 4 || ok1Var.getInteger(5) == 0) {
                    Context context = viewGroup.getContext();
                    int i18 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                    com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
                    com.tencent.mm.plugin.finder.assist.b3 b3Var = com.tencent.mm.plugin.finder.assist.b3.f96532a;
                    Context context2 = viewGroup.getContext();
                    kotlin.jvm.internal.o.f(context2, "getContext(...)");
                    b4Var.f198353c = b3Var.i(context2, i16);
                    b4Var.c();
                    return;
                }
                this.f112261J = true;
                uy0 uy0Var = (uy0) ok1Var.getCustom(21);
                String string2 = uy0Var != null ? uy0Var.getString(1) : null;
                if (!(string2 == null || string2.length() == 0)) {
                    uy0 uy0Var2 = (uy0) ok1Var.getCustom(21);
                    if (uy0Var2 != null) {
                        string = uy0Var2.getString(1);
                    }
                } else if (gk1Var != null) {
                    string = gk1Var.getString(3);
                }
                n00 n00Var = R;
                com.tencent.mm.plugin.finder.live.plugin.i iVar2 = this.f112264c;
                Context context3 = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                String str3 = U;
                com.tencent.mm.plugin.finder.assist.b3 b3Var2 = com.tencent.mm.plugin.finder.assist.b3.f96532a;
                boolean zA = n00Var.a(ok1Var);
                int i19 = T;
                if (!n00Var.a(ok1Var) ? string != null : (fv6Var = (fv6) ok1Var.getCustom(18)) != null && (string = fv6Var.getString(4)) != null) {
                    str2 = string;
                }
                String str4 = str2;
                Context context4 = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context4, "getContext(...)");
                hk1 hk1Var = ((zd2.v0) iVar.P0(zd2.v0.class)).S5;
                n00Var.b(iVar2, context3, gk1Var, ok1Var, str3, b3Var2.g(zA, i19, str4, context4, hk1Var != null ? hk1Var.getInteger(5) : -1), new z00(this), ((zd2.v0) iVar.P0(zd2.v0.class)).D2);
            }
        }
    }

    public final void d(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "checkHighlightBtn, from:" + str, null);
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f112264c;
        if (!this.H) {
            boolean z16 = this.I;
        }
    }

    public final boolean e() {
        long j16 = S;
        return j16 != 0 && j16 == ((zd2.x0) this.f112264c.P0(zd2.x0.class)).f444317q.getLong(0);
    }

    public final void f() {
        if (this.P) {
            return;
        }
        this.P = true;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f112264c;
        i62.r rVar = new i62.r(((zd2.x0) iVar.P0(zd2.x0.class)).f444313m, ((zd2.x0) iVar.P0(zd2.x0.class)).f444317q.getLong(0), com.tencent.mm.protobuf.g.b(((zd2.x0) iVar.P0(zd2.x0.class)).f444314n), ((zd2.x0) iVar.P0(zd2.x0.class)).f444321u, 0, null, false, 112, null);
        ViewGroup viewGroup = this.f112262a;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        rVar.q(context, viewGroup.getContext().getResources().getString(R.string.f9y), 500L);
        rVar.j().K(new b10(this));
    }

    public final void g(int i16) {
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f112264c;
        gc1 gc1Var = ((zd2.v0) iVar.P0(zd2.v0.class)).I2;
        if (gc1Var == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "doFinderLiveRespondGameInvitation", null);
        long j16 = ((zd2.x0) iVar.P0(zd2.x0.class)).f444313m;
        long j17 = ((zd2.x0) iVar.P0(zd2.x0.class)).f444317q.getLong(0);
        String str = ((zd2.x0) iVar.P0(zd2.x0.class)).f444321u;
        String string = gc1Var.getString(3);
        if (string == null) {
            string = "";
        }
        new g32.w1(j16, j17, str, string, i16).j().K(d10.f111523a);
    }

    public final void h(int i16) {
        if (this.f112286y) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "doing preload CgiFinderLiveGetGameTeamInfo", null);
            return;
        }
        if (this.A && i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "is showing join game guide", null);
            return;
        }
        this.f112286y = true;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f112264c;
        gk1 gk1Var = ((zd2.v0) iVar.P0(zd2.v0.class)).f444216s2;
        if (gk1Var == null) {
            return;
        }
        new i62.r(((zd2.x0) iVar.P0(zd2.x0.class)).f444313m, ((zd2.x0) iVar.P0(zd2.x0.class)).f444317q.getLong(0), com.tencent.mm.protobuf.g.b(((zd2.x0) iVar.P0(zd2.x0.class)).f444314n), ((zd2.x0) iVar.P0(zd2.x0.class)).f444321u, 0, null, false, 112, null).j().K(new e10(this, i16, gk1Var));
    }

    public final String i(int i16, int i17) {
        lf0.g gVar = new lf0.g();
        gVar.s("reddot", Integer.valueOf(i16));
        gVar.s("type", Integer.valueOf(i17));
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final String j(int i16, int i17) {
        lf0.g gVar = new lf0.g();
        gVar.s("gift", Integer.valueOf(i16));
        gVar.s("type", Integer.valueOf(i17));
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final void k(boolean z16) {
        qi qiVar;
        qi qiVar2;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f112264c;
        com.tencent.mm.plugin.finder.live.plugin.ci ciVar = (com.tencent.mm.plugin.finder.live.plugin.ci) iVar.W0(com.tencent.mm.plugin.finder.live.plugin.ci.class);
        if ((ciVar == null || (qiVar2 = ciVar.f106240p) == null) ? false : kotlin.jvm.internal.o.b(qiVar2.c(), Boolean.TRUE)) {
            com.tencent.mm.plugin.finder.live.plugin.ci ciVar2 = (com.tencent.mm.plugin.finder.live.plugin.ci) iVar.W0(com.tencent.mm.plugin.finder.live.plugin.ci.class);
            if (ciVar2 != null && (qiVar = ciVar2.f106240p) != null) {
                qiVar.a();
            }
            l();
            if (z16) {
                ((zd2.v0) iVar.P0(zd2.v0.class)).L2 = true;
            }
        }
    }

    public final void l() {
        this.f112287z = false;
        this.A = false;
        aj0.c.e(this.f112263b, aj0.b.f3787n4, null, 2, null);
    }

    public final boolean n(ok1 ok1Var) {
        if (((qx2) ok1Var.getCustom(7)) != null) {
            qx2 qx2Var = (qx2) ok1Var.getCustom(7);
            if ((qx2Var != null ? qx2Var.getString(1) : null) != null) {
                qx2 qx2Var2 = (qx2) ok1Var.getCustom(7);
                if ((qx2Var2 != null ? qx2Var2.getInteger(11) : -1) > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(int r21, wq4.ok1 r22, wq4.gk1 r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.k20.o(int, wq4.ok1, wq4.gk1, java.lang.String):void");
    }

    public final void p(ok1 gameTeamInfo) {
        kotlin.jvm.internal.o.g(gameTeamInfo, "gameTeamInfo");
        int i16 = ((zd2.v0) this.f112264c.P0(zd2.v0.class)).f444247x2;
        ViewGroup viewGroup = this.f112262a;
        if (i16 == 1) {
            tw4.u7.g(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.czl));
        } else {
            viewGroup.postDelayed(new r10(gameTeamInfo, this), 100L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:611:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:650:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:652:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:777:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:780:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:781:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:783:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:787:0x0601  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(wq4.ok1 r35) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2131
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.k20.q(wq4.ok1):void");
    }

    public final void r() throws JSONException {
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f112264c;
        ok1 ok1Var = ((zd2.v0) iVar.P0(zd2.v0.class)).C2;
        switch (((zd2.v0) iVar.P0(zd2.v0.class)).f444247x2) {
            case 2:
                bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                yc2.p0.sd((yc2.p0) mVarC, 10, 0, null, ok1Var != null ? yc2.q0.b(ok1Var) : null, 6, null);
                break;
            case 3:
                bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                yc2.p0.sd((yc2.p0) mVarC2, 12, 0, null, ok1Var != null ? yc2.q0.b(ok1Var) : null, 6, null);
                break;
            case 4:
                bv4.m mVarC3 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                yc2.p0.sd((yc2.p0) mVarC3, 8, 0, null, ok1Var != null ? yc2.q0.b(ok1Var) : null, 6, null);
                break;
            case 5:
                bv4.m mVarC4 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                yc2.p0.sd((yc2.p0) mVarC4, 6, 0, null, ok1Var != null ? yc2.q0.b(ok1Var) : null, 6, null);
                break;
            case 6:
                bv4.m mVarC5 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
                yc2.p0.sd((yc2.p0) mVarC5, 4, 0, null, ok1Var != null ? yc2.q0.b(ok1Var) : null, 6, null);
                break;
            case 7:
                bv4.m mVarC6 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC6, "getService(...)");
                yc2.p0.sd((yc2.p0) mVarC6, 24, 0, null, ok1Var != null ? yc2.q0.b(ok1Var) : null, 6, null);
                break;
            case 8:
                bv4.m mVarC7 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC7, "getService(...)");
                yc2.p0.sd((yc2.p0) mVarC7, 30, 0, null, ok1Var != null ? yc2.q0.b(ok1Var) : null, 6, null);
                break;
        }
    }

    public final void s(Context context) {
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(context, 0, true, true);
        this.f112276o = v1Var;
        v1Var.j(R.layout.dah);
        v1Var.f198618f.findViewById(R.id.ez6).setOnClickListener(new w10(v1Var, this));
        if (context.getResources().getConfiguration().orientation == 2) {
            ViewGroup.LayoutParams layoutParams = v1Var.f198618f.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = com.tencent.mm.ui.nk.b(context).y;
                layoutParams.height = -1;
            }
            v1Var.A = com.tencent.mm.ui.nk.b(context).y;
            v1Var.l(Boolean.TRUE);
        }
        this.f112265d = (TextView) v1Var.f198618f.findViewById(R.id.ez7);
        this.f112266e = (TextView) v1Var.f198618f.findViewById(R.id.ez8);
        this.f112267f = (TextView) v1Var.f198618f.findViewById(R.id.ez9);
        this.f112268g = (TextView) v1Var.f198618f.findViewById(R.id.eyz);
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        float f16 = (17.0f * displayMetrics.density) / context.getResources().getDisplayMetrics().density;
        TextView textView = this.f112268g;
        if (textView != null) {
            textView.setTextSize(1, f16);
        }
        this.f112270i = (TextView) v1Var.f198618f.findViewById(R.id.auw);
        this.f112272k = (TextView) v1Var.f198618f.findViewById(R.id.ffh);
        this.f112273l = (TextView) v1Var.f198618f.findViewById(R.id.ffj);
        this.f112271j = (ImageView) v1Var.f198618f.findViewById(R.id.ffi);
        this.f112269h = (TextView) v1Var.f198618f.findViewById(R.id.ez_);
        this.f112274m = v1Var.f198618f.findViewById(R.id.gpr);
        this.f112275n = v1Var.f198618f.findViewById(R.id.gpq);
        v1Var.f198618f.setBackground(null);
        this.f112277p = (FrameLayout) v1Var.f198618f.findViewById(R.id.ez3);
        this.f112278q = (LinearLayout) v1Var.f198618f.findViewById(R.id.ez2);
        this.f112280s = (FrameLayout) v1Var.f198618f.findViewById(R.id.ez4);
        this.f112281t = (MMRoundCornerImageView) v1Var.f198618f.findViewById(R.id.ez1);
        this.f112282u = (TextView) v1Var.f198618f.findViewById(R.id.ez5);
        this.f112283v = (WeImageView) v1Var.f198618f.findViewById(R.id.ez0);
        FrameLayout frameLayout = this.f112277p;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        FrameLayout frameLayout2 = this.f112277p;
        if (frameLayout2 != null) {
            frameLayout2.setOnClickListener(new x10(this));
        }
        FrameLayout frameLayout3 = this.f112277p;
        if (frameLayout3 != null) {
            frameLayout3.setOnTouchListener(new y10(this));
        }
        FrameLayout frameLayout4 = this.f112280s;
        if (frameLayout4 == null) {
            return;
        }
        frameLayout4.setVisibility(8);
    }

    public final void t() {
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f112264c;
        long j16 = ((zd2.v0) iVar.P0(zd2.v0.class)).J2;
        this.G = j16;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "set lastGameInvitationSeq to :%d", Long.valueOf(j16));
        ((zd2.v0) iVar.P0(zd2.v0.class)).K2 = this.G;
    }

    public final void u(gk1 gk1Var, ok1 ok1Var) throws Resources.NotFoundException {
        String string;
        int integer;
        qi qiVar;
        qi qiVar2;
        qi qiVar3;
        qi qiVar4;
        qi qiVar5;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f112264c;
        com.tencent.mm.plugin.finder.live.plugin.ci ciVar = (com.tencent.mm.plugin.finder.live.plugin.ci) iVar.W0(com.tencent.mm.plugin.finder.live.plugin.ci.class);
        qi qiVar6 = ciVar != null ? ciVar.f106240p : null;
        if (qiVar6 != null) {
            qiVar6.setMListener(new e20(this, ok1Var));
        }
        com.tencent.mm.plugin.finder.live.plugin.ci ciVar2 = (com.tencent.mm.plugin.finder.live.plugin.ci) iVar.W0(com.tencent.mm.plugin.finder.live.plugin.ci.class);
        qi qiVar7 = ciVar2 != null ? ciVar2.f106240p : null;
        if (qiVar7 != null) {
            qiVar7.setMCloseListener(new f20(this, ok1Var));
        }
        com.tencent.mm.plugin.finder.live.plugin.ci ciVar3 = (com.tencent.mm.plugin.finder.live.plugin.ci) iVar.W0(com.tencent.mm.plugin.finder.live.plugin.ci.class);
        if (ciVar3 != null && (qiVar5 = ciVar3.f106240p) != null) {
            qiVar5.e(ok1Var.getString(1), false);
        }
        com.tencent.mm.plugin.finder.live.plugin.ci ciVar4 = (com.tencent.mm.plugin.finder.live.plugin.ci) iVar.W0(com.tencent.mm.plugin.finder.live.plugin.ci.class);
        if (ciVar4 != null && (qiVar4 = ciVar4.f106240p) != null) {
            String string2 = ok1Var.getString(3);
            String string3 = ok1Var.getString(19);
            qx2 qx2Var = (qx2) ok1Var.getCustom(7);
            qiVar4.d(string2, string3, qx2Var != null ? qx2Var.getInteger(11) : 0);
        }
        String str = ((zd2.v0) iVar.P0(zd2.v0.class)).f444240w2;
        if (ok1Var != null && ok1Var.getInteger(8) == 1) {
            integer = ok1Var.getInteger(8);
            string = ok1Var.getString(9);
        } else {
            string = str;
            integer = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "show guide, " + ok1Var.getString(1) + ' ' + ok1Var.getString(3) + " teamup_gift_status:" + integer, null);
        if (integer == 1) {
            com.tencent.mm.plugin.finder.live.plugin.ci ciVar5 = (com.tencent.mm.plugin.finder.live.plugin.ci) iVar.W0(com.tencent.mm.plugin.finder.live.plugin.ci.class);
            if (ciVar5 != null && (qiVar3 = ciVar5.f106240p) != null) {
                qiVar3.setGiftTitle(string);
            }
        } else {
            com.tencent.mm.plugin.finder.live.plugin.ci ciVar6 = (com.tencent.mm.plugin.finder.live.plugin.ci) iVar.W0(com.tencent.mm.plugin.finder.live.plugin.ci.class);
            if (ciVar6 != null && (qiVar = ciVar6.f106240p) != null) {
                qiVar.setGiftTitle("");
            }
        }
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).rd(j(integer, 17));
        this.A = true;
        this.f112287z = false;
        com.tencent.mm.plugin.finder.live.plugin.ci ciVar7 = (com.tencent.mm.plugin.finder.live.plugin.ci) iVar.W0(com.tencent.mm.plugin.finder.live.plugin.ci.class);
        if ((ciVar7 == null || (qiVar2 = ciVar7.f106240p) == null || qiVar2.f()) ? false : true) {
            this.A = false;
        }
        aj0.c.e(this.f112263b, aj0.b.f3783m4, null, 2, null);
    }
}
