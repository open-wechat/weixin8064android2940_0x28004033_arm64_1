package com.tencent.mapsdk.internal;

import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes11.dex */
public final class uc extends TextureView implements TextureView.SurfaceTextureListener, bu {

    /* renamed from: a, reason: collision with root package name */
    private tr f33809a;

    /* renamed from: b, reason: collision with root package name */
    private tq f33810b;

    /* renamed from: c, reason: collision with root package name */
    private SurfaceTexture f33811c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f33812d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f33813e;

    /* renamed from: f, reason: collision with root package name */
    private int f33814f;

    /* renamed from: g, reason: collision with root package name */
    private int f33815g;

    public uc(bd bdVar) {
        super(bdVar.getContext());
        this.f33812d = false;
        this.f33813e = false;
        this.f33809a = (tr) bdVar.d();
        setSurfaceTextureListener(this);
        setOpaque(bdVar.q());
        this.f33810b = new tq(this.f33809a);
        tq.a(bdVar.p());
        this.f33810b.f33580a = bdVar.r();
        this.f33810b.start();
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final void a() {
        this.f33813e = false;
        if (this.f33811c != null && this.f33812d && getSurfaceTexture() != this.f33811c && isAvailable()) {
            setSurfaceTexture(this.f33811c);
            this.f33812d = false;
        }
        tq tqVar = this.f33810b;
        if (tqVar != null) {
            tqVar.b();
        }
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final void b() {
        this.f33813e = true;
        tq tqVar = this.f33810b;
        if (tqVar != null) {
            tqVar.a();
        }
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final void c() {
        tq tqVar = this.f33810b;
        if (tqVar != null) {
            tqVar.c();
        }
        SurfaceTexture surfaceTexture = this.f33811c;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.f33811c = null;
        }
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final void d() {
        tq tqVar = this.f33810b;
        if (tqVar != null) {
            synchronized (tqVar) {
                this.f33810b.notify();
            }
        }
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        tr trVar = this.f33809a;
        if (trVar == null || !trVar.a(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final boolean e() {
        return isOpaque();
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final int getMapHeight() {
        int i16 = this.f33815g;
        return i16 > 0 ? i16 : getHeight();
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final int getMapWidth() {
        int i16 = this.f33814f;
        return i16 > 0 ? i16 : getWidth();
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final View getView() {
        return this;
    }

    @Override // android.view.TextureView, android.view.View, com.tencent.mapsdk.internal.bu
    public final void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        this.f33814f = i16;
        this.f33815g = i17;
        tr trVar = this.f33809a;
        if (trVar != null) {
            trVar.e(i16, i17);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        this.f33811c = surfaceTexture;
        a(surfaceTexture, i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f33812d = true;
        return !this.f33813e;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        tr trVar = this.f33809a;
        if (trVar != null) {
            trVar.a((GL10) null, i16, i17);
            tq tqVar = this.f33810b;
            if (tqVar != null) {
                tqVar.d();
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.View, com.tencent.mapsdk.internal.bu
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final void setMapOpaque(boolean z16) {
        if (this.f33809a != null) {
            setOpaque(z16);
        }
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final void setZOrderMediaOverlay(boolean z16) {
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final void a(Object obj, int i16, int i17) {
        this.f33810b.a(obj);
        this.f33814f = i16;
        this.f33815g = i17;
        tr trVar = this.f33809a;
        if (trVar != null) {
            trVar.a((GL10) null, (EGLConfig) null);
            this.f33809a.a((GL10) null, i16, i17);
        }
    }

    @Override // com.tencent.mapsdk.internal.bu
    public final void a(float f16) {
        if (this.f33810b != null) {
            tq.a(f16);
        }
    }
}
