package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import java.util.HashMap;
import wq4.hu;

/* loaded from: classes2.dex */
public final class n2 extends a6 {

    /* renamed from: s, reason: collision with root package name */
    public static final rj.l f117144s = new rj.l(100);

    /* renamed from: t, reason: collision with root package name */
    public static boolean f117145t;

    /* renamed from: u, reason: collision with root package name */
    public static String f117146u;

    /* renamed from: v, reason: collision with root package name */
    public static String f117147v;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f117148e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f117149f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f117150g;

    /* renamed from: h, reason: collision with root package name */
    public String f117151h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f117152i;

    /* renamed from: m, reason: collision with root package name */
    public long f117153m;

    /* renamed from: n, reason: collision with root package name */
    public int f117154n;

    /* renamed from: o, reason: collision with root package name */
    public long f117155o;

    /* renamed from: p, reason: collision with root package name */
    public long f117156p;

    /* renamed from: q, reason: collision with root package name */
    public final rj.l f117157q;

    /* renamed from: r, reason: collision with root package name */
    public int f117158r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f117148e = new HashMap();
        this.f117149f = oh5.h.a(new k2(activity));
        this.f117150g = oh5.h.a(new m2(activity));
        this.f117151h = "";
        this.f117152i = oh5.h.a(new l2(this));
        this.f117157q = new rj.l(100);
    }

    public final void B3(int i16, int i17, int i18) {
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "cgi start, id: " + i16 + ", bizType: " + i17 + ", tabType: " + i18, null);
        this.f117148e.put(Integer.valueOf(i16), new h2(i16, i17, i18, 0L, 0L, 0L, 0L, 0L, 0L, 0, null, null, 0, 0L, 0L, 32760, null));
    }

    public final boolean C3() {
        String str = (String) ((oh5.n) this.f117149f).getValue();
        kotlin.jvm.internal.o.f(str, "<get-exportUsername>(...)");
        return str.length() > 0;
    }

    public final void D3(int i16, int i17, qp2.g gVar) {
        Integer num;
        HashMap map;
        hu huVar;
        h2 h2Var = (h2) this.f117148e.get(Integer.valueOf(i16));
        if (h2Var != null) {
            long jC = nt0.kc.c();
            h2Var.f116835d = jC - h2Var.f116845n;
            h2Var.f116844m = i17;
            h2Var.f116841j = 1;
            h2Var.f116846o = jC;
            if (gVar != null && (huVar = gVar.f338746c) != null) {
                h2Var.f116836e = huVar.f401039e - huVar.f401038d;
                h2Var.f116838g = huVar.f401041g - huVar.f401040f;
                h2Var.f116837f = huVar.f401043i - huVar.f401042h;
                h2Var.f116839h = huVar.f401045n - huVar.f401044m;
                h2Var.f116840i = huVar.f401047p - huVar.f401046o;
            }
            h2Var.f116842k = gVar != null ? gVar.f338744a : null;
            h2Var.f116843l = gVar != null ? gVar.f338745b : null;
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            FinderProfileTabUIC finderProfileTabUIC = (FinderProfileTabUIC) zVar.a((AppCompatActivity) context).e(FinderProfileTabUIC.class);
            if (finderProfileTabUIC == null || (map = finderProfileTabUIC.D) == null || (num = (Integer) map.get(Integer.valueOf(h2Var.f116834c))) == null) {
                num = -1;
            }
            if (num != null && num.intValue() == 0) {
                if (this.f117155o == 0) {
                    this.f117155o = nt0.kc.c() - this.f117153m;
                }
                this.f117156p = 1L;
            }
            com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "updateCgiInfoAfterCgi, id: " + i16 + ", totCost: " + h2Var.f116835d + ", ret: " + h2Var.f116844m, null);
        }
    }

    public final String getUsername() {
        String str = (String) ((oh5.n) this.f117150g).getValue();
        return str.length() == 0 ? this.f117151h : str;
    }

    public final boolean isSelf() {
        return k12.b.f285577e.h(getUsername());
    }

    public final boolean isSelfFlag() {
        return ((Boolean) ((oh5.n) this.f117152i).getValue()).booleanValue();
    }
}
