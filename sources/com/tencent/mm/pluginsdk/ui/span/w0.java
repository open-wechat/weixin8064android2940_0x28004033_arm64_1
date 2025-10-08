package com.tencent.mm.pluginsdk.ui.span;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes4.dex */
public class w0 implements View.OnTouchListener {

    /* renamed from: y, reason: collision with root package name */
    public static final int f180826y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f180827z;

    /* renamed from: d, reason: collision with root package name */
    public x0 f180828d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f180829e;

    /* renamed from: f, reason: collision with root package name */
    public View f180830f;

    /* renamed from: g, reason: collision with root package name */
    public View f180831g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f180832h;

    /* renamed from: i, reason: collision with root package name */
    public String f180833i;

    /* renamed from: m, reason: collision with root package name */
    public final Context f180834m;

    /* renamed from: n, reason: collision with root package name */
    public a f180835n;

    /* renamed from: o, reason: collision with root package name */
    public int f180836o;

    /* renamed from: p, reason: collision with root package name */
    public int f180837p;

    /* renamed from: q, reason: collision with root package name */
    public View.OnLongClickListener f180838q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f180839r;

    /* renamed from: s, reason: collision with root package name */
    public View.OnClickListener f180840s;

    /* renamed from: t, reason: collision with root package name */
    public float f180841t;

    /* renamed from: u, reason: collision with root package name */
    public float f180842u;

    /* renamed from: v, reason: collision with root package name */
    public final q3 f180843v;

    /* renamed from: w, reason: collision with root package name */
    public final v0 f180844w;

    /* renamed from: x, reason: collision with root package name */
    public final u0 f180845x;

    static {
        int tapTimeout = ViewConfiguration.getTapTimeout();
        f180826y = tapTimeout;
        int longPressTimeout = ViewConfiguration.getLongPressTimeout();
        f180827z = longPressTimeout;
        if (longPressTimeout > tapTimeout * 2) {
            f180827z = longPressTimeout - tapTimeout;
        }
    }

    public w0() {
        this.f180828d = null;
        this.f180829e = false;
        this.f180830f = null;
        this.f180832h = false;
        this.f180834m = null;
        this.f180839r = false;
        this.f180841t = -1.0f;
        this.f180842u = -1.0f;
        this.f180843v = new q3(Looper.getMainLooper());
        this.f180844w = new v0(this, null);
        this.f180845x = new u0(this);
    }

    public final void a(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            b();
        }
    }

    public void b() {
        x0 x0Var = this.f180828d;
        if (x0Var != null) {
            x0Var.setIsPressed(false);
            this.f180828d.setContext(null);
            this.f180830f.invalidate();
            this.f180830f = null;
            this.f180828d = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012e  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r19, android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 768
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.span.w0.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public w0(Context context) {
        this.f180828d = null;
        this.f180829e = false;
        this.f180830f = null;
        this.f180832h = false;
        this.f180834m = null;
        this.f180839r = false;
        this.f180841t = -1.0f;
        this.f180842u = -1.0f;
        this.f180843v = new q3(Looper.getMainLooper());
        this.f180844w = new v0(this, null);
        this.f180845x = new u0(this);
        this.f180834m = context;
    }
}
