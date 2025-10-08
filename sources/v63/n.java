package v63;

import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.PermissionShowDlgEvent;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import tw4.e1;
import vn.d1;
import vn.v1;

/* loaded from: classes13.dex */
public class n implements SensorEventListener {
    public static boolean R = true;

    /* renamed from: J, reason: collision with root package name */
    public final VideoTransPara f379405J;

    /* renamed from: n, reason: collision with root package name */
    public vn.h f379413n;

    /* renamed from: o, reason: collision with root package name */
    public SensorManager f379414o;

    /* renamed from: p, reason: collision with root package name */
    public Sensor f379415p;

    /* renamed from: x, reason: collision with root package name */
    public byte[] f379423x;

    /* renamed from: d, reason: collision with root package name */
    public int f379406d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f379407e = -1;

    /* renamed from: g, reason: collision with root package name */
    public boolean f379409g = false;

    /* renamed from: h, reason: collision with root package name */
    public d1 f379410h = null;

    /* renamed from: i, reason: collision with root package name */
    public boolean f379411i = false;

    /* renamed from: m, reason: collision with root package name */
    public int f379412m = 0;

    /* renamed from: q, reason: collision with root package name */
    public float f379416q = 0.0f;

    /* renamed from: r, reason: collision with root package name */
    public float f379417r = 0.0f;

    /* renamed from: s, reason: collision with root package name */
    public float f379418s = 0.0f;

    /* renamed from: t, reason: collision with root package name */
    public Context f379419t = null;

    /* renamed from: u, reason: collision with root package name */
    public Point f379420u = null;

    /* renamed from: v, reason: collision with root package name */
    public Point f379421v = null;

    /* renamed from: w, reason: collision with root package name */
    public Point f379422w = null;

    /* renamed from: y, reason: collision with root package name */
    public boolean f379424y = false;

    /* renamed from: z, reason: collision with root package name */
    public qi1.a f379425z = new qi1.a();
    public final List A = new ArrayList();
    public boolean B = false;
    public l C = l.Preview;
    public final c D = new c("prevcameraCallback");
    public final c E = new c("cameraCallback");
    public final c F = new c("cameraPreviewCallback");
    public final c G = new c("cameraCropCallback");
    public final c H = new c("mirrorCameraCallback");
    public final c I = new c("finishCallbackTimeCallback");
    public volatile byte[] K = null;
    public volatile boolean L = false;
    public boolean M = false;
    public final Camera.AutoFocusCallback N = new k(this);
    public final m P = new m(this, Looper.getMainLooper());
    public boolean Q = true;

    /* renamed from: f, reason: collision with root package name */
    public final g0 f379408f = g0.a();

    public n(VideoTransPara videoTransPara, int i16) {
        this.f379405J = videoTransPara;
    }

