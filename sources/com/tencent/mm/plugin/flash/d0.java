package com.tencent.mm.plugin.flash;

import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMTextureView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import vn.d1;
import vn.v1;

/* loaded from: classes13.dex */
public class d0 {

    /* renamed from: a */
    public MMTextureView f129001a;

    /* renamed from: c */
    public q3 f129003c;

    /* renamed from: d */
    public d1 f129004d;

    /* renamed from: e */
    public int f129005e;

    /* renamed from: f */
    public int f129006f;

    /* renamed from: g */
    public int f129007g;

    /* renamed from: h */
    public boolean f129008h;

    /* renamed from: i */
    public boolean f129009i;

    /* renamed from: p */
    public vn.h f129016p;

    /* renamed from: q */
    public Context f129017q;

    /* renamed from: l */
    public Point f129012l = null;

    /* renamed from: m */
    public Point f129013m = null;

    /* renamed from: n */
    public Point f129014n = null;

    /* renamed from: o */
    public int f129015o = 0;

    /* renamed from: r */
    public final com.tencent.mm.plugin.facedetect.model.u f129018r = new z(this);

    /* renamed from: k */
    public boolean f129011k = false;

    /* renamed from: b */
    public HandlerThread f129002b = null;

    /* renamed from: j */
    public boolean f129010j = false;

    public d0(Context context) {
        this.f129017q = context;
    }

