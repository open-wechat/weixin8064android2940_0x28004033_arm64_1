package com.tencent.mm.plugin.shake.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.r9;
import nt0.i8;
import nt0.n8;
import nt0.w1;
import vr.v1;

/* loaded from: classes7.dex */
public class d implements vo4.a, ht4.x0, i8 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f152496d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f152497e;

    /* renamed from: f, reason: collision with root package name */
    public d3 f152498f;

    public d(Context context) {
        this.f152497e = context;
    }

    public static void a(Context context, boolean z16, r9 r9Var) {
        ((rd5.t0) rd5.t0.f344539d).j(new c(tw4.e1.P(context, context.getString(R.string.f46545yv), context.getString(z16 ? R.string.iwq : R.string.iww), true, true, null), new b(z16, r9Var)), 1500L);
    }

    @Override // nt0.i8
    public void Q() {
        d();
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, d3 d3Var, boolean z16, int i16) {
        nh5.a.g(null, rVar != null);
        nh5.a.g(null, d3Var != null);
        nh5.a.g(null, d3.s4(d3Var.h1()));
        n8.b().q().a(this);
        n8.b().a(this);
        this.f152498f = d3Var;
        this.f152496d = rVar;
        ((com.tencent.mm.ui.base.preference.h0) rVar).g(R.xml.f50377a0);
        d();
        return true;
    }

    @Override // vo4.a
    public boolean b(String str) {
        boolean z16 = x8.f182599a;
        if ((str == null ? "" : str).length() <= 0) {
            return false;
        }
        boolean zEquals = str.equals("contact_info_shake_go_shake");
        Context context = this.f152497e;
        if (zEquals) {
            ((eq3.b0) ((k90.j) bv4.n0.c(k90.j.class))).aa(context, new Intent(), true);
            ((Activity) context).finish();
            return true;
        }
        if (str.equals("contact_info_shake_install")) {
            a(context, true, null);
            return true;
        }
        if (!str.equals("contact_info_shake_uninstall")) {
            m2.e("MicroMsg.ContactWidgetShake", "handleEvent : unExpected key = ".concat(str), null);
            return false;
        }
        Context context2 = this.f152497e;
        tw4.e1.z(context2, context2.getString(R.string.iws), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new a(this), null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    public final void d() {
        ?? r06 = (w1.o() & 256) == 0 ? 1 : 0;
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f152496d).h("contact_info_header_helper");
        if (helperHeaderPreference != 0) {
            helperHeaderPreference.T(this.f152498f.h1(), this.f152498f.l2(), this.f152497e.getString(R.string.bha));
            helperHeaderPreference.V(r06);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f152496d).m("contact_info_shake_install", r06);
        ((com.tencent.mm.ui.base.preference.h0) this.f152496d).m("contact_info_shake_go_shake", r06 ^ 1);
        ((com.tencent.mm.ui.base.preference.h0) this.f152496d).m("contact_info_shake_uninstall", r06 ^ 1);
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        int iO1 = x8.o1(obj, 0);
        if (y0Var != n8.b().q() || iO1 <= 0) {
            m2.e("MicroMsg.ContactWidgetShake", "onNotifyChange error obj:%d stg:%s", Integer.valueOf(iO1), y0Var);
        } else if (iO1 == 7 || iO1 == 34) {
            d();
        }
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // vo4.a
    public boolean onDetach() {
        n8.b().q().e(this);
        n8.b().H(this);
        ((f7) ((ur.d) ((v1) bv4.n0.c(v1.class))).aa()).Ca();
        return true;
    }
}
