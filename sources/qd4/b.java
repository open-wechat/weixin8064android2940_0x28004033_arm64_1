package qd4;

import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.view.SurfaceHolder;
import android.view.WindowManager;
import com.tencent.mm.autogen.events.PermissionShowDlgEvent;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.r;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.video.ObservableSurfaceView;
import com.tencent.mm.plugin.video.ObservableTextureView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wxmm.v2helper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import pd4.d;
import pd4.e;
import vn.d1;
import vn.q1;
import vn.v1;
import yc4.v;

/* loaded from: classes13.dex */
public abstract class b implements xa4.a, xa4.b, pd4.b {

    /* renamed from: J */
    public static final Pattern f335672J = Pattern.compile(",");
    public int A;
    public int B;
    public pd4.c G;
    public int H;

    /* renamed from: g */
    public d1 f335676g;

    /* renamed from: h */
    public Camera.Parameters f335677h;

    /* renamed from: i */
    public q1 f335678i;

    /* renamed from: m */
    public int f335679m;

    /* renamed from: q */
    public ObservableTextureView f335683q;

    /* renamed from: r */
    public SurfaceTexture f335684r;

    /* renamed from: u */
    public d f335687u;

    /* renamed from: y */
    public List f335691y;

    /* renamed from: z */
    public int f335692z;

    /* renamed from: d */
    public boolean f335673d = false;

    /* renamed from: e */
    public boolean f335674e = false;

    /* renamed from: f */
    public int f335675f = 0;

    /* renamed from: n */
    public boolean f335680n = false;

    /* renamed from: o */
    public boolean f335681o = false;

    /* renamed from: p */
    public ObservableSurfaceView f335682p = null;

    /* renamed from: s */
    public boolean f335685s = false;

    /* renamed from: t */
    public int f335686t = -1;

    /* renamed from: v */
    public boolean f335688v = false;

    /* renamed from: w */
    public boolean f335689w = false;

    /* renamed from: x */
    public byte[] f335690x = null;
    public int C = 0;
    public int D = 0;
    public boolean E = false;
    public byte[] F = null;
    public final Camera.PreviewCallback I = new a(this);

    public b(int i16, int i17) {
        this.f335692z = i16;
        this.A = i17;
        e.b(a3.f181960a.getApplicationContext());
    }

    public static q1 b(d1 d1Var, int i16, int i17) {
        Camera.Parameters parametersC = d1Var.c();
        Point point = new Point(i16, i17);
        String str = parametersC.get("preview-size-values");
        if (str == null) {
            str = parametersC.get("preview-size-value");
        }
        Point point2 = null;
        if (str != null) {
            m2.j("MicroMsg.Voip.CaptureRender", "preview-size-values parameter: ".concat(str), null);
            String[] strArrSplit = f335672J.split(str);
            int length = strArrSplit.length;
            int i18 = Integer.MAX_VALUE;
            int i19 = 0;
            int i26 = 0;
            int i27 = 0;
            while (true) {
                if (i19 >= length) {
                    break;
                }
                String strTrim = strArrSplit[i19].trim();
                int iIndexOf = strTrim.indexOf(120);
                if (iIndexOf < 0) {
                    m2.s("MicroMsg.Voip.CaptureRender", "Bad preview-size: ".concat(strTrim), null);
                } else {
                    try {
                        int iO = x8.O(strTrim.substring(0, iIndexOf), 0);
                        int iO2 = x8.O(strTrim.substring(iIndexOf + 1), 0);
                        int iAbs = Math.abs(iO - point.x) + Math.abs(iO2 - point.y);
                        if (iAbs == 0) {
                            i27 = iO2;
                            i26 = iO;
                            break;
                        }
                        if (iAbs < i18 && iO != iO2) {
                            i27 = iO2;
                            i18 = iAbs;
                            i26 = iO;
                        }
                    } catch (NumberFormatException unused) {
                        m2.s("MicroMsg.Voip.CaptureRender", "Bad preview-size: ".concat(strTrim), null);
                    }
                }
                i19++;
            }
            if (i26 > 0 && i27 > 0) {
                point2 = new Point(i26, i27);
            }
        }
        if (point2 == null) {
            point2 = new Point((point.x >> 3) << 3, (point.y >> 3) << 3);
        }
        return new q1(point2.x, point2.y);
    }

