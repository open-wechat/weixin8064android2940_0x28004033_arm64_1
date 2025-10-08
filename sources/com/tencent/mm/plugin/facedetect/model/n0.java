package com.tencent.mm.plugin.facedetect.model;

import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import vn.d1;

/* loaded from: classes13.dex */
public class n0 {

    /* renamed from: a */
    public final Context f94480a;

    /* renamed from: b */
    public d1 f94481b;

    /* renamed from: f */
    public boolean f94485f;

    /* renamed from: g */
    public int f94486g;

    /* renamed from: c */
    public boolean f94482c = false;

    /* renamed from: d */
    public Point f94483d = null;

    /* renamed from: e */
    public Point f94484e = null;

    /* renamed from: h */
    public boolean f94487h = true;

    /* renamed from: i */
    public boolean f94488i = false;

    /* renamed from: j */
    public Point f94489j = null;

    public n0(Context context) {
        this.f94480a = context;
    }

    public void a(SurfaceTexture surfaceTexture, boolean z16, int i16) throws IOException {
        Camera.Parameters parameters;
        String str;
        Point point;
        boolean z17;
        Object[] objArr;
        Iterator it;
        String str2;
        String str3;
        String str4 = "MicroMsg.FaceScanCamera";
        if (this.f94482c) {
            m2.s("MicroMsg.FaceScanCamera", "in open(), previewing", null);
            b();
        }
        this.f94487h = z16;
        int iD = tn.q.f365960a.d();
        int i17 = 0;
        while (true) {
            if (i17 >= iD) {
                i17 = -1;
                break;
            }
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(i17, cameraInfo);
            int i18 = cameraInfo.facing;
            if ((i18 == 1 && this.f94487h) || (i18 == 0 && !this.f94487h)) {
                break;
            } else {
                i17++;
            }
        }
        boolean z18 = x8.f182599a;
        SystemClock.elapsedRealtime();
        vn.h hVarD = vn.i.d(this.f94480a, i17, null);
        if (hVarD == null) {
            m2.e("MicroMsg.FaceScanCamera", "in open(), openCameraRes == null", null);
            throw new IOException();
        }
        this.f94488i = true;
        SystemClock.elapsedRealtime();
        int i19 = hVarD.f384826b;
        this.f94486g = i19;
        boolean z19 = i19 % 180 != 0;
        this.f94485f = z19;
        d1 d1Var = hVarD.f384825a;
        this.f94481b = d1Var;
        if (d1Var == null) {
            m2.e("MicroMsg.FaceScanCamera", "in open(), camera == null, bNeedRotate=[%s]", Boolean.valueOf(z19));
            throw new IOException();
        }
        d1Var.i(surfaceTexture);
        Camera.Parameters parametersC = this.f94481b.c();
        Point point2 = this.f94484e;
        String str5 = parametersC.get("preview-size-values");
        if (str5 == null) {
            str5 = parametersC.get("preview-size-value");
        }
        if (str5 != null) {
            ArrayList arrayList = new ArrayList(parametersC.getSupportedPreviewSizes());
            Collections.sort(arrayList, new m0(null));
            float f16 = point2.x / point2.y;
            long jW = x8.w(a3.f181960a);
            Iterator it5 = arrayList.iterator();
            float f17 = Float.POSITIVE_INFINITY;
            point = null;
            while (true) {
                if (it5.hasNext()) {
                    Camera.Size size = (Camera.Size) it5.next();
                    int i26 = size.width;
                    int i27 = size.height;
                    m2.j(str4, "realWidth: %d, realHeight: %d", Integer.valueOf(i26), Integer.valueOf(i27));
                    int i28 = i26 * i27;
                    if (i28 >= 150400 && i28 <= 983040) {
                        boolean z26 = i26 > i27;
                        int i29 = z26 ? i27 : i26;
                        int i36 = z26 ? i26 : i27;
                        if (i29 == point2.x && i36 == point2.y) {
                            String str6 = str4;
                            parameters = parametersC;
                            if (((double) jW) / (((((((double) i29) * ((double) i36)) * 3.0d) / 2.0d) / 1024.0d) / 1024.0d) >= 5.0d) {
                                Point point3 = new Point(i26, i27);
                                str = str6;
                                m2.j(str, "Found preview size exactly matching screen size: " + point3, null);
                                point = point3;
                                break;
                            }
                            str3 = str6;
                        } else {
                            parameters = parametersC;
                            str3 = str4;
                        }
                        float fAbs = Math.abs((i29 / i36) - f16);
                        String str7 = str3;
                        if (fAbs < f17) {
                            it = it5;
                            if (((double) jW) / (((((((double) i26) * ((double) i27)) * 3.0d) / 2.0d) / 1024.0d) / 1024.0d) >= 5.0d) {
                                f17 = fAbs;
                                point = new Point(i26, i27);
                            }
                        } else {
                            it = it5;
                        }
                        str2 = str7;
                        m2.j(str2, "diff:[%s] newdiff:[%s] w:[%s] h:[%s]", Float.valueOf(f17), Float.valueOf(fAbs), Integer.valueOf(i26), Integer.valueOf(i27));
                    } else {
                        parameters = parametersC;
                        it = it5;
                        str2 = str4;
                    }
                    str4 = str2;
                    it5 = it;
                    parametersC = parameters;
                } else {
                    parameters = parametersC;
                    str = str4;
                    if (point == null) {
                        Camera.Size previewSize = parameters.getPreviewSize();
                        if (previewSize != null) {
                            point = new Point(previewSize.width, previewSize.height);
                            objArr = null;
                            m2.j(str, "No suitable preview sizes, using default: " + point, null);
                        } else {
                            objArr = null;
                            m2.e(str, "hy: can not find default size!!", null);
                        }
                    } else {
                        objArr = null;
                    }
                    m2.j(str, "Found best approximate preview size: " + point, objArr);
                }
            }
        } else {
            parameters = parametersC;
            str = "MicroMsg.FaceScanCamera";
            point = null;
        }
        if (point == null) {
            throw null;
        }
        this.f94483d = point;
        this.f94489j = new Point(point);
        Objects.toString(this.f94484e);
        Objects.toString(this.f94483d);
        Objects.toString(this.f94489j);
        Point point4 = this.f94483d;
        Camera.Parameters parameters2 = parameters;
        parameters2.setPreviewSize(point4.x, point4.y);
        parameters2.setZoom(0);
        parameters2.setSceneMode("auto");
        try {
            if (parameters2.getSupportedFocusModes() == null || !parameters2.getSupportedFocusModes().contains("auto")) {
                m2.j(str, "camera not support FOCUS_MODE_AUTO", null);
            } else {
                m2.j(str, "set FocusMode to FOCUS_MODE_AUTO", null);
                parameters2.setFocusMode("auto");
            }
        } catch (Exception e16) {
            m2.e(str, "set focus mode error: %s", e16.getMessage());
        }
        List<Integer> supportedPreviewFormats = parameters2.getSupportedPreviewFormats();
        Iterator<Integer> it6 = supportedPreviewFormats.iterator();
        boolean z27 = false;
        while (true) {
            if (!it6.hasNext()) {
                z17 = false;
                break;
            }
            int iIntValue = it6.next().intValue();
            if (iIntValue == 17) {
                z17 = true;
                break;
            } else if (iIntValue == 842094169) {
                z27 = true;
            }
        }
        if (z17) {
            parameters2.setPreviewFormat(17);
        } else if (z27) {
            m2.e(str, "Preview not support PixelFormat.YCbCr_420_SP, but hasYU12", null);
            parameters2.setPreviewFormat(842094169);
        } else {
            m2.e(str, "Preview not support PixelFormat.YCbCr_420_SP. Use format: %s", supportedPreviewFormats.get(0));
            parameters2.setPreviewFormat(supportedPreviewFormats.get(0).intValue());
        }
        if (this.f94485f) {
            parameters2.setRotation(this.f94486g);
        }
        this.f94481b.f(parameters2);
    }

