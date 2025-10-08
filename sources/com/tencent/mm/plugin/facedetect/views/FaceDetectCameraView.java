package com.tencent.mm.plugin.facedetect.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.TextureView;
import com.tencent.mm.plugin.appbrand.jsapi.p3;
import com.tencent.mm.plugin.facedetect.FaceProNative;
import com.tencent.mm.plugin.facedetect.model.FaceDetectReporter;
import com.tencent.mm.plugin.facedetect.model.n0;
import com.tencent.mm.plugin.facedetect.model.v;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMTextureView;
import pz1.a;
import pz1.b;
import pz1.c;
import pz1.d;
import pz1.h;
import pz1.m;
import pz1.y;
import pz1.z;

/* loaded from: classes13.dex */
public class FaceDetectCameraView extends MMTextureView implements TextureView.SurfaceTextureListener {
    public static c C;
    public byte[] A;
    public boolean B;

    /* renamed from: h */
    public y f94561h;

    /* renamed from: i */
    public SurfaceTexture f94562i;

    /* renamed from: m */
    public long f94563m;

    /* renamed from: n */
    public long f94564n;

    /* renamed from: o */
    public boolean f94565o;

    /* renamed from: p */
    public boolean f94566p;

    /* renamed from: q */
    public boolean f94567q;

    /* renamed from: r */
    public boolean f94568r;

    /* renamed from: s */
    public boolean f94569s;

    /* renamed from: t */
    public final Object f94570t;

    /* renamed from: u */
    public final Object f94571u;

    /* renamed from: v */
    public Rect f94572v;

    /* renamed from: w */
    public int f94573w;

    /* renamed from: x */
    public int f94574x;

    /* renamed from: y */
    public z f94575y;

    /* renamed from: z */
    public d f94576z;

    public FaceDetectCameraView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void E(FaceDetectCameraView faceDetectCameraView) {
        if (!faceDetectCameraView.f94567q || faceDetectCameraView.f94563m <= 0) {
            return;
        }
        m2.j("MicroMsg.FaceDetectCameraView", "hy: already request scanning face and now automatically capture", null);
        x3.h(new a(faceDetectCameraView));
    }

    public static void F(FaceDetectCameraView faceDetectCameraView, Point point) {
        DisplayMetrics displayMetrics = faceDetectCameraView.getResources().getDisplayMetrics();
        int i16 = displayMetrics.widthPixels;
        int i17 = displayMetrics.heightPixels;
        int i18 = point.x;
        double d16 = ((i16 * 1.0d) * i18) / point.y;
        int i19 = (int) d16;
        m2.j("MicroMsg.FaceDetectCameraView", "previewResolution: (%d, %d), adjust: (%d, %d), temp:%f", Integer.valueOf(i18), Integer.valueOf(point.y), Integer.valueOf(i16), Integer.valueOf(i19), Double.valueOf(d16));
        x3.h(new b(faceDetectCameraView, i17, i19, i16));
    }

    private float getPreviewScaleHeight() {
        boolean z16;
        float height;
        int iA;
        if (this.f94576z == null) {
            m2.s("MicroMsg.FaceDetectCameraView", "hy: camera is null. return", null);
            return 1.0f;
        }
        if (getHeight() <= 0 || ((m) this.f94576z).a() <= 0) {
            m2.s("MicroMsg.FaceDetectCameraView", "hy: height size not prepared", null);
            return 1.0f;
        }
        m mVar = (m) this.f94576z;
        synchronized (mVar.f331903d.f94571u) {
            z16 = mVar.f331900a.f94485f;
        }
        if (z16) {
            height = getWidth();
            iA = ((m) this.f94576z).a();
        } else {
            height = getHeight();
            iA = ((m) this.f94576z).a();
        }
        return height / iA;
    }

    private float getPreviewScaleWidth() {
        boolean z16;
        boolean z17;
        float width;
        int iB;
        m mVar = (m) this.f94576z;
        synchronized (mVar.f331903d.f94571u) {
            z16 = mVar.f331900a == null;
        }
        if (z16) {
            m2.s("MicroMsg.FaceDetectCameraView", "hy: camera is null. return", null);
            return 1.0f;
        }
        if (getWidth() <= 0 || ((m) this.f94576z).b() <= 0) {
            m2.s("MicroMsg.FaceDetectCameraView", "hy: width size not prepared", null);
            return 1.0f;
        }
        m mVar2 = (m) this.f94576z;
        synchronized (mVar2.f331903d.f94571u) {
            z17 = mVar2.f331900a.f94485f;
        }
        if (z17) {
            width = getHeight();
            iB = ((m) this.f94576z).b();
        } else {
            width = getWidth();
            iB = ((m) this.f94576z).b();
        }
        return width / iB;
    }

    public void G() {
        this.f94569s = false;
        m mVar = (m) this.f94576z;
        synchronized (mVar.f331903d.f94571u) {
            n0 n0Var = mVar.f331900a;
            if (n0Var != null && n0Var.f94482c) {
                v.b().d(mVar.f331902c);
                FaceDetectCameraView faceDetectCameraView = mVar.f331903d;
                if (!faceDetectCameraView.B) {
                    faceDetectCameraView.A = null;
                }
            }
        }
        m2.j("MicroMsg.FaceDetectCameraView", "hy: request clear queue", null);
        com.tencent.mm.plugin.facedetect.model.y.f94506f.removeCallbacksAndMessages(null);
        int iH = com.tencent.mm.plugin.facedetect.model.y.INSTANCE.h();
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.FaceDetectCameraView", "pause motion time: %d", Long.valueOf(jCurrentTimeMillis));
        FaceDetectReporter.a().e(iH, jCurrentTimeMillis);
    }

