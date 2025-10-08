package com.tencent.mm.plugin.transvoice.model;

import android.content.Context;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import kotlin.jvm.internal.i;
import rd5.t0;

/* loaded from: classes7.dex */
public final class g {

    /* renamed from: J, reason: collision with root package name */
    public static final g f165402J = f.f165401a;
    public long A;
    public long B;
    public long C;
    public int D;
    public int F;
    public int G;
    public int I;

    /* renamed from: a, reason: collision with root package name */
    public boolean f165403a;

    /* renamed from: b, reason: collision with root package name */
    public long f165404b;

    /* renamed from: c, reason: collision with root package name */
    public int f165405c;

    /* renamed from: d, reason: collision with root package name */
    public int f165406d;

    /* renamed from: e, reason: collision with root package name */
    public long f165407e;

    /* renamed from: f, reason: collision with root package name */
    public int f165408f;

    /* renamed from: g, reason: collision with root package name */
    public int f165409g;

    /* renamed from: h, reason: collision with root package name */
    public int f165410h;

    /* renamed from: i, reason: collision with root package name */
    public int f165411i;

    /* renamed from: j, reason: collision with root package name */
    public long f165412j;

    /* renamed from: k, reason: collision with root package name */
    public long f165413k;

    /* renamed from: l, reason: collision with root package name */
    public int f165414l;

    /* renamed from: m, reason: collision with root package name */
    public int f165415m;

    /* renamed from: n, reason: collision with root package name */
    public int f165416n;

    /* renamed from: o, reason: collision with root package name */
    public long f165417o;

    /* renamed from: p, reason: collision with root package name */
    public int f165418p;

    /* renamed from: q, reason: collision with root package name */
    public int f165419q;

    /* renamed from: r, reason: collision with root package name */
    public int f165420r;

    /* renamed from: s, reason: collision with root package name */
    public int f165421s;

    /* renamed from: t, reason: collision with root package name */
    public int f165422t;

    /* renamed from: u, reason: collision with root package name */
    public int f165423u;

    /* renamed from: v, reason: collision with root package name */
    public int f165424v;

    /* renamed from: w, reason: collision with root package name */
    public int f165425w;

    /* renamed from: x, reason: collision with root package name */
    public int f165426x;

    /* renamed from: y, reason: collision with root package name */
    public int f165427y;

    /* renamed from: z, reason: collision with root package name */
    public long f165428z;
    public int E = 1;
    public String H = "";

    public g(i iVar) {
    }

    public final void a() {
        this.f165404b = 0L;
        this.f165405c = 0;
        this.f165406d = 0;
        this.f165407e = 0L;
        this.f165408f = 0;
        this.f165409g = 0;
        this.f165411i = 0;
        this.f165412j = 0L;
        this.f165413k = 0L;
        this.f165414l = 0;
        this.f165415m = 0;
        this.f165416n = 0;
        this.f165417o = 0L;
        this.f165418p = 0;
        this.f165419q = 0;
        this.f165420r = 0;
        this.f165421s = 0;
        this.f165422t = 0;
        this.f165423u = 0;
        this.f165424v = 0;
        this.f165425w = 0;
        this.f165426x = 0;
        this.f165427y = 0;
        this.f165428z = 0L;
        this.A = 0L;
        this.B = 0L;
        this.C = 0L;
        this.D = 0;
        this.E = 1;
        this.F = 0;
        this.G = 0;
        this.H = "";
        this.I = 0;
    }

    public final void b(int i16) {
        int iD;
        if (!this.f165403a) {
            a();
            return;
        }
        this.f165403a = false;
        this.f165410h = i16;
        Context context = a3.f181960a;
        if (!nt4.d.f314665h) {
            iD = w4.d(context);
        } else if (nt4.d.f314662e == -100) {
            iD = w4.d(context);
            nt4.d.f314662e = iD;
        } else {
            ((t0) t0.f344539d).h(new nt4.c(context), "SystemServiceCallingCache-UpdateNetWorkCache");
            m2.j("NetWorkCache", "getIOSNetTypeFromCache, iosNetworkType = " + nt4.d.f314662e, null);
            iD = nt4.d.f314662e;
        }
        this.f165411i = iD;
        g0.INSTANCE.c(17164, Long.valueOf(this.f165404b), Integer.valueOf(this.f165405c), Integer.valueOf(this.f165406d), Long.valueOf(this.f165407e), Integer.valueOf(this.f165408f), Integer.valueOf(this.f165409g), Integer.valueOf(this.f165410h), Integer.valueOf(this.f165411i), Long.valueOf(this.f165412j), Long.valueOf(this.f165413k), Integer.valueOf(this.f165414l), Integer.valueOf(this.f165415m), Integer.valueOf(this.f165416n), Long.valueOf(this.f165417o), Integer.valueOf(this.f165418p), Integer.valueOf(this.f165419q), Integer.valueOf(this.f165420r), Integer.valueOf(this.f165421s), Integer.valueOf(this.f165422t), Integer.valueOf(this.f165423u), Integer.valueOf(a3.f181960a.getResources().getDisplayMetrics().widthPixels), Integer.valueOf(a3.f181960a.getResources().getDisplayMetrics().heightPixels), Integer.valueOf(this.f165424v), Integer.valueOf(this.f165425w), Integer.valueOf(this.f165426x), Integer.valueOf(this.f165427y), Long.valueOf(this.f165428z), Long.valueOf(this.A), Long.valueOf(this.B), Long.valueOf(this.C), Integer.valueOf(this.D), Integer.valueOf(this.E), Integer.valueOf(this.F), Integer.valueOf(this.G), this.H, Integer.valueOf(this.I));
        a();
    }
}
