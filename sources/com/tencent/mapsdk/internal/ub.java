package com.tencent.mapsdk.internal;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes11.dex */
public final class ub extends View implements bu {

    /* renamed from: a, reason: collision with root package name */
    private Context f33802a;

    /* renamed from: b, reason: collision with root package name */
    private tr f33803b;

    /* renamed from: c, reason: collision with root package name */
    private Object f33804c;

    /* renamed from: d, reason: collision with root package name */
    private int f33805d;

    /* renamed from: e, reason: collision with root package name */
    private int f33806e;

    /* renamed from: f, reason: collision with root package name */
    private tq f33807f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f33808g;

    public ub(bd bdVar) {
        super(bdVar.getContext());
        this.f33808g = true;
        Object objL = bdVar.l();
        if (objL == null) {
            return;
        }
        this.f33802a = bdVar.getContext();
        this.f33803b = (tr) bdVar.d();
        this.f33804c = objL;
        this.f33805d = bdVar.m();
        int iN = bdVar.n();
        this.f33806e = iN;
        if (iN <= 0 || this.f33805d <= 0) {
            this.f33805d = 0;
            this.f33806e = 0;
        }
        tq tqVar = new tq(this.f33803b);
        this.f33807f = tqVar;
        tqVar.a(this.f33804c);
        tq.a(bdVar.p());
        this.f33807f.f33580a = bdVar.r();
        this.f33807f.start();
    }

    private void f() {
        tr trVar = this.f33803b;
        if (trVar == null || !this.f33808g) {
            return;
        }
        trVar.a((GL10) null, (EGLConfig) null);
        this.f33803b.a((GL10) null, this.f33805d, this.f33806e);
        this.f33803b.e(this.f33805d, this.f33806e);
        this.f33808g = false;
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final void a() {
        tq tqVar = this.f33807f;
        if (tqVar != null) {
            tqVar.b();
        }
        tr trVar = this.f33803b;
        if (trVar == null || !this.f33808g) {
            return;
        }
        trVar.a((GL10) null, (EGLConfig) null);
        this.f33803b.a((GL10) null, this.f33805d, this.f33806e);
        this.f33803b.e(this.f33805d, this.f33806e);
        this.f33808g = false;
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final void b() {
        tq tqVar = this.f33807f;
        if (tqVar != null) {
            tqVar.a();
        }
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final void c() {
        tq tqVar = this.f33807f;
        if (tqVar != null) {
            tqVar.c();
        }
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final void d() {
        tq tqVar = this.f33807f;
        if (tqVar != null) {
            synchronized (tqVar) {
                this.f33807f.notify();
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final boolean e() {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final int getMapHeight() {
        return this.f33806e;
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final int getMapWidth() {
        return this.f33805d;
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final View getView() {
        return this;
    }

    @Override // android.view.View, com.tencent.mapsdk.internal.bu
    public final void onSizeChanged(int i16, int i17, int i18, int i19) {
        tr trVar = this.f33803b;
        if (trVar != null) {
            this.f33805d = i16;
            this.f33806e = i17;
            trVar.a((GL10) null, i16, i17);
            this.f33803b.e(i16, i17);
            this.f33803b.H();
            this.f33808g = true;
        }
    }

    @Override // android.view.View, com.tencent.mapsdk.internal.bu
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final void setMapOpaque(boolean z16) {
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final void setZOrderMediaOverlay(boolean z16) {
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final void a(Object obj, int i16, int i17) {
        tq tqVar;
        if (this.f33803b == null || (tqVar = this.f33807f) == null || !tqVar.isAlive()) {
            return;
        }
        tq tqVar2 = this.f33807f;
        if (tqVar2 != null) {
            this.f33804c = obj;
            tqVar2.a(obj);
        }
        tr trVar = this.f33803b;
        if (trVar != null) {
            trVar.a((GL10) null, (EGLConfig) null);
            this.f33803b.a((GL10) null, i16, i17);
        }
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final void a(float f16) {
        if (this.f33807f != null) {
            tq.a(f16);
        }
    }
}