    public void b() {
        if (this.f94481b != null) {
            boolean z16 = x8.f182599a;
            SystemClock.elapsedRealtime();
            if (this.f94482c) {
                this.f94481b.g(null);
                this.f94481b.l();
                this.f94482c = false;
                SystemClock.elapsedRealtime();
            }
            SystemClock.elapsedRealtime();
            this.f94481b.d();
            this.f94481b = null;
            this.f94488i = false;
            SystemClock.elapsedRealtime();
        }
    }

    public void c(Camera.PreviewCallback previewCallback) {
        d1 d1Var = this.f94481b;
        if (d1Var == null) {
            m2.s("MicroMsg.FaceScanCamera", "hy: camera is null. setPreviewCallback failed", null);
            return;
        }
        try {
            Point point = this.f94483d;
            this.f94481b.a(s.f94498d.m(Integer.valueOf(((point.x * point.y) * ImageFormat.getBitsPerPixel(d1Var.c().getPreviewFormat())) / 8)));
            this.f94481b.h(new l0(this, previewCallback));
        } catch (Exception e16) {
            m2.n("MicroMsg.FaceScanCamera", e16, "setPreviewCallback error: %s", e16.getMessage());
        }
    }

    public void d(SurfaceTexture surfaceTexture) {
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        if (this.f94481b == null || this.f94482c) {
            return;
        }
        if (surfaceTexture != null) {
            m2.j("MicroMsg.FaceScanCamera", "hy: SurfaceTexture is not null", null);
            this.f94481b.i(surfaceTexture);
        }
        Point point = this.f94483d;
        s.o(point.x, point.y, 5);
        this.f94481b.k();
        this.f94482c = true;
        SystemClock.elapsedRealtime();
    }
}
