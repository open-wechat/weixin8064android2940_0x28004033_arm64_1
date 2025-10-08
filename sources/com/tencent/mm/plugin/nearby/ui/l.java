package com.tencent.mm.plugin.nearby.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.r9;
import com.tencent.mm.ui.widget.dialog.r3;
import nt0.na;
import nt0.w1;
import vr.v1;

/* loaded from: classes7.dex */
public class l implements vo4.a, ht4.x0, com.tencent.mm.modelbase.u0 {

    /* renamed from: n, reason: collision with root package name */
    public static boolean f143328n = true;

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f143329d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f143330e;

    /* renamed from: f, reason: collision with root package name */
    public d3 f143331f;

    /* renamed from: g, reason: collision with root package name */
    public r3 f143332g;

    /* renamed from: h, reason: collision with root package name */
    public sb3.f f143333h;

    /* renamed from: i, reason: collision with root package name */
    public final View f143334i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.g0 f143335m = null;

    public l(Context context) {
        this.f143330e = context;
        this.f143334i = View.inflate(context, R.layout.bpr, null);
        rg0.j1.d().a(148, this);
    }

    public static void a(Context context, boolean z16, r9 r9Var) {
        String string = context.getString(z16 ? R.string.iwq : R.string.iww);
        f143328n = z16;
        ((rd5.t0) rd5.t0.f344539d).j(new j(tw4.e1.P(context, context.getString(R.string.f46545yv), string, true, true, null), new i(z16, r9Var)), 1500L);
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, d3 d3Var, boolean z16, int i16) {
        nh5.a.g(null, rVar != null);
        nh5.a.g(null, d3Var != null);
        nh5.a.g(null, d3.V3(d3Var.h1()));
        rg0.j1.u().d().a(this);
        this.f143331f = d3Var;
        this.f143329d = rVar;
        f143328n = true;
        ((com.tencent.mm.ui.base.preference.h0) rVar).g(R.xml.f50368s);
        d();
        return true;
    }

    @Override // vo4.a
    public boolean b(String str) {
        boolean z16 = x8.f182599a;
        if ((str == null ? "" : str).length() <= 0) {
            return false;
        }
        boolean zEquals = str.equals("contact_info_lbs_go_lbs");
        Context context = this.f143330e;
        if (!zEquals) {
            if (str.equals("contact_info_lbs_install")) {
                a(context, true, null);
                return true;
            }
            if (str.equals("contact_info_lbs_clear_info")) {
                tw4.e1.n(context, R.string.h5w, R.string.h5v, new g(this), new h(this));
                return true;
            }
            if (str.equals("contact_info_lbs_uninstall")) {
                tw4.e1.z(context, context.getString(R.string.iws), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new c(this), null);
                return true;
            }
            m2.e("MicroMsg.ContactWidgetLBS", "handleEvent : unExpected key = ".concat(str), null);
            return false;
        }
        Boolean bool = (Boolean) rg0.j1.u().d().l(4103, null);
        if (bool == null || !bool.booleanValue()) {
            oq4.l.h(context, "nearby", ".ui.NearbyFriendsIntroUI");
        } else {
            na naVarB = na.b();
            if (naVarB == null) {
                oq4.l.h(context, "nearby", ".ui.NearbyPersonalInfoUI");
            } else {
                String strD = naVarB.d();
                if (strD == null) {
                    strD = "";
                }
                String strC = naVarB.c();
                if (strC == null) {
                    strC = "";
                }
                int i16 = naVarB.f314349b;
                if (strD.equals("") || strC.equals("") || i16 == 0) {
                    oq4.l.h(context, "nearby", ".ui.NearbyPersonalInfoUI");
                } else {
                    Boolean bool2 = (Boolean) rg0.j1.u().d().l(4104, null);
                    if (bool2 == null || !bool2.booleanValue()) {
                        oo4.a.a(context, new Intent());
                        ((Activity) context).finish();
                    } else {
                        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f143335m;
                        if (g0Var == null) {
                            this.f143335m = tw4.e1.w(context, context.getString(R.string.f46545yv), null, this.f143334i, new d(this), new e(this));
                        } else {
                            g0Var.show();
                        }
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    public final void d() {
        ?? r06 = (w1.o() & 512) == 0 ? 1 : 0;
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f143329d).h("contact_info_header_helper");
        helperHeaderPreference.T(this.f143331f.h1(), this.f143331f.l2(), this.f143330e.getString(R.string.bea));
        helperHeaderPreference.V(r06);
        ((com.tencent.mm.ui.base.preference.h0) this.f143329d).m("contact_info_lbs_install", r06);
        ((com.tencent.mm.ui.base.preference.h0) this.f143329d).m("contact_info_lbs_go_lbs", r06 ^ 1);
        ((com.tencent.mm.ui.base.preference.h0) this.f143329d).m("contact_info_lbs_clear_info", r06 ^ 1);
        ((com.tencent.mm.ui.base.preference.h0) this.f143329d).m("contact_info_lbs_uninstall", r06 ^ 1);
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        int iO1 = x8.o1(obj, 0);
        if (y0Var != rg0.j1.u().d() || iO1 <= 0) {
            m2.e("MicroMsg.ContactWidgetLBS", "onNotifyChange error obj:%d stg:%s", Integer.valueOf(iO1), y0Var);
        } else if (iO1 == 40 || iO1 == 34 || iO1 == 7) {
            d();
        }
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // vo4.a
    public boolean onDetach() {
        rg0.j1.u().d().e(this);
        rg0.j1.d().s(148, this);
        ((f7) ((ur.d) ((v1) bv4.n0.c(v1.class))).aa()).Ca();
        return true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        int i18;
        if (this.f143333h == null && ((sb3.f) n1Var).L() == 2) {
            return;
        }
        m2.j("MicroMsg.ContactWidgetLBS", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        if (n1Var.getType() != 148) {
            return;
        }
        r3 r3Var = this.f143332g;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f143332g = null;
        }
        if (i16 == 0 && i17 == 0) {
            rg0.j1.u().d().w(4104, Boolean.TRUE);
            i18 = R.string.h5y;
        } else {
            i18 = R.string.h5x;
        }
        if (((sb3.f) n1Var).L() == 2 && f143328n) {
            tw4.e1.m(this.f143330e, i18, R.string.f46545yv, new k(this));
            this.f143333h = null;
        }
    }
}