    public synchronized void H() {
        m2.j("MicroMsg.FaceDetectCameraView", "capture face", null);
        com.tencent.mm.plugin.facedetect.model.y yVar = com.tencent.mm.plugin.facedetect.model.y.INSTANCE;
        FaceProNative faceProNative = yVar.f94508d.f94510i.f94509a;
        if (faceProNative == null) {
            m2.e("MicroMsg.FaceDetectNativeManager", "hy: init motion no instance", null);
        } else {
            faceProNative.engineReleaseCurrMotion();
        }
        com.tencent.mm.plugin.facedetect.model.z zVar = yVar.f94508d.f94510i;
        if (zVar.f94509a == null) {
            m2.e("MicroMsg.FaceDetectNativeManager", "hy: init motion no instance", null);
        } else {
            m2.j("MicroMsg.FaceDetectNativeManager", "hy: start init motion", null);
            zVar.f94509a.engineGetCurrMotion();
        }
        int iH = yVar.h();
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.FaceDetectCameraView", "start motion time: %d", Long.valueOf(jCurrentTimeMillis));
        FaceDetectReporter.a().f(iH, jCurrentTimeMillis);
    }

    public void I(z zVar) {
        m mVar = (m) this.f94576z;
        FaceDetectCameraView faceDetectCameraView = mVar.f331903d;
        faceDetectCameraView.f94575y = zVar;
        synchronized (faceDetectCameraView.f94571u) {
            n0 n0Var = mVar.f331900a;
            if (n0Var == null) {
                m2.s("MicroMsg.FaceDetectCameraView", "hy: camera is null. return", null);
                return;
            }
            if (n0Var.f94482c) {
                m2.s("MicroMsg.FaceDetectCameraView", "hy: already previewed. return", null);
                E(mVar.f331903d);
                return;
            }
            FaceDetectCameraView faceDetectCameraView2 = mVar.f331903d;
            faceDetectCameraView2.f94568r = true;
            if (faceDetectCameraView2.f94565o) {
                boolean z16 = x8.f182599a;
                ot4.d.b(new h(mVar, SystemClock.elapsedRealtime()), "FaceDetectCameraView_Camera");
            } else {
                if (!faceDetectCameraView2.isAvailable()) {
                    m2.s("MicroMsg.FaceDetectCameraView", "hy: not initialized yet. do after init", null);
                    return;
                }
                m2.j("MicroMsg.FaceDetectCameraView", "hy: already available. manually call available", null);
                FaceDetectCameraView faceDetectCameraView3 = mVar.f331903d;
                faceDetectCameraView3.onSurfaceTextureAvailable(faceDetectCameraView3.getSurfaceTexture(), mVar.f331903d.getWidth(), mVar.f331903d.getHeight());
            }
        }
    }

    public int getCameraRotation() {
        int i16;
        m mVar = (m) this.f94576z;
        synchronized (mVar.f331903d.f94571u) {
            i16 = mVar.f331900a.f94486g;
        }
        return i16;
    }

    public Point getEncodeVideoBestSize() {
        Point point;
        m mVar = (m) this.f94576z;
        synchronized (mVar.f331903d.f94571u) {
            point = mVar.f331900a.f94489j;
        }
        return point;
    }

    public Bitmap getPreviewBm() {
        return getBitmap();
    }

    public int getPreviewHeight() {
        return ((m) this.f94576z).a();
    }

    public int getPreviewWidth() {
        return ((m) this.f94576z).b();
    }

    @Override // com.tencent.mm.ui.base.MMTextureView, android.view.TextureView, android.view.View
    public void onAttachedToWindow() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onAttachedToWindow();
        m2.j("MicroMsg.FaceDetectCameraView", "hy: attached", null);
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        this.f94573w = getMeasuredWidth();
        this.f94574x = getMeasuredHeight();
        m2.j("MicroMsg.FaceDetectCameraView", "hy: camera view on measure to %d, %d", Integer.valueOf(this.f94573w), Integer.valueOf(this.f94574x));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j("MicroMsg.FaceDetectCameraView", "hy: onSurfaceTextureAvailable", null);
        C();
        this.f94565o = true;
        this.f94562i = surfaceTexture;
        if (this.f94568r) {
            I(this.f94575y);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        m2.j("MicroMsg.FaceDetectCameraView", "hy: onSurfaceTextureDestroyed", null);
        this.f94565o = false;
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j("MicroMsg.FaceDetectCameraView", "hy: onSurfaceTextureSizeChanged", null);
        this.f94562i = surfaceTexture;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.f94576z.getClass();
    }

    public void setCallback(y yVar) {
        this.f94561h = yVar;
    }

    public FaceDetectCameraView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f94561h = null;
        this.f94562i = null;
        int i17 = FaceDetectView.f94582w;
        this.f94563m = 100L;
        this.f94564n = -1L;
        this.f94565o = false;
        this.f94566p = false;
        this.f94567q = false;
        this.f94568r = false;
        this.f94569s = false;
        this.f94570t = new Object();
        this.f94571u = new Object();
        this.f94572v = null;
        this.f94573w = p3.CTRL_INDEX;
        this.f94574x = 576;
        this.f94575y = null;
        this.f94576z = null;
        this.A = null;
        this.B = false;
        m2.j("MicroMsg.FaceDetectCameraView", "hy: face vedio debug: %b", Boolean.FALSE);
        this.f94576z = new m(this, null);
        C = new c(this, null);
        setOpaque(false);
        setSurfaceTextureListener(this);
    }
}