    public static boolean a(d0 d0Var) {
        Point point;
        boolean z16;
        Object[] objArr;
        Iterator it;
        float f16;
        Point point2;
        d0Var.getClass();
        m2.j("MicroMsg.FaceFlashManagerCamera", "start open camera", null);
        boolean z17 = false;
        d0Var.f129010j = false;
        d0Var.f129009i = true;
        int numberOfCameras = Camera.getNumberOfCameras();
        int i16 = 0;
        while (true) {
            if (i16 >= numberOfCameras) {
                i16 = -1;
                break;
            }
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(i16, cameraInfo);
            int i17 = cameraInfo.facing;
            if (i17 == 1 && d0Var.f129009i) {
                m2.e("MicroMsg.FaceFlashManagerCamera", "openCamera found front Camera ", null);
                break;
            }
            if (i17 == 0 && !d0Var.f129009i) {
                m2.e("MicroMsg.FaceFlashManagerCamera", "openCamera found front Camera", null);
                break;
            }
            i16++;
        }
        if (i16 == -1) {
            m2.j("MicroMsg.FaceFlashManagerCamera", "not found available camera id", null);
            return false;
        }
        boolean z18 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (d0Var.f129016p == null) {
            m2.j("MicroMsg.FaceFlashManagerCamera", "openCameraRes is null", null);
            try {
                d0Var.f129016p = vn.i.d(d0Var.f129017q, i16, null);
            } catch (Exception e16) {
                m2.n("MicroMsg.FaceFlashManagerCamera", e16, "MicroMsg.FaceFlashManagerError", new Object[0]);
                return false;
            }
        }
        if (d0Var.f129016p == null) {
            m2.e("MicroMsg.FaceFlashManagerCamera", "in open(), openCameraRes == null", null);
            return false;
        }
        d0Var.f129015o = i16;
        d0Var.f129010j = true;
        m2.j("MicroMsg.FaceFlashManagerCamera", "openCamera done, cameraId=[%s] costTime=[%s]", Integer.valueOf(i16), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        vn.h hVar = d0Var.f129016p;
        int i18 = hVar.f384826b;
        d0Var.f129007g = i18;
        boolean z19 = i18 % 180 != 0;
        d0Var.f129008h = z19;
        d1 d1Var = hVar.f384825a;
        d0Var.f129004d = d1Var;
        if (d1Var == null) {
            m2.j("MicroMsg.FaceFlashManagerCamera", "in open(), camera == null, bNeedRotate=[%s]", Boolean.valueOf(z19));
            return false;
        }
        try {
            Camera.Parameters parametersC = d1Var.c();
            if (parametersC == null) {
                m2.j("MicroMsg.FaceFlashManagerCamera", "in open(), parameters == null", null);
                return false;
            }
            Point point3 = new Point(d0Var.f129017q.getResources().getDisplayMetrics().widthPixels, d0Var.f129017q.getResources().getDisplayMetrics().heightPixels);
            d0Var.f129013m = point3;
            String str = parametersC.get("preview-size-values");
            if (str == null) {
                str = parametersC.get("preview-size-value");
            }
            if (str != null) {
                ArrayList arrayList = new ArrayList(parametersC.getSupportedPreviewSizes());
                Collections.sort(arrayList, new c0(null));
                float f17 = point3.x / point3.y;
                long jW = x8.w(a3.f181960a);
                Iterator it5 = arrayList.iterator();
                float f18 = Float.POSITIVE_INFINITY;
                Point point4 = null;
                while (true) {
                    if (it5.hasNext()) {
                        Camera.Size size = (Camera.Size) it5.next();
                        int i19 = size.width;
                        int i26 = size.height;
                        m2.j("MicroMsg.FaceFlashManagerCamera", "realWidth: %d, realHeight: %d", Integer.valueOf(i19), Integer.valueOf(i26));
                        int i27 = i19 * i26;
                        if (i27 >= 150400 && i27 <= 983040) {
                            boolean z26 = i19 > i26 ? true : z17;
                            int i28 = z26 ? i26 : i19;
                            int i29 = z26 ? i19 : i26;
                            if (i28 == point3.x && i29 == point3.y) {
                                it = it5;
                                if (((double) jW) / (((((((double) i28) * ((double) i29)) * 3.0d) / 2.0d) / 1024.0d) / 1024.0d) >= 5.0d) {
                                    point = new Point(i19, i26);
                                    m2.j("MicroMsg.FaceFlashManagerCamera", "Found preview size exactly matching screen size: " + point, null);
                                    break;
                                }
                            } else {
                                it = it5;
                            }
                            float fAbs = Math.abs((i28 / i29) - f17);
                            if (i19 % 10 == 0) {
                                if (fAbs < f18) {
                                    f16 = f17;
                                    point2 = point3;
                                    if (((double) jW) / (((((((double) i19) * ((double) i26)) * 3.0d) / 2.0d) / 1024.0d) / 1024.0d) >= 5.0d) {
                                        f18 = fAbs;
                                        point4 = new Point(i19, i26);
                                    }
                                } else {
                                    f16 = f17;
                                    point2 = point3;
                                }
                                m2.j("MicroMsg.FaceFlashManagerCamera", "diff:[%s] newdiff:[%s] w:[%s] h:[%s]", Float.valueOf(f18), Float.valueOf(fAbs), Integer.valueOf(i19), Integer.valueOf(i26));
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
                                m2.j("MicroMsg.FaceFlashManagerCamera", "No suitable preview sizes, using default: " + point4, null);
                            } else {
                                objArr = null;
                                m2.e("MicroMsg.FaceFlashManagerCamera", "hy: can not find default size!!", null);
                            }
                        } else {
                            objArr = null;
                        }
                        m2.j("MicroMsg.FaceFlashManagerCamera", "Found best approximate preview size: " + point4, objArr);
                        point = point4;
                    }
                }
            } else {
                point = null;
            }
            if (point == null) {
                throw null;
            }
            d0Var.f129012l = point;
            d0Var.f129014n = new Point(d0Var.f129012l);
            Objects.toString(d0Var.f129013m);
            Objects.toString(d0Var.f129012l);
            Objects.toString(d0Var.f129014n);
            Point point5 = d0Var.f129012l;
            int i36 = point5.x;
            d0Var.f129005e = i36;
            int i37 = point5.y;
            d0Var.f129006f = i37;
            parametersC.setPreviewSize(i36, i37);
            parametersC.setZoom(0);
            parametersC.setSceneMode("auto");
            try {
                if (parametersC.getSupportedFocusModes() == null || !parametersC.getSupportedFocusModes().contains("auto")) {
                    m2.j("MicroMsg.FaceFlashManagerCamera", "camera not support FOCUS_MODE_AUTO", null);
                } else {
                    m2.j("MicroMsg.FaceFlashManagerCamera", "set FocusMode to FOCUS_MODE_AUTO", null);
                    parametersC.setFocusMode("auto");
                }
            } catch (Exception e17) {
                m2.e("MicroMsg.FaceFlashManagerCamera", "set focus mode error: %s", e17.getMessage());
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
                m2.e("MicroMsg.FaceFlashManagerCamera", "Preview not support PixelFormat.YCbCr_420_SP, but hasYU12", null);
                parametersC.setPreviewFormat(842094169);
            } else {
                m2.e("MicroMsg.FaceFlashManagerCamera", "Preview not support PixelFormat.YCbCr_420_SP. Use format: %s", supportedPreviewFormats.get(0));
                parametersC.setPreviewFormat(supportedPreviewFormats.get(0).intValue());
            }
            if (d0Var.f129008h) {
                parametersC.setRotation(d0Var.f129007g);
            }
            if (v1.f384934b.f384787t > 0) {
                m2.j("MicroMsg.FaceFlashManagerCamera", "set frame rate > 0, do not try set preview fps range", null);
            } else {
                List<int[]> supportedPreviewFpsRange = parametersC.getSupportedPreviewFpsRange();
                if (supportedPreviewFpsRange != null && supportedPreviewFpsRange.size() != 0) {
                    int size2 = supportedPreviewFpsRange.size();
                    int i38 = Integer.MIN_VALUE;
                    int i39 = Integer.MIN_VALUE;
                    boolean z28 = false;
                    for (int i46 = 0; i46 < size2; i46++) {
                        int[] iArr = supportedPreviewFpsRange.get(i46);
                        if (iArr != null && iArr.length > 1) {
                            int i47 = iArr[0];
                            int i48 = iArr[1];
                            m2.j("MicroMsg.FaceFlashManagerCamera", "dkfps %d:[%d %d]", Integer.valueOf(i46), Integer.valueOf(i47), Integer.valueOf(i48));
                            if (i47 >= 0 && i48 >= i47) {
                                if (i48 >= i39 && !z28) {
                                    i39 = i48;
                                    i38 = i47;
                                }
                                if (i48 >= 30000) {
                                    z28 = true;
                                }
                            }
                        }
                    }
                    m2.j("MicroMsg.FaceFlashManagerCamera", "dkfps get fit  [%d %d], max target fps %d", Integer.valueOf(i38), Integer.valueOf(i39), 30);
                    if (i38 != Integer.MAX_VALUE && i39 != Integer.MAX_VALUE) {
                        try {
                            parametersC.setPreviewFpsRange(i38, i39);
                            m2.j("MicroMsg.FaceFlashManagerCamera", "set fps range %d %d", Integer.valueOf(i38), Integer.valueOf(i39));
                        } catch (Exception e18) {
                            m2.j("MicroMsg.FaceFlashManagerCamera", "trySetPreviewFpsRangeParameters Exception, %s, %s", Looper.myLooper(), e18.getMessage());
                        }
                    }
                }
            }
            List<int[]> supportedPreviewFpsRange2 = parametersC.getSupportedPreviewFpsRange();
            supportedPreviewFpsRange2.size();
            for (int i49 = 0; i49 < supportedPreviewFpsRange2.size(); i49++) {
                for (int i56 : supportedPreviewFpsRange2.get(i49)) {
                    m2.j("MicroMsg.FaceFlashManagerCamera", "Camera SupportedPreviewFpsRange\uff1a", Integer.valueOf(i56));
                }
            }
            m2.j("MicroMsg.FaceFlashManagerCamera", "Camera preview-fps-range\uff1a" + parametersC.get("preview-fps-range"), null);
            m2.j("MicroMsg.FaceFlashManagerCamera", "Camera preview-fps-range\uff1a" + parametersC.get("preview-frame-rate"), null);
            try {
                d0Var.f129004d.f(parametersC);
            } catch (Exception e19) {
                m2.n("MicroMsg.FaceFlashManagerCamera", e19, "setParameters error", new Object[0]);
            }
            return d0Var.f129010j;
        } catch (Exception e26) {
            m2.n("MicroMsg.FaceFlashManagerCamera", e26, "camera getParameters error: %s", e26.getMessage());
            return false;
        }
    }

    public float b() {
        try {
            String str = this.f129004d.c().get("preview-size");
            m2.j("MicroMsg.FaceFlashManagerCamera", "preview size:%s", str);
            String[] strArrSplit = str.split("x");
            return (Integer.parseInt(strArrSplit[0]) * 1.0f) / Integer.parseInt(strArrSplit[1]);
        } catch (Exception unused) {
            return 1.0f;
        }
    }

    public Point c() {
        try {
            String str = this.f129004d.c().get("preview-size");
            m2.j("MicroMsg.FaceFlashManagerCamera", "preview size:%s", str);
            String[] strArrSplit = str.split("x");
            this.f129005e = Integer.parseInt(strArrSplit[0]);
            this.f129006f = Integer.parseInt(strArrSplit[1]);
        } catch (Exception unused) {
        }
        return new Point(this.f129005e, this.f129006f);
    }

    public void d(MMTextureView mMTextureView, b0 b0Var) {
        m2.j("MicroMsg.FaceFlashManagerCamera", "openCameraForSurfaceTexture", null);
        this.f129001a = mMTextureView;
        if (this.f129002b == null) {
            m2.j("MicroMsg.FaceFlashManagerCamera", "start camera thread", null);
            int i16 = wd5.i.f391268b;
            HandlerThread handlerThreadA = wd5.f.a("cameraBackground", 5);
            this.f129002b = handlerThreadA;
            handlerThreadA.start();
            this.f129003c = new q3(this.f129002b.getLooper());
        }
        q3 q3Var = this.f129003c;
        if (q3Var != null) {
            q3Var.post(new v(this, b0Var));
        } else {
            m2.j("MicroMsg.FaceFlashManagerCamera", "back thread is not running", null);
        }
    }

    public void e(Camera.PreviewCallback previewCallback) {
        d1 d1Var = this.f129004d;
        if (d1Var == null) {
            m2.s("MicroMsg.FaceFlashManagerCamera", "hy: camera is null. setPreviewCallback failed", null);
            return;
        }
        int bitsPerPixel = ((this.f129005e * this.f129006f) * ImageFormat.getBitsPerPixel(d1Var.c().getPreviewFormat())) / 8;
        for (int i16 = 0; i16 < 5; i16++) {
            this.f129004d.a(com.tencent.mm.plugin.facedetect.model.s.f94498d.m(Integer.valueOf(bitsPerPixel)));
        }
        this.f129004d.h(new y(this, previewCallback));
        com.tencent.mm.plugin.facedetect.model.v.b().a(this.f129018r);
    }

    public boolean f(SurfaceTexture surfaceTexture, b0 b0Var) {
        m2.j("MicroMsg.FaceFlashManagerCamera", "mIsPreviewing is " + this.f129011k, null);
        if (this.f129004d != null && !this.f129011k) {
            this.f129011k = true;
            this.f129003c.post(new x(this, surfaceTexture, b0Var));
            m2.j("MicroMsg.FaceFlashManagerCamera", "start preview, is previewing", null);
        }
        return this.f129011k;
    }

    public void g() {
        m2.j("MicroMsg.FaceFlashManagerCamera", "stopPreview, isPreviewing: %s", Boolean.valueOf(this.f129011k));
        d1 d1Var = this.f129004d;
        if (d1Var == null || d1Var.f384766c || !this.f129011k) {
            return;
        }
        m2.j("MicroMsg.FaceFlashManagerCamera", "just stopPreview", null);
        this.f129004d.l();
        this.f129011k = false;
        com.tencent.mm.plugin.facedetect.model.s.f94498d.c();
    }
}
