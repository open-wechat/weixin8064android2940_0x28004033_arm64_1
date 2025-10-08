package qr0;

import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import java.util.List;

/* loaded from: classes12.dex */
public final class p {
    public final int A;
    public final int B;
    public float C;
    public float D;
    public int E;
    public VelocityTracker F;

    /* renamed from: a */
    public final o f339207a;

    /* renamed from: b */
    public final List f339208b;

    /* renamed from: c */
    public n f339209c;

    /* renamed from: d */
    public final int f339210d;

    /* renamed from: e */
    public final int f339211e;

    /* renamed from: f */
    public final int f339212f;

    /* renamed from: g */
    public m f339213g;

    /* renamed from: h */
    public final int f339214h;

    /* renamed from: i */
    public final int f339215i;

    /* renamed from: j */
    public final int f339216j;

    /* renamed from: k */
    public final int f339217k;

    /* renamed from: l */
    public final Handler f339218l;

    /* renamed from: m */
    public boolean f339219m;

    /* renamed from: n */
    public boolean f339220n;

    /* renamed from: o */
    public MotionEvent f339221o;

    /* renamed from: p */
    public MotionEvent f339222p;

    /* renamed from: q */
    public MotionEvent f339223q;

    /* renamed from: r */
    public float f339224r;

    /* renamed from: s */
    public float f339225s;

    /* renamed from: t */
    public float f339226t;

    /* renamed from: u */
    public float f339227u;

    /* renamed from: v */
    public final boolean f339228v;

    /* renamed from: w */
    public boolean f339229w;

    /* renamed from: x */
    public float f339230x;

    /* renamed from: y */
    public float f339231y;

    /* renamed from: z */
    public boolean f339232z;

    static {
        ViewConfiguration.getTapTimeout();
        ViewConfiguration.getDoubleTapTimeout();
    }

    public p(Context context, o mScaleListener, List mGestureListener, Handler handler) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(mScaleListener, "mScaleListener");
        kotlin.jvm.internal.o.g(mGestureListener, "mGestureListener");
        this.f339207a = mScaleListener;
        this.f339208b = mGestureListener;
        this.f339209c = n.f339203d;
        ViewConfiguration.getLongPressTimeout();
        this.f339214h = ViewConfiguration.getTapTimeout();
        ViewConfiguration.getDoubleTapTimeout();
        this.f339215i = 1;
        this.f339216j = 2;
        this.f339217k = 3;
        this.f339228v = true;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.A = 2;
        this.B = 2;
        int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        viewConfiguration.getScaledDoubleTapSlop();
        this.f339211e = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f339212f = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f339210d = scaledTouchSlop * scaledTouchSlop;
        if (context.getApplicationInfo().targetSdkVersion > 22) {
            this.f339229w = true;
        }
        this.f339218l = handler != null ? new l(this, handler) : new l(this);
    }

    public final void a() {
        Handler handler = this.f339218l;
        if (handler != null) {
            handler.removeMessages(this.f339215i);
        }
        if (handler != null) {
            handler.removeMessages(this.f339216j);
        }
        if (handler != null) {
            handler.removeMessages(this.f339217k);
        }
        VelocityTracker velocityTracker = this.F;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.F = null;
        this.f339220n = false;
        if (this.f339219m) {
            this.f339219m = false;
        }
        this.f339209c = n.f339203d;
    }

    public final void b() {
        Handler handler = this.f339218l;
        if (handler != null) {
            handler.removeMessages(this.f339215i);
        }
        if (handler != null) {
            handler.removeMessages(this.f339216j);
        }
        if (handler != null) {
            handler.removeMessages(this.f339217k);
        }
        this.f339220n = false;
        if (this.f339219m) {
            this.f339219m = false;
        }
    }

    public final boolean c() {
        return this.E != 0;
    }
}
