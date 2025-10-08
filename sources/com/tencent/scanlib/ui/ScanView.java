package com.tencent.scanlib.ui;

import ad5.a;
import ad5.b;
import ad5.d;
import ad5.f;
import ad5.g;
import ad5.h;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.TextureView;
import android.widget.FrameLayout;
import com.tencent.stubs.logger.Log;
import xc5.a0;
import xc5.c;
import xc5.c0;
import xc5.d0;
import xc5.e;
import xc5.e0;
import xc5.j;
import xc5.o;
import xc5.q;
import xc5.s;
import xc5.t;
import xc5.u;
import xc5.w;
import xc5.y;
import xc5.z;

/* loaded from: classes13.dex */
public abstract class ScanView extends FrameLayout implements Camera.PreviewCallback, Camera.AutoFocusCallback, TextureView.SurfaceTextureListener {

    /* renamed from: d */
    public TextureView f201915d;

    /* renamed from: e */
    public e0 f201916e;

    /* renamed from: f */
    public SurfaceTexture f201917f;

    /* renamed from: g */
    public int f201918g;

    /* renamed from: h */
    public long f201919h;

    /* renamed from: i */
    public long f201920i;

    /* renamed from: m */
    public final h f201921m;

    /* renamed from: n */
    public final g f201922n;

    public ScanView(Context context) {
        super(context);
        this.f201921m = new h(this, Looper.myLooper());
        this.f201922n = new g(this, Looper.myLooper());
    }

    public void a() {
        Log.i("ScanView", "try close camera");
        if (((c) this.f201916e).f422472b) {
            d0 d0VarA = d0.a();
            o oVar = new o(this.f201916e);
            d0VarA.getClass();
            d0VarA.f422491a.submit(new a0(d0VarA, oVar));
        }
    }

    public void b() {
        this.f201916e = new c();
    }

    public void c(long j16) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f201920i;
        long j17 = 1000;
        g gVar = this.f201922n;
        if (jCurrentTimeMillis > j17) {
            gVar.removeMessages(0);
            gVar.sendEmptyMessageDelayed(0, j16);
        } else {
            gVar.removeMessages(0);
            gVar.sendEmptyMessageDelayed(0, j16 + (j17 - jCurrentTimeMillis));
        }
    }

    public void d() {
        TextureView textureView = new TextureView(getContext());
        this.f201915d = textureView;
        textureView.setSurfaceTextureListener(this);
        addView(this.f201915d, new FrameLayout.LayoutParams(-1, -1));
        b();
        this.f201918g = getResources().getConfiguration().orientation;
        g(null);
    }

    public void e() {
        Log.i("ScanView", "onPause");
    }

    public void f() {
        Log.i("ScanView", "onResume");
    }

    public void g(e eVar) {
        Log.i("ScanView", "try open camera");
        if (((c) this.f201916e).f422472b) {
            Log.i("ScanView", "camera is already open!");
            if (eVar != null) {
                eVar.a();
                return;
            }
            return;
        }
        Log.i("ScanView", "camera is not open");
        int rotation = ((Activity) getContext()).getWindowManager().getDefaultDisplay().getRotation();
        d0 d0VarA = d0.a();
        q qVar = new q(this.f201916e, rotation);
        d0VarA.getClass();
        if (eVar != null) {
            eVar.e();
        }
        d0VarA.f422491a.submit(new w(d0VarA, eVar, qVar));
    }

    public void h(xc5.h hVar) {
        int rotation = ((Activity) getContext()).getWindowManager().getDefaultDisplay().getRotation();
        Log.i("ScanView", "try reopen camera " + rotation);
        d0 d0VarA = d0.a();
        s sVar = new s(this.f201916e, rotation);
        d0VarA.getClass();
        d0VarA.f422491a.submit(new c0(d0VarA, sVar, hVar));
    }

    public void i(j jVar) {
        Log.i("ScanView", "try start preview");
        if (!((c) this.f201916e).f422472b || ((c) this.f201916e).f422473c || this.f201917f == null) {
            return;
        }
        d0 d0VarA = d0.a();
        t tVar = new t(this.f201916e, this.f201917f);
        a aVar = new a(this, jVar);
        d0VarA.getClass();
        aVar.e();
        d0VarA.f422491a.submit(new y(d0VarA, aVar, tVar));
    }

    public void j() {
        Log.i("ScanView", "try stop preview");
        if (((c) this.f201916e).f422472b) {
            d0 d0VarA = d0.a();
            u uVar = new u(this.f201916e);
            d0VarA.getClass();
            d0VarA.f422491a.submit(new z(d0VarA, uVar));
        }
    }

    public void k(long j16) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f201919h;
        long j17 = 80;
        h hVar = this.f201921m;
        if (jCurrentTimeMillis > j17) {
            hVar.removeMessages(0);
            hVar.sendEmptyMessageDelayed(0, j16);
        } else {
            hVar.removeMessages(0);
            hVar.sendEmptyMessageDelayed(0, j16 + (j17 - jCurrentTimeMillis));
        }
    }

    public void onAutoFocus(boolean z16, Camera camera) {
        Log.i("ScanView", "onAutoFocus %s", Boolean.valueOf(z16));
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Log.i("ScanView", "onConfigurationChanged %d,%d", Integer.valueOf(configuration.orientation), Integer.valueOf(this.f201918g));
        int i16 = configuration.orientation;
        if (i16 == this.f201918g || this.f201916e == null) {
            return;
        }
        this.f201918g = i16;
        h(new f(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j();
        a();
    }

    public void onPreviewFrame(byte[] bArr, Camera camera) {
        this.f201919h = 0L;
    }

    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        Log.i("ScanView", "surface available, %d %d", Integer.valueOf(i16), Integer.valueOf(i17));
        this.f201917f = surfaceTexture;
        if (!((c) this.f201916e).f422472b) {
            g(new d(this, i16, i17));
            return;
        }
        ((c) this.f201916e).l(new Point(i16, i17));
        i(new b(this));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Log.i("ScanView", "surface destroyed");
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        Log.i("ScanView", "surface size changed, %d %d", Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public ScanView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f201921m = new h(this, Looper.myLooper());
        this.f201922n = new g(this, Looper.myLooper());
    }

    public ScanView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f201921m = new h(this, Looper.myLooper());
        this.f201922n = new g(this, Looper.myLooper());
    }
}
