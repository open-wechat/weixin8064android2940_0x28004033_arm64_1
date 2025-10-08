package xc5;

import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import com.tencent.stubs.logger.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class c implements e0 {

    /* renamed from: q */
    public static String f422470q = "BaseScanCamera";

    /* renamed from: a */
    public Camera f422471a;

    /* renamed from: h */
    public boolean f422478h;

    /* renamed from: i */
    public int f422479i;

    /* renamed from: l */
    public int f422482l;

    /* renamed from: m */
    public int f422483m;

    /* renamed from: n */
    public int f422484n;

    /* renamed from: b */
    public volatile boolean f422472b = false;

    /* renamed from: c */
    public volatile boolean f422473c = false;

    /* renamed from: d */
    public Point f422474d = null;

    /* renamed from: e */
    public Point f422475e = null;

    /* renamed from: f */
    public Point f422476f = null;

    /* renamed from: g */
    public float f422477g = 1.0f;

    /* renamed from: j */
    public boolean f422480j = false;

    /* renamed from: k */
    public int f422481k = -1;

    /* renamed from: o */
    public int f422485o = -1;

    /* renamed from: p */
    public String f422486p = "";

    public c() {
        f422470q += "#" + hashCode();
    }

    public void a() {
        Log.i(f422470q, "close(), previewing " + this.f422473c);
        if (this.f422471a != null) {
            this.f422472b = false;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f422471a.setPreviewCallback(null);
            this.f422471a.stopPreview();
            this.f422473c = false;
            Log.i(f422470q, "stopPreview costTime " + (System.currentTimeMillis() - jCurrentTimeMillis));
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            ie0.a.j(this.f422471a, "com/tencent/scanlib/camera/BaseScanCamera", "close", "()V", "android/hardware/Camera", "release", "()V");
            this.f422471a = null;
            Log.i(f422470q, "camera.close() costTime " + (System.currentTimeMillis() - jCurrentTimeMillis2));
        } else {
            Log.w(f422470q, "close(), camera == null");
        }
        this.f422480j = false;
        this.f422481k = -1;
        this.f422478h = false;
        this.f422485o = -1;
    }

    public final Point b(Point point) {
        Camera.Parameters parameters = this.f422471a.getParameters();
        String str = parameters.get("preview-size-values");
        if (str == null) {
            str = parameters.get("preview-size-value");
        }
        Point point2 = null;
        if (str != null) {
            ArrayList arrayList = new ArrayList(parameters.getSupportedPreviewSizes());
            Collections.sort(arrayList, new b(null));
            arrayList.remove(0);
            int i16 = point.x;
            float f16 = i16 / point.y;
            String.format("visible.x: %d, visible.y: %d, ratio: %f", Integer.valueOf(i16), Integer.valueOf(point.y), Float.valueOf(f16));
            Log.i(f422470q, String.format("SCREEN_PIXELS: %s", Integer.valueOf(point.x * point.y)));
            Iterator it = arrayList.iterator();
            float f17 = Float.POSITIVE_INFINITY;
            while (true) {
                if (it.hasNext()) {
                    Camera.Size size = (Camera.Size) it.next();
                    int i17 = size.width;
                    int i18 = size.height;
                    Log.i(f422470q, String.format("realWidth: %d, realHeight: %d", Integer.valueOf(i17), Integer.valueOf(i18)));
                    int iMin = !this.f422478h ? i17 : Math.min(i17, i18);
                    int iMax = !this.f422478h ? i18 : Math.max(i17, i18);
                    String.format("maybeFlippedWidth: %d, maybeFlippedHeight: %d", Integer.valueOf(iMin), Integer.valueOf(iMax));
                    if (iMin == point.x && iMax == point.y) {
                        Point point3 = new Point(i17, i18);
                        Log.i(f422470q, "Found preview size exactly matching screen size: " + point3);
                        point2 = point3;
                        break;
                    }
                    if (i17 * i18 >= 307200) {
                        float fAbs = Math.abs((iMin / iMax) - f16);
                        if (fAbs < f17) {
                            point2 = new Point(i17, i18);
                            f17 = fAbs;
                        }
                        Log.i(f422470q, String.format("diff:[%s] newdiff:[%s] w:[%s] h:[%s]", Float.valueOf(f17), Float.valueOf(fAbs), Integer.valueOf(i17), Integer.valueOf(i18)));
                    }
                } else {
                    if (point2 == null) {
                        Camera.Size previewSize = parameters.getPreviewSize();
                        point2 = new Point(previewSize.width, previewSize.height);
                        Log.i(f422470q, "No suitable preview sizes, using default: " + point2);
                    }
                    Log.i(f422470q, "Found best approximate preview size: " + point2);
                }
            }
        }
        return point2 == null ? new Point((point.x >> 3) << 3, (point.y >> 3) << 3) : point2;
    }

    public int c() {
        Camera camera = this.f422471a;
        if (camera == null || camera.getParameters() == null || this.f422471a.getParameters().getZoomRatios() == null || this.f422471a.getParameters().getZoomRatios().size() <= 0) {
            return 100;
        }
        return this.f422471a.getParameters().getZoomRatios().get(this.f422482l).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0015 A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:28:0x0004, B:30:0x0008, B:32:0x000e, B:34:0x0011, B:36:0x0015, B:38:0x001f, B:40:0x0023, B:42:0x0029), top: B:47:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x001f A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:28:0x0004, B:30:0x0008, B:32:0x000e, B:34:0x0011, B:36:0x0015, B:38:0x001f, B:40:0x0023, B:42:0x0029), top: B:47:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String d(boolean r4) {
        /*
            r3 = this;
            java.lang.String r0 = ""
            if (r4 != 0) goto L11
            java.lang.String r4 = r3.f422486p     // Catch: java.lang.Exception -> L30
            if (r4 == 0) goto L11
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Exception -> L30
            if (r4 != 0) goto L11
            java.lang.String r4 = r3.f422486p     // Catch: java.lang.Exception -> L30
            return r4
        L11:
            boolean r4 = r3.f422472b     // Catch: java.lang.Exception -> L30
            if (r4 != 0) goto L1f
            java.lang.String r4 = xc5.c.f422470q     // Catch: java.lang.Exception -> L30
            java.lang.String r1 = "getFocusMode camera not open, ignore"
            com.tencent.stubs.logger.Log.w(r4, r1)     // Catch: java.lang.Exception -> L30
            java.lang.String r4 = r3.f422486p     // Catch: java.lang.Exception -> L30
            return r4
        L1f:
            android.hardware.Camera r4 = r3.f422471a     // Catch: java.lang.Exception -> L30
            if (r4 == 0) goto L3a
            android.hardware.Camera$Parameters r4 = r4.getParameters()     // Catch: java.lang.Exception -> L30
            if (r4 == 0) goto L3a
            java.lang.String r4 = r4.getFocusMode()     // Catch: java.lang.Exception -> L30
            r3.f422486p = r4     // Catch: java.lang.Exception -> L30
            return r4
        L30:
            r4 = move-exception
            r3.f422486p = r0
            java.lang.String r1 = xc5.c.f422470q
            java.lang.String r2 = "getFocusMode exception"
            com.tencent.stubs.logger.Log.e(r1, r4, r2)
        L3a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: xc5.c.d(boolean):java.lang.String");
    }

    public final Point e(Point point) {
        float f16;
        float f17;
        int i16;
        if (this.f422478h) {
            Point point2 = this.f422475e;
            f16 = (point2.x * 1.0f) / point.y;
            f17 = point2.y * 1.0f;
            i16 = point.x;
        } else {
            Point point3 = this.f422475e;
            f16 = (point3.x * 1.0f) / point.x;
            f17 = point3.y * 1.0f;
            i16 = point.y;
        }
        this.f422477g = Math.max(f16, f17 / i16);
        float f18 = point.x;
        float f19 = this.f422477g;
        return new Point((int) (f18 * f19), (int) (point.y * f19));
    }

    public Point f(Point point) {
        Point point2 = this.f422476f;
        int i16 = point2.x;
        Point point3 = this.f422475e;
        int i17 = (i16 - point3.x) / 2;
        int i18 = (point2.y - point3.y) / 2;
        Point point4 = new Point(point.x + i17, point.y + i18);
        if (this.f422478h) {
            Point point5 = this.f422476f;
            int i19 = point5.y;
            Point point6 = this.f422475e;
            i17 = (i19 - point6.x) / 2;
            i18 = (point5.x - point6.y) / 2;
            point4 = new Point(point.y + i18, (this.f422475e.x - point.x) + i17);
        }
        String.format("dx %d, dy %d", Integer.valueOf(i17), Integer.valueOf(i18));
        float f16 = point4.x;
        float f17 = this.f422477g;
        Point point7 = new Point((int) (f16 / f17), (int) (point4.y / f17));
        Log.i(f422470q, "viewPoint " + point + ", previewPoint " + point4 + ", scanPoint " + point7);
        return point7;
    }

    public Rect g(Rect rect) {
        Rect rect2 = new Rect();
        Log.i(f422470q, String.format("visibleResolution:%s, previewResolution:%s", this.f422475e, this.f422476f));
        Point pointF = f(this.f422478h ? new Point(rect.right, rect.top) : new Point(rect.left, rect.top));
        Point pointF2 = f(this.f422478h ? new Point(rect.left, rect.bottom) : new Point(rect.right, rect.bottom));
        rect2.set(pointF.x, pointF.y, pointF2.x, pointF2.y);
        Log.i(f422470q, String.format("uiRect %s, scanRect %s", rect, rect2));
        return rect2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0083, code lost:
    
        if (r1 <= (r5.size() - 1)) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int h(java.util.List r5, int r6) {
        /*
            r4 = this;
            if (r5 == 0) goto L87
            int r0 = r5.size()
            if (r0 <= 0) goto L87
            java.lang.String r0 = xc5.c.f422470q
            int r1 = r5.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r5, r1}
            java.lang.String r2 = "zoomRatios: %s,size: %d"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            com.tencent.stubs.logger.Log.i(r0, r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            int r0 = java.util.Collections.binarySearch(r5, r0)
            java.lang.String r1 = xc5.c.f422470q
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "insert index: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            com.tencent.stubs.logger.Log.i(r1, r2)
            if (r0 < 0) goto L3e
            goto L88
        L3e:
            int r0 = r0 + 1
            int r0 = -r0
            int r1 = r0 + (-1)
            if (r0 < 0) goto L70
            int r2 = r5.size()
            int r2 = r2 + (-1)
            if (r0 > r2) goto L70
            if (r1 < 0) goto L70
            int r2 = r5.size()
            int r2 = r2 + (-1)
            if (r1 > r2) goto L70
            java.lang.Object r2 = r5.get(r0)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            int r2 = r2 - r6
            java.lang.Object r5 = r5.get(r1)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            int r6 = r6 - r5
            if (r2 <= r6) goto L88
            goto L85
        L70:
            if (r0 < 0) goto L7b
            int r6 = r5.size()
            int r6 = r6 + (-1)
            if (r0 > r6) goto L7b
            goto L88
        L7b:
            if (r1 < 0) goto L87
            int r5 = r5.size()
            int r5 = r5 + (-1)
            if (r1 > r5) goto L87
        L85:
            r0 = r1
            goto L88
        L87:
            r0 = 0
        L88:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: xc5.c.h(java.util.List, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(int r28) {
        /*
            Method dump skipped, instructions count: 970
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xc5.c.i(int):void");
    }

    public void j(String str) {
        Camera.Parameters parameters;
        List<String> supportedFocusModes;
        try {
            if (!this.f422472b) {
                Log.w(f422470q, "setFocusMode camera not open, ignore");
                return;
            }
            Camera camera = this.f422471a;
            if (camera == null || (supportedFocusModes = (parameters = camera.getParameters()).getSupportedFocusModes()) == null || !supportedFocusModes.contains(str)) {
                return;
            }
            parameters.setFocusMode(str);
            this.f422471a.setParameters(parameters);
            this.f422486p = str;
        } catch (Exception e16) {
            this.f422486p = "";
            Log.e(f422470q, e16, "setFocusMode exception");
        }
    }

    public void k() {
        try {
            Log.i(f422470q, "set scan focus");
            List<String> supportedFocusModes = this.f422471a.getParameters().getSupportedFocusModes();
            if (supportedFocusModes != null) {
                Log.i(f422470q, "supported focus modes size = " + supportedFocusModes.size());
                for (String str : supportedFocusModes) {
                    Log.i(f422470q, "supported focus modes : " + str);
                }
                if (supportedFocusModes.contains("continuous-video")) {
                    j("continuous-video");
                } else if (supportedFocusModes.contains("auto")) {
                    j("auto");
                }
            }
        } catch (Exception e16) {
            Log.e(f422470q, e16, "setScanFocus exception");
        }
    }

    public void l(Point point) {
        this.f422475e = new Point(point);
        Log.i(f422470q, "setVisibleSize: " + this.f422475e);
        try {
            Point pointB = b(this.f422475e);
            this.f422474d = pointB;
            this.f422476f = e(pointB);
        } catch (Exception e16) {
            Log.e(f422470q, e16, "setVisibleSize exception");
        }
    }

    public void m(SurfaceTexture surfaceTexture) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f422471a == null || this.f422473c) {
            return;
        }
        if (surfaceTexture != null) {
            this.f422471a.setPreviewTexture(surfaceTexture);
        }
        Point point = this.f422475e;
        if (point == null) {
            Log.w(f422470q, "startPreview visibleResolution null, and ignore");
            return;
        }
        if (this.f422474d == null) {
            Point pointB = b(point);
            this.f422474d = pointB;
            this.f422476f = e(pointB);
        }
        try {
            Camera.Parameters parameters = this.f422471a.getParameters();
            Point point2 = this.f422474d;
            parameters.setPreviewSize(point2.x, point2.y);
            this.f422471a.setParameters(parameters);
        } catch (Exception e16) {
            Log.e(f422470q, e16, "startPreview-setPreviewSize exception");
        }
        ie0.a.j(this.f422471a, "com/tencent/scanlib/camera/BaseScanCamera", "startPreview", "(Landroid/graphics/SurfaceTexture;)V", "android/hardware/Camera", "startPreview", "()V");
        this.f422473c = true;
        String.format("startPreview done costTime=[%s]", Integer.valueOf((int) (System.currentTimeMillis() - jCurrentTimeMillis)));
    }

    public void n(Camera.PreviewCallback previewCallback) {
        Camera camera = this.f422471a;
        if (camera != null) {
            try {
                camera.setOneShotPreviewCallback(previewCallback);
            } catch (RuntimeException e16) {
                Log.e(f422470q, e16, "takeOneShot exception");
            }
        }
    }

    public void o(int i16) {
        if (this.f422471a == null || !this.f422473c) {
            return;
        }
        try {
            Camera.Parameters parameters = this.f422471a.getParameters();
            List<Integer> zoomRatios = parameters.getZoomRatios();
            if (zoomRatios != null && zoomRatios.size() > 0) {
                Log.i(f422470q, String.format("zoom action:%d,beforeZoom:%d", Integer.valueOf(i16), Integer.valueOf(parameters.getZoom())));
                if (i16 == 0) {
                    this.f422482l = 0;
                } else if (i16 == 1) {
                    this.f422482l = this.f422483m;
                } else if (i16 == 2) {
                    int i17 = this.f422482l;
                    int i18 = this.f422484n;
                    if (i17 < i18) {
                        int i19 = i17 + 1;
                        this.f422482l = i19;
                        if (i19 <= i18) {
                            i18 = i19;
                        }
                        this.f422482l = i18;
                    }
                } else if (i16 == 3) {
                    int i26 = this.f422482l;
                    int i27 = this.f422483m;
                    if (i26 > i27) {
                        int i28 = i26 - 1;
                        this.f422482l = i28;
                        if (i28 >= i27) {
                            i27 = i28;
                        }
                        this.f422482l = i27;
                    }
                } else if (i16 == 4) {
                    this.f422482l = this.f422484n;
                } else if (i16 == 5) {
                    int i29 = this.f422482l;
                    int i36 = this.f422483m;
                    if (i29 != i36) {
                        this.f422482l = i36;
                    } else {
                        this.f422482l = this.f422484n;
                    }
                }
                parameters.setZoom(this.f422482l);
                this.f422471a.setParameters(parameters);
                Log.i(f422470q, String.format("zoom action:%d,afterZoom:%d", Integer.valueOf(i16), Integer.valueOf(parameters.getZoom())));
            }
        } catch (Exception e16) {
            Log.e(f422470q, "zoom action exception:" + e16.getMessage());
        }
    }

    public void p(int i16) {
        int iH;
        if (this.f422471a == null || !this.f422473c || i16 <= 0) {
            return;
        }
        try {
            Camera.Parameters parameters = this.f422471a.getParameters();
            List<Integer> zoomRatios = parameters.getZoomRatios();
            if (zoomRatios != null && zoomRatios.size() > 0) {
                String.format("zoom to ratio:%d", Integer.valueOf(i16));
                if (i16 >= zoomRatios.get(this.f422483m).intValue() && i16 <= zoomRatios.get(this.f422484n).intValue()) {
                    iH = h(zoomRatios, i16);
                } else if (i16 < zoomRatios.get(this.f422483m).intValue()) {
                    iH = this.f422483m;
                } else {
                    Log.i(f422470q, "exceed max zoom");
                    int i17 = this.f422482l;
                    int i18 = this.f422484n;
                    iH = i17 + ((i18 - i17) / 5);
                    if (iH > i18) {
                        iH = i18;
                    }
                }
                Log.i(f422470q, String.format("zoom:%d,ratio:%d", Integer.valueOf(iH), zoomRatios.get(iH)));
                this.f422482l = iH;
                parameters.setZoom(iH);
                this.f422471a.setParameters(parameters);
            }
        } catch (Exception e16) {
            Log.e(f422470q, "zoom scale exception:" + e16.getMessage());
        }
    }
}
