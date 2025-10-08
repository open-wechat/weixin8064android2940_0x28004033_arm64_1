package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes12.dex */
public class r0 {
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public float A;
    public boolean B;
    public VelocityTracker C;

    /* renamed from: b, reason: collision with root package name */
    public int f124871b;

    /* renamed from: c, reason: collision with root package name */
    public int f124872c;

    /* renamed from: d, reason: collision with root package name */
    public int f124873d;

    /* renamed from: e, reason: collision with root package name */
    public int f124874e;

    /* renamed from: f, reason: collision with root package name */
    public int f124875f;

    /* renamed from: h, reason: collision with root package name */
    public final Handler f124877h;

    /* renamed from: i, reason: collision with root package name */
    public final p0 f124878i;

    /* renamed from: j, reason: collision with root package name */
    public m0 f124879j;

    /* renamed from: k, reason: collision with root package name */
    public o0 f124880k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f124881l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f124882m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f124883n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f124884o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f124885p;

    /* renamed from: q, reason: collision with root package name */
    public MotionEvent f124886q;

    /* renamed from: r, reason: collision with root package name */
    public MotionEvent f124887r;

    /* renamed from: s, reason: collision with root package name */
    public MotionEvent f124888s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f124889t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f124890u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f124891v;

    /* renamed from: w, reason: collision with root package name */
    public long f124892w;

    /* renamed from: x, reason: collision with root package name */
    public float f124893x;

    /* renamed from: y, reason: collision with root package name */
    public float f124894y;

    /* renamed from: z, reason: collision with root package name */
    public float f124895z;

    /* renamed from: a, reason: collision with root package name */
    public String f124870a = "FinderGestureDetector";

    /* renamed from: g, reason: collision with root package name */
    public int f124876g = 400;

    static {
        a20 a20Var = a20.f118939a;
        D = ((Integer) ((o32.g) ((oh5.n) a20.f119323z9).getValue()).p()).intValue();
        E = ((Integer) ((o32.g) ((oh5.n) a20.A9).getValue()).p()).intValue();
        F = ((Integer) ((o32.g) ((oh5.n) a20.C9).getValue()).p()).intValue();
        G = ViewConfiguration.getTouchSlop();
    }

    public r0(Context context, p0 p0Var, Handler handler, String str) {
        int scaledTouchSlop;
        int i16;
        int i17;
        if (handler != null) {
            this.f124877h = new l0(this, handler);
        } else {
            this.f124877h = new l0(this);
        }
        this.f124878i = p0Var;
        if (p0Var instanceof o0) {
            this.f124880k = (o0) p0Var;
        }
        if (p0Var instanceof n0) {
        }
        if (p0Var == null) {
            throw new NullPointerException("OnGestureListener must not be null");
        }
        this.B = true;
        this.f124870a += "_" + str;
        if (context == null) {
            this.f124874e = 50;
            this.f124875f = 8000;
            i16 = G;
            i17 = 100;
            scaledTouchSlop = i16;
        } else {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int scaledTouchSlop2 = viewConfiguration.getScaledTouchSlop();
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
            int scaledDoubleTapSlop = viewConfiguration.getScaledDoubleTapSlop();
            this.f124874e = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f124875f = viewConfiguration.getScaledMaximumFlingVelocity();
            i16 = scaledTouchSlop2;
            i17 = scaledDoubleTapSlop;
        }
        this.f124871b = i16 * i16;
        this.f124872c = scaledTouchSlop * scaledTouchSlop;
        this.f124873d = i17 * i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0350  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 919
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.r0.a(android.view.MotionEvent):boolean");
    }
}
