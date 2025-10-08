package com.tencent.mm.pluginsdk.ui;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* loaded from: classes13.dex */
public abstract class VoiceInputLayout extends LinearLayout {

    /* renamed from: d */
    public y3 f179562d;

    /* renamed from: e */
    public gw0.v f179563e;

    /* renamed from: f */
    public boolean f179564f;

    /* renamed from: g */
    public int f179565g;

    /* renamed from: h */
    public int f179566h;

    /* renamed from: i */
    public final int f179567i;

    /* renamed from: m */
    public final int f179568m;

    /* renamed from: n */
    public x3 f179569n;

    /* renamed from: o */
    public final com.tencent.mm.sdk.platformtools.q3 f179570o;

    /* renamed from: p */
    public final com.tencent.mm.sdk.platformtools.q3 f179571p;

    /* renamed from: q */
    public final com.tencent.mm.sdk.platformtools.e4 f179572q;

    public VoiceInputLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f179562d = null;
        this.f179564f = false;
        this.f179565g = 1;
        this.f179566h = 1;
        this.f179567i = 3000;
        this.f179568m = 10000;
        this.f179570o = new t3(this);
        this.f179571p = new v3(this);
        this.f179572q = new com.tencent.mm.sdk.platformtools.e4(new w3(this), true);
    }

    public void a() {
        if (this.f179565g == 1) {
            return;
        }
        this.f179565g = 1;
        y3 y3Var = this.f179562d;
        if (y3Var != null) {
            y3Var.f();
        }
        gw0.v vVar = this.f179563e;
        if (vVar != null) {
            vVar.cancel(true);
        }
        f();
    }

    public void b(boolean z16) {
        if (gp.b.C(getContext()) || gp.b.v(getContext()) || gp.b.e(getContext())) {
            f();
            return;
        }
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = getContext();
        ((g70.f) jVar).getClass();
        if (!pp4.u.d(context, "android.permission.RECORD_AUDIO", true)) {
            if (getContext() instanceof Activity) {
                h70.j jVar2 = (h70.j) bv4.n0.c(h70.j.class);
                Activity activity = (Activity) getContext();
                ((g70.f) jVar2).getClass();
                pp4.u.i(activity, "android.permission.RECORD_AUDIO", 80);
                return;
            }
            return;
        }
        if (this.f179565g != 1) {
            return;
        }
        this.f179565g = 2;
        y3 y3Var = this.f179562d;
        if (y3Var != null) {
            y3Var.c();
        }
        this.f179572q.c(50L, 50L);
        g(z16);
        gw0.v vVar = new gw0.v(this.f179566h, 0, new u3(this));
        this.f179563e = vVar;
        vVar.start();
    }

    public void c() {
        int i16 = this.f179565g;
        if (i16 == 1 || i16 != 2) {
            return;
        }
        this.f179565g = 3;
        y3 y3Var = this.f179562d;
        if (y3Var != null) {
            y3Var.b();
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f179572q;
        if (e4Var != null) {
            e4Var.d();
        }
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f179570o;
        q3Var.removeMessages(0);
        q3Var.sendEmptyMessageDelayed(0, this.f179567i);
        q3Var.sendEmptyMessageDelayed(1, this.f179568m);
        d(true);
        gw0.v vVar = this.f179563e;
        if (vVar != null) {
            vVar.stop(true);
        }
    }

    public abstract void d(boolean z16);

    public abstract void e(int i16);

    public abstract void f();

    public abstract void g(boolean z16);

    public int getCurrentState() {
        return this.f179565g;
    }

    public void h(boolean z16) {
        y3 y3Var;
        if (this.f179565g == 1) {
            return;
        }
        this.f179565g = 1;
        f();
        if (!z16 || (y3Var = this.f179562d) == null) {
            return;
        }
        y3Var.d();
    }

    public void setFromFullScreen(boolean z16) {
        this.f179564f = z16;
    }

    public void setLangType(int i16) {
        this.f179566h = i16;
    }

    public void setLongClickLisnter(x3 x3Var) {
        this.f179569n = x3Var;
    }

    public void setVoiceDetectListener(y3 y3Var) {
        this.f179562d = y3Var;
    }

    public VoiceInputLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f179562d = null;
        this.f179564f = false;
        this.f179565g = 1;
        this.f179566h = 1;
        this.f179567i = 3000;
        this.f179568m = 10000;
        this.f179570o = new t3(this);
        this.f179571p = new v3(this);
        this.f179572q = new com.tencent.mm.sdk.platformtools.e4(new w3(this), true);
    }
}