    public void a() throws IOException {
        if (e.f326674a.f335694b < 2) {
            m2.e("MicroMsg.Voip.CaptureRender", "ExchangeCapture...gCameraNum= " + e.f326674a.f335694b, null);
            return;
        }
        m2.j("MicroMsg.Voip.CaptureRender", "ExchangeCapture start, gCameraNum= " + e.f326674a.f335694b, null);
        i();
        l();
        e(this.f335687u, !this.f335673d);
        h();
        if (this instanceof r) {
            return;
        }
        v.fa().J(this.f335675f);
    }

    /* JADX WARN: Removed duplicated region for block: B:307:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x01ac A[Catch: Exception -> 0x01f9, TryCatch #14 {Exception -> 0x01f9, blocks: (B:335:0x0191, B:337:0x019b, B:339:0x01a1, B:340:0x01a6, B:342:0x01ac, B:344:0x01b8, B:345:0x01bc, B:346:0x01bf, B:348:0x01c9, B:350:0x01cf, B:351:0x01d3, B:353:0x01d9), top: B:530:0x0191 }] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x01d9 A[Catch: Exception -> 0x01f9, LOOP:2: B:351:0x01d3->B:353:0x01d9, LOOP_END, TRY_LEAVE, TryCatch #14 {Exception -> 0x01f9, blocks: (B:335:0x0191, B:337:0x019b, B:339:0x01a1, B:340:0x01a6, B:342:0x01ac, B:344:0x01b8, B:345:0x01bc, B:346:0x01bf, B:348:0x01c9, B:350:0x01cf, B:351:0x01d3, B:353:0x01d9), top: B:530:0x0191 }] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0536 A[Catch: Exception -> 0x0596, TRY_LEAVE, TryCatch #6 {Exception -> 0x0596, blocks: (B:475:0x0528, B:477:0x0536), top: B:514:0x0528 }] */
    /* JADX WARN: Removed duplicated region for block: B:480:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x00c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int c(boolean r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 1538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qd4.b.c(boolean, int, int):int");
    }

    @Override // pd4.b
    public void d(int i16) {
        this.H = i16;
        this.f335687u.d(i16);
    }

    public int e(d dVar, boolean z16) {
        int iC;
        c cVar = e.f326674a;
        if (cVar.f335694b <= 0) {
            this.f335675f = 1;
            return -1;
        }
        if (z16) {
            if (!cVar.f335695c) {
                z16 = false;
            }
        } else if (!cVar.f335696d) {
            z16 = true;
        }
        this.f335687u = dVar;
        if (c(z16, this.f335692z, this.A) <= 0 && (iC = c(z16, this.f335692z, this.A)) <= 0) {
            this.f335675f = 1;
            return iC;
        }
        g();
        this.f335675f = 0;
        return 1;
    }

    public final void f(d1 d1Var) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(this.f335673d ? e.f326675b : e.f326676c, cameraInfo);
        int rotation = ((WindowManager) a3.f181960a.getSystemService("window")).getDefaultDisplay().getRotation();
        int i16 = 0;
        if (rotation != 0) {
            if (rotation == 1) {
                i16 = 90;
            } else if (rotation == 2) {
                i16 = 180;
            } else if (rotation == 3) {
                i16 = 270;
            }
        }
        int i17 = this.f335673d ? (360 - ((cameraInfo.orientation + i16) % v2helper.VOIP_ENC_HEIGHT_LV1)) % v2helper.VOIP_ENC_HEIGHT_LV1 : ((cameraInfo.orientation - i16) + v2helper.VOIP_ENC_HEIGHT_LV1) % v2helper.VOIP_ENC_HEIGHT_LV1;
        d1Var.e(i17);
        this.B = i17;
    }

    public void g() {
        int i16;
        int i17;
        try {
            d1 d1Var = this.f335676g;
            if (d1Var == null || !this.f335680n) {
                return;
            }
            q1 q1Var = this.f335678i;
            Camera.PreviewCallback previewCallback = this.I;
            if (q1Var == null || (i16 = q1Var.f384903b) <= 0 || (i17 = q1Var.f384902a) <= 0) {
                d1Var.g(previewCallback);
                return;
            }
            int i18 = ((i16 * i17) * 3) / 2;
            if (this.f335691y == null) {
                this.f335691y = new ArrayList(3);
                for (int i19 = 0; i19 < 3; i19++) {
                    this.f335691y.add(new byte[i18]);
                }
            }
            for (int i26 = 0; i26 < this.f335691y.size(); i26++) {
                d1 d1Var2 = this.f335676g;
                if (d1Var2 != null) {
                    d1Var2.a((byte[]) this.f335691y.get(i26));
                }
            }
            this.f335676g.h(previewCallback);
        } catch (Exception e16) {
            m2.n("MicroMsg.Voip.CaptureRender", e16, "setPreviewCallback error: %s", e16.getMessage());
        }
    }

    public int h() throws IOException {
        if (!this.f335680n) {
            m2.e("MicroMsg.Voip.CaptureRender", "StartCapture: failed without open camera", null);
            this.f335675f = 1;
            return -1;
        }
        if (this.f335688v) {
            m2.e("MicroMsg.Voip.CaptureRender", "StartCapture: is in capture already ", null);
            return -1;
        }
        ObservableSurfaceView observableSurfaceView = this.f335682p;
        if (observableSurfaceView != null && !observableSurfaceView.f165454f) {
            this.f335689w = true;
            return 0;
        }
        if (observableSurfaceView == null || !this.f335681o) {
            ObservableTextureView observableTextureView = this.f335683q;
            if (observableTextureView == null || this.f335681o) {
                SurfaceTexture surfaceTexture = this.f335684r;
                if (surfaceTexture != null && this.f335685s) {
                    try {
                        this.f335676g.i(surfaceTexture);
                    } catch (Exception e16) {
                        g0 g0Var = g0.INSTANCE;
                        g0Var.idkeyStat(159L, 0L, 1L, false);
                        g0Var.idkeyStat(159L, 2L, 1L, false);
                        this.f335675f = 1;
                        m2.e("MicroMsg.Voip.CaptureRender", "StartCapture:error: texture preview" + e16.toString(), null);
                    }
                }
            } else {
                try {
                    this.f335676g.i(observableTextureView.getSurfaceTexture());
                } catch (Exception e17) {
                    g0 g0Var2 = g0.INSTANCE;
                    g0Var2.idkeyStat(159L, 0L, 1L, false);
                    g0Var2.idkeyStat(159L, 2L, 1L, false);
                    this.f335675f = 1;
                    m2.e("MicroMsg.Voip.CaptureRender", "StartCapture:error:" + e17.toString(), null);
                }
            }
        } else {
            try {
                d1 d1Var = this.f335676g;
                SurfaceHolder surfaceHolder = observableSurfaceView.getSurfaceHolder();
                Camera camera = d1Var.f384764a;
                if (camera != null) {
                    camera.setPreviewDisplay(surfaceHolder);
                }
            } catch (Exception e18) {
                g0 g0Var3 = g0.INSTANCE;
                g0Var3.idkeyStat(159L, 0L, 1L, false);
                g0Var3.idkeyStat(159L, 2L, 1L, false);
                this.f335675f = 1;
                m2.e("MicroMsg.Voip.CaptureRender", "StartCapture:error:" + e18.toString(), null);
            }
        }
        try {
            this.f335676g.k();
        } catch (Exception e19) {
            g0 g0Var4 = g0.INSTANCE;
            g0Var4.idkeyStat(159L, 0L, 1L, false);
            g0Var4.idkeyStat(159L, 2L, 1L, false);
            this.f335675f = 1;
            d dVar = this.f335687u;
            if (dVar != null) {
                dVar.r();
            }
            m2.e("MicroMsg.Voip.CaptureRender", "startPreview:error" + e19.toString(), null);
        }
        this.f335688v = true;
        if (this.G == null) {
            this.G = new pd4.c(this);
        }
        this.f335687u.d(this.H);
        return 1;
    }

    public void i() {
        d1 d1Var;
        if (this.f335688v && (d1Var = this.f335676g) != null) {
            this.f335689w = false;
            if (!d1Var.f384766c) {
                this.f335676g.g(null);
            }
            try {
                this.f335676g.l();
            } catch (Exception e16) {
                m2.e("MicroMsg.Voip.CaptureRender", "stopPreview:error" + e16.toString(), null);
            }
            this.f335688v = false;
        }
        if (1 == this.f335675f) {
            PermissionShowDlgEvent permissionShowDlgEvent = new PermissionShowDlgEvent();
            permissionShowDlgEvent.f51962g.f213302a = 2;
            permissionShowDlgEvent.e();
        }
        if (this.f335680n) {
            this.f335675f = 0;
            this.f335689w = false;
            d1 d1Var2 = this.f335676g;
            if (d1Var2 != null && !d1Var2.f384766c) {
                this.f335676g.g(null);
                this.f335676g.d();
            }
            this.f335676g = null;
            this.f335680n = false;
        } else {
            d1 d1Var3 = this.f335676g;
            if (d1Var3 != null) {
                if (!d1Var3.f384766c) {
                    this.f335676g.g(null);
                }
                this.f335676g.d();
                this.f335676g = null;
                this.f335680n = false;
            }
        }
        this.f335690x = null;
        List list = this.f335691y;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        this.f335691y = null;
        pd4.c cVar = this.G;
        if (cVar != null) {
            cVar.disable();
            cVar.f326673c = null;
            this.G = null;
        }
    }

    public boolean j(d1 d1Var, int i16, int i17) {
        if (d1Var == null) {
            return false;
        }
        try {
            Camera.Parameters parametersC = d1Var.c();
            if (i16 > 0 && i17 > 0) {
                parametersC.setPreviewSize(i16, i17);
            }
            d1Var.f(parametersC);
            return true;
        } catch (Exception e16) {
            g0.INSTANCE.idkeyStat(159L, 0L, 1L, false);
            m2.e("MicroMsg.Voip.CaptureRender", "TryPreviewSize fail:" + e16.toString(), null);
            return false;
        }
    }

    public boolean k(d1 d1Var, boolean z16) {
        if (d1Var == null) {
            return false;
        }
        try {
            m2.j("MicroMsg.Voip.CaptureRender", "trySetAutoFocus, isFrontCamera:%s", Boolean.valueOf(z16));
            Camera.Parameters parametersC = d1Var.c();
            List<String> supportedFocusModes = parametersC.getSupportedFocusModes();
            if (supportedFocusModes != null) {
                m2.j("MicroMsg.Voip.CaptureRender", "supported focus modes size = " + supportedFocusModes.size(), null);
                Iterator<String> it = supportedFocusModes.iterator();
                while (it.hasNext()) {
                    m2.j("MicroMsg.Voip.CaptureRender", "supported focus modes : " + it.next(), null);
                }
                int i16 = v1.f384934b.H;
                if (i16 == 0 && z16) {
                    if (supportedFocusModes.contains("auto")) {
                        m2.j("MicroMsg.Voip.CaptureRender", "camera support auto focus", null);
                        parametersC.setFocusMode("auto");
                    } else if (supportedFocusModes.contains("continuous-video")) {
                        m2.j("MicroMsg.Voip.CaptureRender", "camera support continuous video focus", null);
                        parametersC.setFocusMode("continuous-video");
                    }
                } else if (i16 == 1 || !z16) {
                    if (supportedFocusModes.contains("continuous-video")) {
                        m2.j("MicroMsg.Voip.CaptureRender", "camera support continuous video focus", null);
                        parametersC.setFocusMode("continuous-video");
                    } else if (supportedFocusModes.contains("auto")) {
                        m2.j("MicroMsg.Voip.CaptureRender", "camera support auto focus", null);
                        parametersC.setFocusMode("auto");
                    }
                }
                d1Var.f(parametersC);
            }
            return true;
        } catch (Exception e16) {
            g0.INSTANCE.idkeyStat(159L, 0L, 1L, false);
            m2.e("MicroMsg.Voip.CaptureRender", "TrySetAutoFocus fail:" + e16.toString(), null);
            return false;
        }
    }

    public void l() {
    }

    @Override // xa4.b
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) throws IOException {
        boolean z16 = this.f335680n;
        if (!z16 || surfaceTexture == null) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(z16);
            objArr[1] = Boolean.valueOf(surfaceTexture == null);
            m2.e("MicroMsg.Voip.CaptureRender", "onSurfaceTextureAvailable failed, CameraOpen: %b, surface: %b", objArr);
            return;
        }
        try {
            if (!this.f335676g.f384766c) {
                this.f335676g.g(null);
            }
            this.f335676g.l();
            this.f335676g.i(surfaceTexture);
            g();
            this.f335676g.k();
        } catch (Exception e16) {
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(159L, 0L, 1L, false);
            g0Var.idkeyStat(159L, 2L, 1L, false);
            m2.e("MicroMsg.Voip.CaptureRender", "surfaceChange failed" + e16.getMessage(), null);
            this.f335675f = 1;
        }
        if (this.f335689w) {
            h();
            this.f335689w = false;
        }
        if (this instanceof r) {
            return;
        }
        v.fa().J(this.f335675f);
    }
}
