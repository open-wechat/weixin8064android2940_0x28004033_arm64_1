package uz1;

import android.graphics.Bitmap;
import android.graphics.ImageFormat;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.view.TextureView;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.plugin.facedetect.model.s;
import com.tencent.mm.plugin.facedetect.model.u;
import com.tencent.mm.plugin.facedetect.model.v;
import com.tencent.mm.plugin.facedetectaction.ui.FaceActionMask;
import com.tencent.mm.plugin.facedetectaction.ui.FaceActionUI;
import com.tencent.mm.plugin.facedetectlight.ui.PreviewFrameLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMTextureView;
import iw1.d0;
import iw1.e0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import vn.d1;
import vn.v1;

/* loaded from: classes13.dex */
public class q implements TextureView.SurfaceTextureListener {
    public PreviewFrameLayout A;
    public ImageView C;
    public ImageView D;
    public Bitmap E;
    public boolean F;
    public final int G;
    public rz1.i H;
    public vn.h I;
    public final boolean M;
    public final boolean N;
    public final Camera.PreviewCallback P;
    public final u Q;

    /* renamed from: d */
    public MMTextureView f377039d;

    /* renamed from: e */
    public HandlerThread f377040e;

    /* renamed from: f */
    public q3 f377041f;

    /* renamed from: g */
    public d1 f377042g;

    /* renamed from: h */
    public int f377043h;

    /* renamed from: i */
    public int f377044i;

    /* renamed from: m */
    public int f377045m;

    /* renamed from: n */
    public boolean f377046n;

    /* renamed from: o */
    public boolean f377047o;

    /* renamed from: p */
    public volatile boolean f377048p;

    /* renamed from: q */
    public volatile boolean f377049q;

    /* renamed from: r */
    public volatile boolean f377050r;

    /* renamed from: s */
    public int f377051s;

    /* renamed from: t */
    public String f377052t;

    /* renamed from: x */
    public final FaceActionUI f377056x;

    /* renamed from: y */
    public TextView f377057y;

    /* renamed from: z */
    public FaceActionMask f377058z;

    /* renamed from: u */
    public Point f377053u = null;

    /* renamed from: v */
    public Point f377054v = null;

    /* renamed from: w */
    public Point f377055w = null;
    public int B = 0;