    public static boolean a(n nVar, byte[] bArr) {
        nVar.getClass();
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        List list = nVar.A;
        boolean zA = false;
        if (list != null) {
            ArrayList arrayList = (ArrayList) list;
            if (arrayList.size() != 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    zA |= ((o) it.next()).a(bArr);
                }
            }
        }
        return zA;
    }

    public final void b() {
        try {
            SensorManager sensorManager = this.f379414o;
            if (sensorManager != null && this.f379415p != null) {
                sensorManager.unregisterListener(this);
            }
            m2.j("MicroMsg.MMSightCamera", this.D.c(), null);
            m2.j("MicroMsg.MMSightCamera", this.E.c(), null);
            m2.j("MicroMsg.MMSightCamera", this.F.c(), null);
            m2.j("MicroMsg.MMSightCamera", this.G.c(), null);
            m2.j("MicroMsg.MMSightCamera", this.H.c(), null);
            m2.j("MicroMsg.MMSightCamera", this.I.c(), null);
            if (this.f379410h != null) {
                boolean z16 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                m2.j("MicroMsg.MMSightCamera", "release camera beg, %s", Looper.myLooper());
                this.P.removeCallbacksAndMessages(null);
                this.P.f379399a = true;
                this.f379410h.g(null);
                this.f379410h.l();
                this.f379410h.d();
                this.f379410h = null;
                this.f379411i = false;
                m2.j("MicroMsg.MMSightCamera", "release camera end, use %dms, %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Looper.myLooper());
            }
            this.f379416q = 0.0f;
            this.f379417r = 0.0f;
            this.f379418s = 0.0f;
            R = true;
            this.f379419t = null;
            this.M = false;
            this.f379421v = null;
            this.f379422w = null;
            this.K = null;
            this.B = false;
        } catch (Exception e16) {
            m2.n("MicroMsg.MMSightCamera", e16, "cameraRelease error", new Object[0]);
        }
    }

    public int c() {
        vn.h hVar = this.f379413n;
        if (hVar == null || !this.f379411i) {
            return -1;
        }
        return hVar.f384826b;
    }

    public int d() {
        vn.h hVar;
        if (this.f379410h != null && (hVar = this.f379413n) != null) {
            try {
                if (this.f379424y && this.f379423x != null) {
                    int i16 = hVar.f384826b;
                    if (i16 != 0 && i16 != 180) {
                        return this.f379421v.x;
                    }
                    return this.f379421v.y;
                }
                Point point = this.f379422w;
                if (point == null) {
                    int i17 = hVar.f384826b;
                    g0 g0Var = this.f379408f;
                    return (i17 == 0 || i17 == 180) ? g0Var.f379379b : g0Var.f379380c;
                }
                int i18 = hVar.f384826b;
                if (i18 != 0 && i18 != 180) {
                    return point.x;
                }
                return point.y;
            } catch (Exception e16) {
                m2.e("MicroMsg.MMSightCamera", "getPreviewHeight: %s", e16.getMessage());
            }
        }
        return 0;
    }

    public int e() {
        vn.h hVar;
        if (this.f379410h != null && (hVar = this.f379413n) != null) {
            try {
                if (this.f379424y && this.f379423x != null) {
                    int i16 = hVar.f384826b;
                    if (i16 != 0 && i16 != 180) {
                        return this.f379421v.y;
                    }
                    return this.f379421v.x;
                }
                Point point = this.f379422w;
                if (point == null) {
                    int i17 = hVar.f384826b;
                    g0 g0Var = this.f379408f;
                    return (i17 == 0 || i17 == 180) ? g0Var.f379380c : g0Var.f379379b;
                }
                int i18 = hVar.f384826b;
                if (i18 != 0 && i18 != 180) {
                    return point.y;
                }
                return point.x;
            } catch (Exception e16) {
                m2.e("MicroMsg.MMSightCamera", "getPreviewWidth: %s", e16.getMessage());
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean f(android.content.Context r20, boolean r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v63.n.f(android.content.Context, boolean):boolean");
    }

    public boolean g(d1 d1Var) {
        if (d1Var == null) {
            return false;
        }
        try {
            Camera.Parameters parametersC = d1Var.c();
            List<String> supportedFocusModes = parametersC.getSupportedFocusModes();
            if (supportedFocusModes != null && supportedFocusModes.contains("continuous-picture")) {
                m2.j("MicroMsg.MMSightCameraSetting", "support continuous picture", null);
                parametersC.setFocusMode("continuous-picture");
            } else if (supportedFocusModes != null && supportedFocusModes.contains("continuous-video")) {
                m2.j("MicroMsg.MMSightCameraSetting", "support continuous video", null);
                parametersC.setFocusMode("continuous-video");
            } else if (supportedFocusModes == null || !supportedFocusModes.contains("auto")) {
                m2.j("MicroMsg.MMSightCameraSetting", "not support continuous video or auto focus", null);
            } else {
                m2.j("MicroMsg.MMSightCameraSetting", "support auto focus", null);
                parametersC.setFocusMode("auto");
            }
            d1Var.f(parametersC);
            return true;
        } catch (Exception e16) {
            m2.j("MicroMsg.MMSightCameraSetting", "setFocusMode Exception, %s, %s", Looper.myLooper(), e16.getMessage());
            return false;
        }
    }

    public boolean h(d1 d1Var) {
        if (d1Var == null) {
            return false;
        }
        try {
            m2.j("MicroMsg.MMSightCameraSetting", "safeSetMetering", null);
            Camera.Parameters parametersC = d1Var.c();
            if (parametersC.getMaxNumMeteringAreas() > 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Camera.Area(new Rect(-1000, -1000, 1000, 1000), 600));
                parametersC.setMeteringAreas(arrayList);
            }
            d1Var.f(parametersC);
            return true;
        } catch (Exception e16) {
            m2.j("MicroMsg.MMSightCameraSetting", "safeSetMetering Exception, %s, %s", Looper.myLooper(), e16.getMessage());
            return false;
        }
    }

    public boolean i(d1 d1Var) {
        if (d1Var == null) {
            return false;
        }
        try {
            m2.j("MicroMsg.MMSightCameraSetting", "safeSetPreviewFormat", null);
            Camera.Parameters parametersC = d1Var.c();
            List<Integer> supportedPreviewFormats = parametersC.getSupportedPreviewFormats();
            if (supportedPreviewFormats == null || !supportedPreviewFormats.contains(17)) {
                m2.e("MicroMsg.MMSightCameraSetting", "not support YCbCr_420_SP", null);
            }
            parametersC.setPreviewFormat(17);
            d1Var.f(parametersC);
            return true;
        } catch (Exception e16) {
            m2.j("MicroMsg.MMSightCameraSetting", "setPreviewFormat Exception, %s, %s", Looper.myLooper(), e16.getMessage());
            return false;
        }
    }

    public boolean j(d1 d1Var, boolean z16) {
        if (d1Var == null) {
            return false;
        }
        try {
            Camera.Parameters parametersC = d1Var.c();
            if (z16) {
                s(parametersC);
            } else {
                r(parametersC);
            }
            m2.j("MicroMsg.MMSightCameraSetting", "use fix mode %B, supported preview frame rates %s", Boolean.valueOf(z16), parametersC.getSupportedPreviewFrameRates());
            d1Var.f(parametersC);
            return true;
        } catch (Exception e16) {
            m2.j("MicroMsg.MMSightCameraSetting", "setPreviewFrameRate Exception, %s, %s", Looper.myLooper(), e16.getMessage());
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:220:0x03e1 A[Catch: Exception -> 0x043e, TryCatch #0 {Exception -> 0x043e, blocks: (B:5:0x000e, B:7:0x001c, B:11:0x004c, B:17:0x0058, B:22:0x0063, B:28:0x0073, B:46:0x00a7, B:55:0x00d7, B:57:0x00de, B:59:0x00ec, B:65:0x0104, B:70:0x0113, B:72:0x0119, B:83:0x013e, B:85:0x0151, B:87:0x0158, B:89:0x0162, B:99:0x0187, B:121:0x0268, B:123:0x026e, B:129:0x0282, B:131:0x0288, B:133:0x028c, B:135:0x0291, B:137:0x0295, B:140:0x029c, B:142:0x02a3, B:144:0x02a8, B:146:0x02b0, B:148:0x02b5, B:147:0x02b3, B:143:0x02a6, B:139:0x0299, B:134:0x028f, B:150:0x02c2, B:152:0x02c6, B:154:0x02cb, B:156:0x02d0, B:158:0x02d5, B:160:0x02de, B:162:0x02e3, B:164:0x02eb, B:166:0x02f0, B:165:0x02ee, B:161:0x02e1, B:157:0x02d3, B:153:0x02c9, B:168:0x02fd, B:170:0x0303, B:172:0x0307, B:174:0x030c, B:176:0x0310, B:179:0x0317, B:181:0x031e, B:183:0x0323, B:185:0x032b, B:187:0x0330, B:186:0x032e, B:182:0x0321, B:178:0x0314, B:173:0x030a, B:189:0x033c, B:191:0x0340, B:193:0x0345, B:195:0x034a, B:197:0x034f, B:199:0x0358, B:201:0x035d, B:203:0x0365, B:205:0x036a, B:204:0x0368, B:200:0x035b, B:196:0x034d, B:192:0x0343, B:206:0x0373, B:209:0x0382, B:211:0x0389, B:216:0x0396, B:218:0x03a8, B:238:0x041e, B:219:0x03db, B:220:0x03e1, B:222:0x03e9, B:224:0x03f0, B:229:0x03fd, B:231:0x0401, B:233:0x0405, B:235:0x040b, B:237:0x041c, B:91:0x0168, B:96:0x0173, B:97:0x017a, B:98:0x0183, B:100:0x01a9, B:102:0x01af, B:105:0x01b7, B:110:0x01c4, B:112:0x01da, B:114:0x01e1, B:115:0x0216, B:117:0x022c, B:119:0x0233, B:74:0x011f, B:75:0x0127, B:77:0x012d, B:81:0x0136, B:48:0x00ab, B:54:0x00d1, B:30:0x007a, B:36:0x008a, B:37:0x008f, B:43:0x009f, B:8:0x0030), top: B:244:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean k(vn.d1 r24, boolean r25, int r26) {
        /*
            Method dump skipped, instructions count: 1107
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v63.n.k(vn.d1, boolean, int):boolean");
    }

    public void l() {
        d1 d1Var = this.f379410h;
        if (d1Var != null) {
            try {
                Camera.Parameters parametersC = d1Var.c();
                m2.j("MicroMsg.MMSightCamera", "setPreviewCallbackImpl", null);
                g0 g0Var = this.f379408f;
                int bitsPerPixel = ((g0Var.f379380c * g0Var.f379379b) * ImageFormat.getBitsPerPixel(parametersC.getPreviewFormat())) / 8;
                for (int i16 = 0; i16 < 5; i16++) {
                    this.f379410h.a(w63.x.f389385d.m(Integer.valueOf(bitsPerPixel)));
                }
                this.D.d();
                this.E.d();
                this.F.d();
                this.G.d();
                this.H.d();
                this.I.d();
                this.f379425z = new qi1.a();
                this.f379410h.h(new j(this));
            } catch (Exception e16) {
                m2.e("MicroMsg.MMSightCamera", "setPreviewCallbackImpl error: %s", e16.getMessage());
            }
        }
    }

    public void m(l lVar) {
        this.C = lVar;
        if (lVar == l.Stoping) {
            b bVarB = b.b();
            String strB = this.E.b();
            String strB2 = this.D.b();
            qi1.a aVar = this.f379425z;
            int i16 = aVar.f337240b;
            int i17 = i16 == 0 ? 0 : aVar.f337239a / i16;
            bVarB.getClass();
            bVarB.f379339s = (int) (x8.A1(strB) * 10.0d);
            bVarB.f379340t = (int) (x8.A1(strB2) * 10.0d);
            bVarB.B = i17;
        }
    }

    public final void n() {
        if (true == this.M || this.f379419t == null) {
            return;
        }
        if (!Build.MANUFACTURER.equalsIgnoreCase("meizu") || yn.e.d()) {
            PermissionShowDlgEvent permissionShowDlgEvent = new PermissionShowDlgEvent();
            permissionShowDlgEvent.f51962g.f213302a = 2;
            permissionShowDlgEvent.e();
            permissionShowDlgEvent.f51963h.getClass();
            com.tencent.mm.ui.widget.dialog.g0 g0VarI = e1.i(this.f379419t, R.string.j4f, R.string.f46545yv);
            if (g0VarI != null) {
                g0VarI.setCancelable(false);
                g0VarI.setCanceledOnTouchOutside(false);
                g0VarI.show();
                this.M = true;
            }
        }
    }

    public int o(SurfaceTexture surfaceTexture, boolean z16, int i16) {
        SensorManager sensorManager;
        Sensor sensor;
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.B = false;
        m2.j("MicroMsg.MMSightCamera", "start preview, previewing %B, %s %s autoConfig %s", Boolean.valueOf(this.f379411i), Looper.myLooper(), surfaceTexture, Boolean.valueOf(z16));
        if (this.f379411i) {
            return 0;
        }
        if (surfaceTexture == null) {
            return 0 - eo.k.a();
        }
        m2.j("MicroMsg.MMSightCamera", "this texture %s", surfaceTexture);
        try {
            k(this.f379410h, z16, i16);
            SightParams sightParams = w63.y.f389387b.f389388a;
            Integer numValueOf = sightParams != null ? Integer.valueOf(sightParams.f140027t) : 0;
            Object[] objArr = new Object[6];
            objArr[0] = numValueOf;
            vn.e eVar = v1.f384934b;
            objArr[1] = eVar.f384790w == 1 ? "Range" : eVar.f384789v == 1 ? "Fix" : "Error";
            objArr[2] = Boolean.valueOf(eVar.f384791x == 1);
            objArr[3] = Boolean.valueOf(eVar.f384792y == 1);
            objArr[4] = Boolean.valueOf(eVar.f384793z == 1);
            objArr[5] = Boolean.valueOf(eVar.A == 1);
            m2.j("MicroMsg.MMSightCamera", "startPreview Texture:: sightTest %s, config list: setFPS[%s], setYUV420SP[%B], useMetering[%B], useContinueFocus[%B] mUseContinueVideoFocusMode[%B]", objArr);
            if (eVar.f384790w == 1 && (numValueOf.intValue() == 0 || numValueOf.intValue() == 1)) {
                j(this.f379410h, false);
            } else if (eVar.f384789v == 1 && (numValueOf.intValue() == 0 || numValueOf.intValue() == 5)) {
                j(this.f379410h, true);
            }
            if (eVar.f384791x == 1 && (numValueOf.intValue() == 0 || numValueOf.intValue() == 2)) {
                i(this.f379410h);
            }
            int i17 = v1.f384941i.f384807i;
            if (i17 != -1 && i17 == 1 && eo.h.b(14)) {
                h(this.f379410h);
            }
            if (eVar.f384793z == 1 && (numValueOf.intValue() == 0 || numValueOf.intValue() == 4)) {
                g(this.f379410h);
            }
            if (eVar.A == 1 && numValueOf.intValue() != 0) {
                numValueOf.intValue();
            }
            d1 d1Var = this.f379410h;
            try {
                Camera.Parameters parametersC = d1Var.c();
                if (parametersC.isZoomSupported()) {
                    parametersC.setZoom(0);
                }
                d1Var.f(parametersC);
            } catch (Exception e16) {
                m2.e("MicroMsg.MMSightCamera", "safeResetZoom error: %s", e16.getMessage());
            }
            l();
            this.f379410h.i(surfaceTexture);
            this.f379410h.k();
            if (!w.f379439d.f379376h) {
                this.f379414o.registerListener(this, this.f379415p, 2);
            } else if (v1.f384934b.f384793z == 0 && (sensorManager = this.f379414o) != null && (sensor = this.f379415p) != null) {
                sensorManager.registerListener(this, sensor, 2);
            }
            this.f379411i = true;
            m2.j("MicroMsg.MMSightCamera", "start preview end, use %dms %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Looper.myLooper());
            return 0;
        } catch (Exception e17) {
            m2.e("MicroMsg.MMSightCamera", "start preview FAILED, %s, %s", Looper.myLooper(), e17.getMessage());
            return 0 - eo.k.a();
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i16) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f16 = fArr[0];
        float f17 = fArr[1];
        float f18 = fArr[2];
        if (Math.abs(this.f379416q - f16) > 5.0f || Math.abs(this.f379417r - f17) > 5.0f || Math.abs(this.f379418s - f18) > 5.0f) {
            m2.j("MicroMsg.MMSightCamera", "match accel limit %f, try auto focus x %s y %s z %s", Float.valueOf(5.0f), Float.valueOf(f16), Float.valueOf(f17), Float.valueOf(f18));
            this.P.c(this.f379410h);
            this.f379416q = f16;
            this.f379417r = f17;
            this.f379418s = f18;
        }
    }

    public boolean p(Context context, SurfaceTexture surfaceTexture, boolean z16) throws Throwable {
        m2.j("MicroMsg.MMSightCamera", "switch camera, current useBack: %s", Boolean.valueOf(this.Q));
        try {
            b();
            f(context, !this.Q);
            o(surfaceTexture, z16, 0);
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.MMSightCamera", "switchCamera error: %s", e16);
            return false;
        }
    }

    public void q(boolean z16, boolean z17, int i16) {
        int i17;
        if (this.f379410h == null || !this.f379411i) {
            return;
        }
        try {
            try {
            } catch (Exception e16) {
                m2.e("MicroMsg.MMSightCamera", "triggerSmallZoom error: %s", e16.getMessage());
            }
            if (this.f379409g) {
                return;
            }
            Camera.Parameters parametersC = this.f379410h.c();
            if (parametersC.isZoomSupported()) {
                this.f379409g = true;
                int zoom = parametersC.getZoom();
                int maxZoom = parametersC.getMaxZoom();
                if (z17) {
                    i17 = this.f379407e;
                    if (i17 <= 0) {
                        m2.e("MicroMsg.MMSightCamera", "scroll zoom error, scrollSmallZoomStep: %s", Integer.valueOf(i17));
                        return;
                    }
                } else {
                    if (this.f379406d <= 0) {
                        int iRound = Math.round(maxZoom / 15.0f);
                        this.f379406d = iRound;
                        if (iRound > 5) {
                            this.f379406d = 5;
                        }
                    }
                    i17 = this.f379406d;
                }
                if (i16 >= 1) {
                    i17 *= i16;
                }
                if (z16) {
                    if (zoom >= maxZoom) {
                        return;
                    }
                    int i18 = zoom + i17;
                    if (i18 < maxZoom) {
                        maxZoom = i18;
                    }
                } else {
                    if (zoom == 0) {
                        return;
                    }
                    maxZoom = zoom - i17;
                    if (maxZoom <= 0) {
                        maxZoom = 0;
                    }
                }
                parametersC.setZoom(maxZoom);
                this.f379410h.f(parametersC);
            }
        } finally {
            this.f379409g = false;
        }
    }

    public final void r(Camera.Parameters parameters) {
        if (v1.f384934b.f384787t > 0) {
            m2.j("MicroMsg.MMSightCameraSetting", "set frame rate > 0, do not try set preview fps range", null);
            return;
        }
        List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
        if (supportedPreviewFpsRange == null || supportedPreviewFpsRange.size() == 0) {
            return;
        }
        int size = supportedPreviewFpsRange.size();
        int i16 = Integer.MIN_VALUE;
        int i17 = Integer.MIN_VALUE;
        boolean z16 = false;
        for (int i18 = 0; i18 < size; i18++) {
            int[] iArr = supportedPreviewFpsRange.get(i18);
            if (iArr != null && iArr.length > 1) {
                int i19 = iArr[0];
                int i26 = iArr[1];
                m2.j("MicroMsg.MMSightCamera", "dkfps %d:[%d %d]", Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(i26));
                if (i19 >= 0 && i26 >= i19) {
                    if (i26 >= i17 && !z16) {
                        i17 = i26;
                        i16 = i19;
                    }
                    if (i26 >= 30000) {
                        z16 = true;
                    }
                }
            }
        }
        m2.j("MicroMsg.MMSightCameraSetting", "dkfps get fit  [%d %d], max target fps %d", Integer.valueOf(i16), Integer.valueOf(i17), 30);
        if (i16 == Integer.MAX_VALUE || i17 == Integer.MAX_VALUE) {
            return;
        }
        try {
            parameters.setPreviewFpsRange(i16, i17);
            m2.j("MicroMsg.MMSightCameraSetting", "set fps range %d %d", Integer.valueOf(i16), Integer.valueOf(i17));
        } catch (Exception e16) {
            m2.j("MicroMsg.MMSightCameraSetting", "trySetPreviewFpsRangeParameters Exception, %s, %s", Looper.myLooper(), e16.getMessage());
        }
    }

    public final void s(Camera.Parameters parameters) {
        if (v1.f384934b.f384787t > 0) {
            m2.j("MicroMsg.MMSightCameraSetting", "set frame rate > 0, do not try set preview frame rate", null);
            return;
        }
        if (parameters == null) {
            m2.e("MicroMsg.MMSightCamera", "trySetPreviewFrameRateParameters error, p is null!", null);
            return;
        }
        try {
            List<Integer> supportedPreviewFrameRates = parameters.getSupportedPreviewFrameRates();
            if (supportedPreviewFrameRates == null || supportedPreviewFrameRates.size() <= 0) {
                return;
            }
            int iMin = Math.min(30, ((Integer) Collections.max(supportedPreviewFrameRates)).intValue());
            parameters.setPreviewFrameRate(iMin);
            m2.j("MicroMsg.MMSightCameraSetting", "set preview frame rate %d", Integer.valueOf(iMin));
        } catch (Exception e16) {
            m2.j("MicroMsg.MMSightCameraSetting", "trySetPreviewFrameRateParameters Exception, %s, %s", Looper.myLooper(), e16.getMessage());
        }
    }
}
