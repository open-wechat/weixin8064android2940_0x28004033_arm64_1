package com.tencent.mapsdk.internal;

import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public final class qk implements View.OnTouchListener {
    private static final int I = 50;

    /* renamed from: b, reason: collision with root package name */
    private static final int f32413b = 255;

    /* renamed from: c, reason: collision with root package name */
    private static final int f32414c = 5;

    /* renamed from: d, reason: collision with root package name */
    private static final int f32415d = 6;

    /* renamed from: e, reason: collision with root package name */
    private static final double f32416e = 2.5d;

    /* renamed from: f, reason: collision with root package name */
    private static final double f32417f = 0.5d;

    /* renamed from: g, reason: collision with root package name */
    private static final double f32418g = 0.003d;

    /* renamed from: h, reason: collision with root package name */
    private static final double f32419h = 0.001d;

    /* renamed from: i, reason: collision with root package name */
    private static final double f32420i = 0.1d;

    /* renamed from: j, reason: collision with root package name */
    private static final double f32421j = 0.5d;

    /* renamed from: k, reason: collision with root package name */
    private static final int f32422k = 0;

    /* renamed from: l, reason: collision with root package name */
    private static final int f32423l = 1;

    /* renamed from: m, reason: collision with root package name */
    private static final int f32424m = 2;

    /* renamed from: n, reason: collision with root package name */
    private static final int f32425n = 4;

    /* renamed from: o, reason: collision with root package name */
    private static final int f32426o = 8;

    /* renamed from: p, reason: collision with root package name */
    private static final float f32427p = (float) Math.cos(0.0017453292780017621d);

    /* renamed from: q, reason: collision with root package name */
    private static final int f32428q = 10;

    /* renamed from: u, reason: collision with root package name */
    private static final int f32429u = 120;
    private final GestureDetector E;
    private final bd F;
    private final WeakReference<tz> G;
    private final a H;

    /* renamed from: J, reason: collision with root package name */
    private Method f32430J;
    private Method K;

    /* renamed from: a, reason: collision with root package name */
    public final ql f32431a;

    /* renamed from: r, reason: collision with root package name */
    private boolean f32432r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f32433s;

    /* renamed from: t, reason: collision with root package name */
    private long f32434t;

    /* renamed from: v, reason: collision with root package name */
    private int f32435v = 0;

    /* renamed from: w, reason: collision with root package name */
    private final PointF f32436w = new PointF();

    /* renamed from: x, reason: collision with root package name */
    private final PointF f32437x = new PointF();

    /* renamed from: y, reason: collision with root package name */
    private final PointF f32438y = new PointF();

    /* renamed from: z, reason: collision with root package name */
    private final PointF f32439z = new PointF();
    private final PointF A = new PointF();
    private final PointF B = new PointF();
    private final PointF C = new PointF();
    private long D = 0;

    public qk(tz tzVar) {
        a aVar = new a(this, (byte) 0);
        this.H = aVar;
        this.G = new WeakReference<>(tzVar);
        GestureDetector gestureDetector = new GestureDetector(tzVar.I(), aVar);
        this.E = gestureDetector;
        this.f32431a = new ql();
        this.F = (bd) tzVar.d_;
        gestureDetector.setOnDoubleTapListener(aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouch(android.view.View r42, android.view.MotionEvent r43) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 1570
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.qk.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    private void b(fb fbVar) {
        synchronized (this.f32431a) {
            this.f32431a.b(fbVar);
        }
    }

    public final void a(fb fbVar) {
        synchronized (this.f32431a) {
            this.f32431a.a(fbVar);
        }
    }

    public class a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: b, reason: collision with root package name */
        private PointF f32441b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f32442c;

        private a() {
            this.f32441b = new PointF();
            this.f32442c = true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
            float x16 = motionEvent.getX();
            float y16 = motionEvent.getY();
            int action = motionEvent.getAction() & 255;
            if (action == 0) {
                this.f32442c = true;
                qk.this.E.setIsLongpressEnabled(false);
                this.f32441b.set(motionEvent.getX(), motionEvent.getY());
                qk.this.f32431a.e(x16, y16);
            } else if (action == 1) {
                if (this.f32442c) {
                    qk.this.f32431a.a(x16, y16);
                }
                this.f32441b.set(0.0f, 0.0f);
                qk.this.E.setIsLongpressEnabled(true);
                qk.this.f32431a.g(x16, y16);
            } else if (action == 2) {
                PointF pointF = this.f32441b;
                float f16 = x16 - pointF.x;
                float f17 = y16 - pointF.y;
                if (Math.abs(f16) > 10.0f || Math.abs(f17) > 10.0f) {
                    this.f32442c = false;
                    qk.this.f32431a.f(x16, y16);
                }
                qk.this.E.setIsLongpressEnabled(true);
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
            qk.this.f32431a.c(f16, f17);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            if (qk.this.f32432r) {
                return;
            }
            qk.this.f32431a.d(motionEvent.getX(), motionEvent.getY());
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
            if (qk.this.G != null && qk.this.G.get() != null && ((tz) qk.this.G.get()).al()) {
                double dSqrt = Math.sqrt((f16 * f16) + (f17 * f17));
                if ((motionEvent != null && (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f)) || ((motionEvent2 != null && (motionEvent2.getX() < 0.0f || motionEvent2.getY() < 0.0f)) || dSqrt > 50.0d)) {
                    return true;
                }
            }
            qk.this.f32431a.a(motionEvent2, -f16, -f17);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            qk.this.f32431a.b(motionEvent.getX(), motionEvent.getY());
            return true;
        }

        public /* synthetic */ a(qk qkVar, byte b16) {
            this();
        }
    }

    private void a(MotionEvent motionEvent) throws SecurityException {
        double dMax;
        float f16;
        boolean z16;
        double dMax2;
        boolean z17;
        PointF pointF = this.f32436w;
        float f17 = pointF.x;
        PointF pointF2 = this.f32438y;
        float f18 = f17 - pointF2.x;
        float f19 = pointF.y - pointF2.y;
        PointF pointF3 = this.f32437x;
        float f26 = pointF3.x;
        PointF pointF4 = this.f32439z;
        float f27 = f26 - pointF4.x;
        float f28 = pointF3.y - pointF4.y;
        boolean z18 = ((double) Math.abs(f19)) > ((double) Math.abs(f18)) * 1.5d && ((double) Math.abs(f28)) > ((double) Math.abs(f27)) * 1.5d;
        boolean z19 = ((double) Math.abs(f19)) > ((double) Math.abs(f18)) * 1.5d && ((double) Math.abs(f28)) > ((double) Math.abs(f27)) * 1.5d;
        boolean z26 = ((double) Math.abs(f18)) > ((double) Math.abs(f19)) * 1.5d && ((double) Math.abs(f27)) > ((double) Math.abs(f28)) * 1.5d;
        boolean z27 = ((double) Math.abs(f18)) > ((double) Math.abs(f19)) * 1.5d && ((double) Math.abs(f27)) > ((double) Math.abs(f28)) * 1.5d;
        float f29 = f18 * f27;
        boolean z28 = f29 > 0.0f;
        float f36 = f19 * f28;
        boolean z29 = f36 > 0.0f;
        int i16 = this.f32435v;
        boolean z36 = ((i16 & 8) == 0 && (i16 & 1) == 0 && (i16 & 4) == 0) ? false : true;
        double d16 = z36 ? f32420i : 0.5d;
        if (f29 > 0.0f) {
            dMax = Math.abs(f18 + f27);
        } else {
            dMax = Math.max(Math.abs(f18), Math.abs(f27));
        }
        if (f36 > 0.0f) {
            f16 = f27;
            z16 = z18;
            dMax2 = Math.abs(f19 + f28);
        } else {
            f16 = f27;
            z16 = z18;
            dMax2 = Math.max(Math.abs(f19), Math.abs(f28));
        }
        double dMax3 = Math.max(dMax, dMax2);
        boolean z37 = dMax3 > d16;
        boolean z38 = z37 && z28 && (z26 || z27) && this.G.get().h();
        boolean z39 = z37 && z29 && (z16 || z19) && this.G.get().j();
        PointF pointF5 = this.f32439z;
        float f37 = pointF5.x;
        PointF pointF6 = this.f32438y;
        boolean z46 = z38;
        double d17 = f37 - pointF6.x;
        double d18 = pointF5.y - pointF6.y;
        PointF pointF7 = this.f32437x;
        float f38 = pointF7.x;
        PointF pointF8 = this.f32436w;
        float f39 = f16;
        boolean z47 = z28;
        double d19 = f38 - pointF8.x;
        float f46 = pointF7.y - pointF8.y;
        boolean z48 = z39;
        double d26 = f46;
        double dSqrt = Math.sqrt((d17 * d17) + (d18 * d18));
        double dSqrt2 = Math.sqrt((d19 * d19) + (d26 * d26));
        double d27 = dSqrt * dSqrt2;
        double d28 = ((d17 * d19) + (d18 * d26)) / d27;
        double dAcos = (Math.acos(d28) * 180.0d) / 3.141592653589793d;
        if ((d17 * d26) - (d18 * d19) < 0.0d) {
            dAcos = -dAcos;
        }
        boolean z49 = Math.abs(d28) < ((double) f32427p);
        double d29 = (this.f32435v & 2) == 0 ? f32416e : 0.5d;
        double dAbs = Math.abs(dAcos);
        boolean z56 = d27 > 0.0d && z49 && Math.abs(dAcos) > d29 && this.G.get().k();
        double d36 = dSqrt2 / dSqrt;
        double d37 = z36 ? f32419h : f32418g;
        double d38 = d36 - 1.0d;
        double d39 = dAcos;
        double dAbs2 = Math.abs(d38);
        boolean z57 = dSqrt > 0.0d && dAbs2 > d37 && this.G.get().i();
        boolean z58 = z57;
        boolean z59 = z37;
        lb.a(kx.f31658u).a("trace-gesture", "began:" + z37 + ":" + z57 + ":" + z56, "value:" + dMax3 + ":" + dAbs2 + ":" + dAbs);
        boolean z66 = z56 ? false : z59;
        if (z48) {
            z56 = false;
            z17 = false;
            z46 = false;
        } else {
            z17 = z58;
        }
        lb.a(kx.f31658u).a("beganMove:".concat(String.valueOf(z66)), "vertical:".concat(String.valueOf(z29)), "horizontal:".concat(String.valueOf(z47)), "verticalMove:".concat(String.valueOf(z48)), "horizontalMove:".concat(String.valueOf(z46)));
        lb.a(kx.f31658u).a("beganRotate:".concat(String.valueOf(z56)), "cosValue : ".concat(String.valueOf(d28)), "cosAngle : ".concat(String.valueOf(z49)), "angle:".concat(String.valueOf(d39)), "rotateJudge : ".concat(String.valueOf(d29)));
        lb.a(kx.f31658u).a("beganScale:".concat(String.valueOf(z17)), "d1:".concat(String.valueOf(dSqrt)), "scale - 1 = " + Math.abs(d38), "scaleJudge : ".concat(String.valueOf(d37)));
        if (z66) {
            if (z46) {
                this.f32435v |= 8;
                lb.a(kx.f31658u).a("MT_INTENT_MOVE");
                this.f32431a.a(motionEvent, (f18 + f39) / 2.0f, (f19 + f28) / 2.0f);
            }
            if (z48) {
                this.f32435v |= 1;
                lb.a(kx.f31658u).a("MT_INTENT_MOVE_VERTICAL");
                PointF pointF9 = this.f32438y;
                PointF pointF10 = this.f32436w;
                pointF9.set(pointF10.x, pointF10.y);
                PointF pointF11 = this.f32439z;
                PointF pointF12 = this.f32437x;
                pointF11.set(pointF12.x, pointF12.y);
                this.f32431a.a(Math.abs(f19) > Math.abs(f28) ? f19 : f28);
            }
        }
        if (z56) {
            this.f32435v |= 2;
            lb.a(kx.f31658u).a("MT_INTENT_ROTATE");
            if (z47 && !this.G.get().h()) {
                PointF pointF13 = this.f32438y;
                PointF pointF14 = this.f32436w;
                pointF13.set(pointF14.x, pointF14.y);
                PointF pointF15 = this.f32439z;
                PointF pointF16 = this.f32437x;
                pointF15.set(pointF16.x, pointF16.y);
                lb.a(kx.f31658u).a("NO_HORIZONAL_ROTATE");
                return;
            }
            PointF pointF17 = this.f32439z;
            PointF pointF18 = this.f32438y;
            PointF pointF19 = this.f32437x;
            PointF pointF20 = this.f32436w;
            float f47 = pointF18.x;
            float f48 = pointF17.x;
            PointF pointF21 = null;
            if (f47 != f48) {
                float f49 = pointF20.x;
                float f56 = pointF19.x;
                if (f49 != f56) {
                    float f57 = pointF18.y;
                    float f58 = pointF17.y;
                    float f59 = (f57 - f58) / (f47 - f48);
                    float f66 = pointF20.y;
                    float f67 = pointF19.y;
                    float f68 = (f66 - f67) / (f49 - f56);
                    if (f59 != f68) {
                        float f69 = ((f67 * f49) - (f66 * f56)) / (f49 - f56);
                        float f76 = (f69 - (((f58 * f47) - (f57 * f48)) / (f47 - f48))) / (f59 - f68);
                        pointF21 = new PointF(f76, (f68 * f76) + f69);
                    }
                }
            }
            if (pointF21 == null ? false : a(pointF21.x, pointF21.y)) {
                bd bdVar = this.F;
                this.C.set(bdVar == null ? 0 : bdVar.j().width() / 2, this.F == null ? 0 : r3.j().height() / 2);
                ql qlVar = this.f32431a;
                PointF pointF22 = this.C;
                qlVar.a(pointF22, pointF22, (float) d39);
            } else {
                PointF pointF23 = this.A;
                PointF pointF24 = this.f32438y;
                float f77 = pointF24.x;
                PointF pointF25 = this.f32439z;
                pointF23.set((f77 + pointF25.x) / 2.0f, (pointF24.y + pointF25.y) / 2.0f);
                PointF pointF26 = this.B;
                PointF pointF27 = this.f32436w;
                float f78 = pointF27.x;
                PointF pointF28 = this.f32437x;
                pointF26.set((f78 + pointF28.x) / 2.0f, (pointF27.y + pointF28.y) / 2.0f);
                this.f32431a.a(this.A, this.B, (float) d39);
            }
        }
        if (z17) {
            this.f32435v |= 4;
            lb.a(kx.f31658u).a("MT_INTENT_SCALE");
            if (z47 && !this.G.get().h()) {
                PointF pointF29 = this.f32438y;
                PointF pointF30 = this.f32436w;
                pointF29.set(pointF30.x, pointF30.y);
                PointF pointF31 = this.f32439z;
                PointF pointF32 = this.f32437x;
                pointF31.set(pointF32.x, pointF32.y);
                lb.a(kx.f31658u).a("NO_HORIZONAL_SCALE");
                return;
            }
            PointF pointF33 = this.A;
            PointF pointF34 = this.f32438y;
            float f79 = pointF34.x;
            PointF pointF35 = this.f32439z;
            pointF33.set((f79 + pointF35.x) / 2.0f, (pointF34.y + pointF35.y) / 2.0f);
            PointF pointF36 = this.B;
            PointF pointF37 = this.f32436w;
            float f86 = pointF37.x;
            PointF pointF38 = this.f32437x;
            pointF36.set((f86 + pointF38.x) / 2.0f, (pointF37.y + pointF38.y) / 2.0f);
            this.f32431a.a(this.A, this.B, dSqrt, dSqrt2);
        }
        PointF pointF39 = this.f32438y;
        PointF pointF40 = this.f32436w;
        pointF39.set(pointF40.x, pointF40.y);
        PointF pointF41 = this.f32439z;
        PointF pointF42 = this.f32437x;
        pointF41.set(pointF42.x, pointF42.y);
    }

    private boolean b(float f16, float f17) {
        return a(f16, f17);
    }

    private boolean b() {
        PointF pointF = this.f32438y;
        float f16 = pointF.x;
        PointF pointF2 = this.f32439z;
        double d16 = f16 - pointF2.x;
        double d17 = pointF.y - pointF2.y;
        return (d16 * d16) + (d17 * d17) > 2500.0d;
    }

    private boolean a() {
        PointF pointF = this.f32439z;
        PointF pointF2 = this.f32438y;
        PointF pointF3 = this.f32437x;
        PointF pointF4 = this.f32436w;
        float f16 = pointF2.x;
        float f17 = pointF.x;
        PointF pointF5 = null;
        if (f16 != f17) {
            float f18 = pointF4.x;
            float f19 = pointF3.x;
            if (f18 != f19) {
                float f26 = pointF2.y;
                float f27 = pointF.y;
                float f28 = (f26 - f27) / (f16 - f17);
                float f29 = pointF4.y;
                float f36 = pointF3.y;
                float f37 = (f29 - f36) / (f18 - f19);
                if (f28 != f37) {
                    float f38 = ((f36 * f18) - (f29 * f19)) / (f18 - f19);
                    float f39 = (f38 - (((f27 * f16) - (f26 * f17)) / (f16 - f17))) / (f28 - f37);
                    pointF5 = new PointF(f39, (f37 * f39) + f38);
                }
            }
        }
        if (pointF5 == null) {
            return false;
        }
        return a(pointF5.x, pointF5.y);
    }

    private boolean a(float f16, float f17) {
        bd bdVar = this.F;
        int iWidth = bdVar == null ? 0 : bdVar.j().width() / 2;
        bd bdVar2 = this.F;
        int iHeight = bdVar2 == null ? 0 : bdVar2.j().height() / 2;
        float fWidth = this.F == null ? 0.0f : r3.j().width() / 3.0f;
        bd bdVar3 = this.F;
        return Math.abs(f16 - ((float) iWidth)) < fWidth && Math.abs(f17 - ((float) iHeight)) < (bdVar3 != null ? ((float) bdVar3.j().height()) / 3.0f : 0.0f);
    }

    private static void a(PointF pointF, PointF pointF2, MotionEvent motionEvent) {
        try {
            float x16 = motionEvent.getX(0);
            float x17 = motionEvent.getX(1);
            float y16 = motionEvent.getY(0);
            float y17 = motionEvent.getY(1);
            pointF.set(x16, y16);
            pointF2.set(x17, y17);
        } catch (Exception unused) {
        }
    }
}