    /* renamed from: J */
    public q3 f377038J = new q3("mPreviewHandlerThread");
    public final int K = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_face_action_cache_data_size, 5);
    public volatile AtomicInteger L = new AtomicInteger(0);

    public q(FaceActionUI faceActionUI, rz1.i iVar) {
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_face_action_copy_data, true);
        this.M = zNa;
        boolean zNa2 = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_face_action_old_ui_camera_preview_sy, false);
        this.N = zNa2;
        this.P = new c(this);
        this.Q = new m(this);
        this.G = 2;
        this.f377056x = faceActionUI;
        this.f377048p = false;
        this.f377050r = false;
        this.f377040e = null;
        this.f377048p = false;
        this.F = false;
        this.H = iVar;
        m2.j("MicroMsg.FaceReflectCam", "clicfg_face_action_copy_data :%b\uff0cenableCameraPreviewSy\uff1a%b", Boolean.valueOf(zNa), Boolean.valueOf(zNa2));
    }

    public static void a(q qVar, SurfaceTexture surfaceTexture) {
        qVar.getClass();
        m2.j("MicroMsg.FaceReflectCam", "start Preview", null);
        m2.j("MicroMsg.FaceReflectCam", "mIsPreviewing is " + qVar.f377050r, null);
        if (qVar.f377042g == null || qVar.f377050r) {
            return;
        }
        try {
            qVar.f377042g.i(surfaceTexture);
        } catch (IOException e16) {
            m2.j("MicroMsg.FaceReflectCam", "start Preview failed:" + e16.getMessage(), null);
        }
        s.o(qVar.f377043h, qVar.f377044i, 5);
        qVar.f377042g.k();
        qVar.f377050r = true;
        m2.j("MicroMsg.FaceReflectCam", "start preview, is previewing", null);
        if (qVar.G == 1) {
            x3.i(new j(qVar), 500L);
        }
    }

    public static boolean b(q qVar) throws IOException {
        Point point;
        boolean z16;
        Object[] objArr;
        Iterator it;
        float f16;
        Point point2;
        qVar.getClass();
        m2.j("MicroMsg.FaceReflectCam", "start open camera", null);
        boolean z17 = false;
        qVar.f377048p = false;
        qVar.f377047o = true;
        int iD = tn.q.f365960a.d();
        int i16 = 0;
        while (true) {
            if (i16 >= iD) {
                i16 = -1;
                break;
            }
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(i16, cameraInfo);
            int i17 = cameraInfo.facing;
            if ((i17 == 1 && qVar.f377047o) || (i17 == 0 && !qVar.f377047o)) {
                break;
            }
            i16++;
        }
        if (i16 == -1) {
            m2.j("MicroMsg.FaceReflectCam", "not found available camera id", null);
            return false;
        }
        boolean z18 = x8.f182599a;
        SystemClock.elapsedRealtime();
        m2.j("MicroMsg.FaceReflectCam", "openCameraRes\uff1a" + qVar.I, null);
        if (qVar.I == null) {
            m2.j("MicroMsg.FaceReflectCam", "openCameraRes is null", null);
            if (qVar.G == 1) {
                m2.j("MicroMsg.FaceReflectCam", "mFaceReflectController openCameraRe", null);
                try {
                    qVar.I = vn.i.d(null, i16, null);
                } catch (Exception unused) {
                    return false;
                }
            } else {
                m2.j("MicroMsg.FaceReflectCam", "mFaceActionUI openCameraRe", null);
                qVar.I = vn.i.d(qVar.f377056x.getContext(), i16, null);
            }
        }
        if (qVar.I == null) {
            m2.j("MicroMsg.FaceReflectCam", "in open(), openCameraRes == null", null);
            try {
                throw new IOException();
            } catch (IOException e16) {
                m2.j("MicroMsg.FaceReflectCam", "set cameraRes exception" + e16.getMessage(), null);
                return false;
            }
        }
        qVar.B = i16;
        qVar.f377048p = true;
        SystemClock.elapsedRealtime();
        vn.h hVar = qVar.I;
        int i18 = hVar.f384826b;
        qVar.f377045m = i18;
        boolean z19 = i18 % 180 != 0;
        qVar.f377046n = z19;
        d1 d1Var = hVar.f384825a;
        qVar.f377042g = d1Var;
        if (d1Var == null) {
            m2.e("MicroMsg.FaceReflectCam", "in open(), camera == null, bNeedRotate=[%s]", Boolean.valueOf(z19));
            try {
                throw new IOException();
            } catch (IOException e17) {
                m2.j("MicroMsg.FaceReflectCam", "set cameraRotation exception" + e17.getMessage(), null);
            }
        }
        try {
            Camera.Parameters parametersC = qVar.f377042g.c();
            if (qVar.G == 1) {
                throw null;
            }
            int i19 = qVar.f377056x.getResources().getDisplayMetrics().widthPixels;
            int i26 = qVar.f377056x.getResources().getDisplayMetrics().heightPixels;
            if (parametersC == null) {
                return false;
            }
            Point point3 = new Point(i19, i26);
            qVar.f377054v = point3;
            String str = parametersC.get("preview-size-values");
            if (str == null) {
                str = parametersC.get("preview-size-value");
            }
            if (str != null) {
                ArrayList arrayList = new ArrayList(parametersC.getSupportedPreviewSizes());
                Collections.sort(arrayList, new p(null));
                float f17 = point3.x / point3.y;
                long jW = x8.w(a3.f181960a);
                Iterator it5 = arrayList.iterator();
                float f18 = Float.POSITIVE_INFINITY;
                Point point4 = null;
                while (true) {
                    if (it5.hasNext()) {
                        Camera.Size size = (Camera.Size) it5.next();
                        int i27 = size.width;
                        int i28 = size.height;
                        m2.j("MicroMsg.FaceReflectCam", "realWidth: %d, realHeight: %d", Integer.valueOf(i27), Integer.valueOf(i28));
                        int i29 = i27 * i28;
                        if (i29 >= 150400 && i29 <= 983040) {
                            boolean z26 = i27 > i28 ? true : z17;
                            int i36 = z26 ? i28 : i27;
                            int i37 = z26 ? i27 : i28;
                            if (i36 == point3.x && i37 == point3.y) {
                                it = it5;
                                if (((double) jW) / (((((((double) i36) * ((double) i37)) * 3.0d) / 2.0d) / 1024.0d) / 1024.0d) >= 5.0d) {
                                    point = new Point(i27, i28);
                                    m2.j("MicroMsg.FaceReflectCam", "Found preview size exactly matching screen size: " + point, null);
                                    break;
                                }
                            } else {
                                it = it5;
                            }
                            float fAbs = Math.abs((i36 / i37) - f17);
                            if (i27 % 10 == 0) {
                                if (fAbs < f18) {
                                    f16 = f17;
                                    point2 = point3;
                                    if (((double) jW) / (((((((double) i27) * ((double) i28)) * 3.0d) / 2.0d) / 1024.0d) / 1024.0d) >= 5.0d) {
                                        f18 = fAbs;
                                        point4 = new Point(i27, i28);
                                    }
                                } else {
                                    f16 = f17;
                                    point2 = point3;
                                }
                                m2.j("MicroMsg.FaceReflectCam", "diff:[%s] newdiff:[%s] w:[%s] h:[%s]", Float.valueOf(f18), Float.valueOf(fAbs), Integer.valueOf(i27), Integer.valueOf(i28));
                            }
                            point3 = point2;
                            f17 = f16;
                            it5 = it;
                            z17 = false;
                        } else {
                            it = it5;
                        }
                        f16 = f17;
                        point2 = point3;
                        point3 = point2;
                        f17 = f16;
                        it5 = it;
                        z17 = false;
                    } else {
                        if (point4 == null) {
                            Camera.Size previewSize = parametersC.getPreviewSize();
                            if (previewSize != null) {
                                point4 = new Point(previewSize.width, previewSize.height);
                                objArr = null;
                                m2.j("MicroMsg.FaceReflectCam", "No suitable preview sizes, using default: " + point4, null);
                            } else {
                                objArr = null;
                                m2.e("MicroMsg.FaceReflectCam", "hy: can not find default size!!", null);
                            }
                        } else {
                            objArr = null;
                        }
                        m2.j("MicroMsg.FaceReflectCam", "Found best approximate preview size: " + point4, objArr);
                        point = point4;
                    }
                }
            } else {
                point = null;
            }
            if (point == null) {
                throw null;
            }
            qVar.f377053u = point;
            qVar.f377055w = new Point(qVar.f377053u);
            Objects.toString(qVar.f377054v);
            Objects.toString(qVar.f377053u);
            Objects.toString(qVar.f377055w);
            Point point5 = qVar.f377053u;
            int i38 = point5.x;
            qVar.f377043h = i38;
            int i39 = point5.y;
            qVar.f377044i = i39;
            parametersC.setPreviewSize(i38, i39);
            m2.e("MicroMsg.FaceReflectCam", "mDesiredPreviewWidth\uff1a" + qVar.f377043h, null);
            m2.e("MicroMsg.FaceReflectCam", "mDesiredPreviewHeight\uff1a" + qVar.f377044i, null);
            parametersC.setZoom(0);
            parametersC.setSceneMode("auto");
            try {
                if (parametersC.getSupportedFocusModes() == null || !parametersC.getSupportedFocusModes().contains("auto")) {
                    m2.j("MicroMsg.FaceReflectCam", "camera not support FOCUS_MODE_AUTO", null);
                } else {
                    m2.j("MicroMsg.FaceReflectCam", "set FocusMode to FOCUS_MODE_AUTO", null);
                    parametersC.setFocusMode("auto");
                }
            } catch (Exception e18) {
                m2.e("MicroMsg.FaceReflectCam", "set focus mode error: %s", e18.getMessage());
            }
            List<Integer> supportedPreviewFormats = parametersC.getSupportedPreviewFormats();
            Iterator<Integer> it6 = supportedPreviewFormats.iterator();
            boolean z27 = false;
            while (true) {
                if (!it6.hasNext()) {
                    z16 = false;
                    break;
                }
                int iIntValue = it6.next().intValue();
                if (iIntValue == 17) {
                    z16 = true;
                    break;
                }
                if (iIntValue == 842094169) {
                    z27 = true;
                }
            }
            if (z16) {
                parametersC.setPreviewFormat(17);
            } else if (z27) {
                m2.e("MicroMsg.FaceReflectCam", "Preview not support PixelFormat.YCbCr_420_SP, but hasYU12", null);
                parametersC.setPreviewFormat(842094169);
            } else {
                m2.e("MicroMsg.FaceReflectCam", "Preview not support PixelFormat.YCbCr_420_SP. Use format: %s", supportedPreviewFormats.get(0));
                parametersC.setPreviewFormat(supportedPreviewFormats.get(0).intValue());
            }
            if (qVar.f377046n) {
                parametersC.setRotation(qVar.f377045m);
            }
            double d16 = qVar.f377043h / qVar.f377044i;
            if (qVar.A.getmAspectRatio() != d16) {
                x3.h(new i(qVar, d16));
            }
            if (v1.f384934b.f384787t > 0) {
                m2.j("MicroMsg.FaceReflectCam", "set frame rate > 0, do not try set preview fps range", null);
            } else {
                List<int[]> supportedPreviewFpsRange = parametersC.getSupportedPreviewFpsRange();
                if (supportedPreviewFpsRange != null && supportedPreviewFpsRange.size() != 0) {
                    int size2 = supportedPreviewFpsRange.size();
                    int i46 = Integer.MIN_VALUE;
                    int i47 = Integer.MIN_VALUE;
                    boolean z28 = false;
                    for (int i48 = 0; i48 < size2; i48++) {
                        int[] iArr = supportedPreviewFpsRange.get(i48);
                        if (iArr != null && iArr.length > 1) {
                            int i49 = iArr[0];
                            int i56 = iArr[1];
                            m2.j("MicroMsg.FaceReflectCam", "dkfps %d:[%d %d]", Integer.valueOf(i48), Integer.valueOf(i49), Integer.valueOf(i56));
                            if (i49 >= 0 && i56 >= i49) {
                                if (i56 >= i47 && !z28) {
                                    i47 = i56;
                                    i46 = i49;
                                }
                                if (i56 >= 30000) {
                                    z28 = true;
                                }
                            }
                        }
                    }
                    m2.j("MicroMsg.FaceReflectCam", "dkfps get fit  [%d %d], max target fps %d", Integer.valueOf(i46), Integer.valueOf(i47), 30);
                    if (i46 != Integer.MAX_VALUE && i47 != Integer.MAX_VALUE) {
                        try {
                            parametersC.setPreviewFpsRange(i46, i47);
                            m2.j("MicroMsg.FaceReflectCam", "set fps range %d %d", Integer.valueOf(i46), Integer.valueOf(i47));
                        } catch (Exception e19) {
                            m2.j("MicroMsg.FaceReflectCam", "trySetPreviewFpsRangeParameters Exception, %s, %s", Looper.myLooper(), e19.getMessage());
                        }
                    }
                }
            }
            List<int[]> supportedPreviewFpsRange2 = parametersC.getSupportedPreviewFpsRange();
            supportedPreviewFpsRange2.size();
            for (int i57 = 0; i57 < supportedPreviewFpsRange2.size(); i57++) {
                for (int i58 : supportedPreviewFpsRange2.get(i57)) {
                    m2.j("MicroMsg.FaceReflectCam", "Camera SupportedPreviewFpsRange\uff1a", Integer.valueOf(i58));
                }
            }
            m2.j("MicroMsg.FaceReflectCam", "Camera preview-fps-range\uff1a" + parametersC.get("preview-fps-range"), null);
            m2.j("MicroMsg.FaceReflectCam", "Camera preview-fps-range\uff1a" + parametersC.get("preview-frame-rate"), null);
            try {
                qVar.f377042g.f(parametersC);
            } catch (Exception e26) {
                m2.n("MicroMsg.FaceReflectCam", e26, "setParameters error", new Object[0]);
            }
            return qVar.f377048p;
        } catch (Exception e27) {
            m2.n("MicroMsg.FaceReflectCam", e27, "camera getParameters error: %s", e27.getMessage());
            return false;
        }
    }

    public void c() {
        m2.j("MicroMsg.FaceReflectCam", "closeCamera start", null);
        this.f377039d = null;
        this.H = null;
        q3 q3Var = this.f377038J;
        if (q3Var != null) {
            q3Var.quit();
            this.f377038J = null;
        }
        if (this.f377042g != null) {
            try {
                if (this.f377050r) {
                    this.f377050r = false;
                    this.f377042g.l();
                    this.f377042g.g(null);
                    m2.j("MicroMsg.FaceReflectCam", "stop preview, not previewing", null);
                }
            } catch (Exception e16) {
                m2.j("MicroMsg.FaceReflectCam", "Error setting camera preview: " + e16.getMessage(), null);
            }
            try {
                try {
                    this.f377042g.d();
                    this.f377042g = null;
                    v.b().d(this.Q);
                    rz1.j.f351087a.f351092e = null;
                } catch (Exception e17) {
                    m2.j("MicroMsg.FaceReflectCam", "Error setting camera preview: " + e17.getMessage(), null);
                }
            } finally {
                this.f377042g = null;
            }
        }
        m2.j("MicroMsg.FaceReflectCam", "closeCamera end", null);
    }

    public final void d(SurfaceTexture surfaceTexture) {
        m2.j("MicroMsg.FaceReflectCam", "openCameraForSurfaceTexture", null);
        if (this.G == 1) {
            throw null;
        }
        this.f377058z.setVisibility(0);
        g();
        q3 q3Var = this.f377041f;
        if (q3Var == null) {
            m2.j("MicroMsg.FaceReflectCam", "back thread is not running", null);
        } else {
            q3Var.post(new f(this));
            this.f377041f.post(new g(this, surfaceTexture));
        }
    }

    public void e(Camera.PreviewCallback previewCallback) {
        d1 d1Var = this.f377042g;
        if (d1Var == null) {
            m2.s("MicroMsg.FaceReflectCam", "hy: camera is null. setPreviewCallback failed", null);
            return;
        }
        int bitsPerPixel = ((this.f377043h * this.f377044i) * ImageFormat.getBitsPerPixel(d1Var.c().getPreviewFormat())) / 8;
        for (int i16 = 0; i16 < this.K; i16++) {
            this.f377042g.a(s.f94498d.m(Integer.valueOf(bitsPerPixel)));
        }
        this.f377042g.h(new b(this, previewCallback));
        v.b().a(this.Q);
    }

    public void f(MMTextureView mMTextureView) {
        this.f377039d = mMTextureView;
        if (mMTextureView.isAvailable()) {
            d(mMTextureView.getSurfaceTexture());
        }
        this.f377039d.setSurfaceTextureListener(this);
        this.f377039d.setVisibility(0);
        this.f377039d.setAlpha(0.0f);
        if (this.G != 2 || this.F) {
            return;
        }
        x3.i(new d(this), 700L);
    }

    public void g() {
        if (this.f377040e == null) {
            m2.j("MicroMsg.FaceReflectCam", "start camera thread", null);
            int i16 = wd5.i.f391268b;
            HandlerThread handlerThreadA = wd5.f.a("cameraBackground", 5);
            this.f377040e = handlerThreadA;
            handlerThreadA.start();
            this.f377041f = new q3(this.f377040e.getLooper());
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j("MicroMsg.FaceReflectCam", "onSurfaceTextureAvailable, width: %s, height: %s", Integer.valueOf(i16), Integer.valueOf(i17));
        d(surfaceTexture);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) throws InterruptedException {
        m2.j("MicroMsg.FaceReflectCam", "surfaceDestroyed", null);
        q3 q3Var = this.f377041f;
        if (q3Var != null) {
            q3Var.post(new h(this));
            if (this.f377040e != null) {
                m2.j("MicroMsg.FaceReflectCam", "stop camera thread", null);
                try {
                    Thread.sleep(500L, 0);
                } catch (InterruptedException e16) {
                    m2.j("MicroMsg.FaceReflectCam", "background thread sleep error\uff1a" + e16.getMessage(), null);
                }
                this.f377040e.quitSafely();
                try {
                    this.f377040e.join();
                    this.f377040e = null;
                    this.f377041f = null;
                } catch (InterruptedException e17) {
                    m2.j("MicroMsg.FaceReflectCam", "stop xbackground thread error\uff1a" + e17.getMessage(), null);
                }
                m2.j("MicroMsg.FaceReflectCam", "stop camera thread finish", null);
            }
        } else {
            m2.j("MicroMsg.FaceReflectCam", "back thread is not running", null);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
