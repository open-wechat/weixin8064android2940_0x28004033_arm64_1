package com.tencent.xweb.pinus.sdk;

import gg5.j0;

/* loaded from: classes6.dex */
public class v implements u {
    public j0 A;
    public j0 B;
    public j0 C;
    public j0 D;
    public j0 E;
    public j0 F;
    public j0 G;
    public j0 H;
    public j0 I;

    /* renamed from: J, reason: collision with root package name */
    public j0 f204462J;
    public j0 K;
    public j0 L;
    public j0 M;
    public j0 N;
    public j0 O;
    public j0 P;
    public j0 Q;
    public j0 R;
    public j0 S;
    public j0 T;
    public j0 U;

    /* renamed from: a, reason: collision with root package name */
    public final Object f204463a;

    /* renamed from: b, reason: collision with root package name */
    public j0 f204464b;

    /* renamed from: c, reason: collision with root package name */
    public j0 f204465c;

    /* renamed from: d, reason: collision with root package name */
    public j0 f204466d;

    /* renamed from: e, reason: collision with root package name */
    public j0 f204467e;

    /* renamed from: f, reason: collision with root package name */
    public j0 f204468f;

    /* renamed from: g, reason: collision with root package name */
    public j0 f204469g;

    /* renamed from: h, reason: collision with root package name */
    public j0 f204470h;

    /* renamed from: i, reason: collision with root package name */
    public j0 f204471i;

    /* renamed from: j, reason: collision with root package name */
    public j0 f204472j;

    /* renamed from: k, reason: collision with root package name */
    public j0 f204473k;

    /* renamed from: l, reason: collision with root package name */
    public j0 f204474l;

    /* renamed from: m, reason: collision with root package name */
    public j0 f204475m;

    /* renamed from: n, reason: collision with root package name */
    public j0 f204476n;

    /* renamed from: o, reason: collision with root package name */
    public j0 f204477o;

    /* renamed from: p, reason: collision with root package name */
    public j0 f204478p;

    /* renamed from: q, reason: collision with root package name */
    public j0 f204479q;

    /* renamed from: r, reason: collision with root package name */
    public j0 f204480r;

    /* renamed from: s, reason: collision with root package name */
    public j0 f204481s;

    /* renamed from: t, reason: collision with root package name */
    public j0 f204482t;

    /* renamed from: u, reason: collision with root package name */
    public j0 f204483u;

    /* renamed from: v, reason: collision with root package name */
    public j0 f204484v;

    /* renamed from: w, reason: collision with root package name */
    public j0 f204485w;

    /* renamed from: x, reason: collision with root package name */
    public j0 f204486x;

    /* renamed from: y, reason: collision with root package name */
    public j0 f204487y;

    /* renamed from: z, reason: collision with root package name */
    public j0 f204488z;

    public v(Object obj) {
        this.f204463a = obj;
    }

    public void a(boolean z16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.B;
                if (j0Var == null) {
                    j0Var = new j0(this.f204463a, "setMediaPlaybackRequiresUserGesture", Boolean.TYPE);
                    this.B = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }

    public void b(boolean z16) {
        j0 j0Var;
        try {
            synchronized (this) {
                j0Var = this.Q;
                if (j0Var == null) {
                    j0Var = new j0(this.f204463a, "setVideoPlaybackRequiresUserGesture", Boolean.TYPE);
                    this.Q = j0Var;
                }
            }
            j0Var.b(Boolean.valueOf(z16));
        } catch (UnsupportedOperationException unused) {
        }
    }
}
