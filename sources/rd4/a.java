package rd4;

import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.util.Size;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import eo.e0;
import eo.h;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import nd4.b0;
import pd4.d;
import pd4.e;
import qd4.c;
import vn.d1;
import vn.v1;
import yc4.v;

/* loaded from: classes13.dex */
public class a extends pd4.a {

    /* renamed from: o */
    public static final Pattern f344458o = Pattern.compile(",");

    /* renamed from: d */
    public volatile d1 f344462d;

    /* renamed from: e */
    public Camera.Parameters f344463e;

    /* renamed from: f */
    public Size f344464f;

    /* renamed from: g */
    public int f344465g;

    /* renamed from: i */
    public d f344467i;

    /* renamed from: k */
    public int f344469k;

    /* renamed from: l */
    public int f344470l;

    /* renamed from: n */
    public SurfaceTexture f344472n;

    /* renamed from: a */
    public boolean f344459a = true;

    /* renamed from: b */
    public int f344460b = 0;

    /* renamed from: c */
    public int f344461c = 0;

    /* renamed from: h */
    public boolean f344466h = false;

    /* renamed from: j */
    public boolean f344468j = false;

    /* renamed from: m */
    public boolean f344471m = false;

    public a(int i16, int i17) {
        this.f344469k = i16;
        this.f344470l = i17;
        e.b(a3.f181960a.getApplicationContext());
    }

    public static Size h(d1 d1Var, int i16, int i17) {
        Camera.Parameters parametersC = d1Var.c();
        Point point = new Point(i16, i17);
        String str = parametersC.get("preview-size-values");
        if (str == null) {
            str = parametersC.get("preview-size-value");
        }
        Point point2 = null;
        if (str != null) {
            m2.j("MicroMsg.Voip.CaptureRender", "preview-size-values parameter: ".concat(str), null);
            String[] strArrSplit = f344458o.split(str);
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
        return new Size(point2.x, point2.y);
    }

    @Override // pd4.a
    public void a() {
        if (!this.f344466h) {
            m2.e("MicroMsg.Voip.CaptureRender", "exchangeCapture: failed by camera not opened", null);
            return;
        }
        if (e.f326674a.f335694b < 2) {
            m2.e("MicroMsg.Voip.CaptureRender", "ExchangeCapture...gCameraNum= " + e.f326674a.f335694b, null);
            return;
        }
        m2.j("MicroMsg.Voip.CaptureRender", "ExchangeCapture start, gCameraNum= " + e.f326674a.f335694b, null);
        d dVar = this.f344467i;
        if (dVar != null) {
            dVar.s(19);
        }
        e();
        b(this.f344467i, !this.f344459a);
        c();
        v.fa().J(this.f344461c);
    }

    @Override // pd4.a
    public int b(d dVar, boolean z16) {
        c cVar = e.f326674a;
        if (cVar.f335694b <= 0) {
            this.f344461c = 1;
            m2.e("MicroMsg.Voip.CaptureRender", "ENUM_VideoDevStartFailed", null);
            return -1;
        }
        if (z16) {
            if (!cVar.f335695c) {
                z16 = false;
            }
        } else if (!cVar.f335696d) {
            z16 = true;
        }
        this.f344467i = dVar;
        if (i(z16, this.f344469k, this.f344470l) <= 0) {
            m2.j("MicroMsg.Voip.CaptureRender", "try init camera again", null);
            int i16 = i(z16, this.f344469k, this.f344470l);
            if (i16 <= 0) {
                this.f344461c = 1;
                d dVar2 = this.f344467i;
                if (dVar2 != null) {
                    dVar2.r();
                }
                return i16;
            }
        }
        this.f344461c = 0;
        m2.j("MicroMsg.Voip.CaptureRender", "ENUM_VideoDevStartNormal", null);
        return 1;
    }

    @Override // pd4.a
    public int c() {
        if (!this.f344466h) {
            m2.e("MicroMsg.Voip.CaptureRender", "StartCapture: failed without open camera", null);
            this.f344461c = 1;
            return -1;
        }
        m2.j("MicroMsg.Voip.CaptureRender", "StartCapture now, isUesSurfacePreivew: %b", Boolean.FALSE);
        if (this.f344472n != null) {
            try {
                this.f344462d.i(this.f344472n);
            } catch (Exception e16) {
                g0 g0Var = g0.INSTANCE;
                g0Var.idkeyStat(159L, 0L, 1L, false);
                g0Var.idkeyStat(159L, 2L, 1L, false);
                this.f344461c = 1;
                m2.e("MicroMsg.Voip.CaptureRender", "StartCapture:error:" + e16.toString(), null);
            }
        }
        d();
        return 1;
    }

    @Override // pd4.a
    public boolean d() {
        try {
            d dVar = this.f344467i;
            if (dVar != null) {
                dVar.s(16);
            }
            this.f344462d.k();
            m2.j("MicroMsg.Voip.CaptureRender", "startPreview", null);
            d dVar2 = this.f344467i;
            if (dVar2 != null) {
                dVar2.s(21);
            }
            Camera.Parameters parametersC = this.f344462d.c();
            this.f344463e = parametersC;
            Camera.Size previewSize = parametersC.getPreviewSize();
            if (b0.f310395l) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(this.f344462d.f384765b, cameraInfo);
                this.f344460b = cameraInfo.orientation;
            }
            if (previewSize != null) {
                Size size = new Size(previewSize.width, previewSize.height);
                this.f344464f = size;
                this.f344467i.Z(size.getWidth(), this.f344464f.getHeight());
                m2.j("MicroMsg.Voip.CaptureRender", "Camera Open Success, preview available : w,h:" + previewSize.width + "," + previewSize.height, null);
            }
            this.f344468j = true;
            return true;
        } catch (Exception e16) {
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(159L, 0L, 1L, false);
            g0Var.idkeyStat(159L, 2L, 1L, false);
            d dVar3 = this.f344467i;
            if (dVar3 != null) {
                dVar3.s(2);
            }
            this.f344468j = false;
            this.f344461c = 1;
            d dVar4 = this.f344467i;
            if (dVar4 != null) {
                dVar4.r();
            }
            m2.e("MicroMsg.Voip.CaptureRender", "startPreview:error" + e16.toString(), null);
            return false;
        }
    }

    @Override // pd4.a
    public void e() {
        if (this.f344468j && this.f344462d != null) {
            if (!this.f344462d.f384766c) {
                this.f344462d.g(null);
            }
            f();
            this.f344468j = false;
        }
        if (this.f344466h) {
            this.f344461c = 0;
            if (this.f344462d != null && !this.f344462d.f384766c) {
                this.f344462d.d();
            }
            this.f344462d = null;
            this.f344466h = false;
        } else if (this.f344462d != null) {
            this.f344462d.d();
            this.f344462d = null;
            this.f344466h = false;
        }
        d dVar = this.f344467i;
        if (dVar != null) {
            dVar.s(22);
        }
    }

    @Override // pd4.a
    public boolean f() {
        if (!this.f344468j || this.f344462d == null) {
            return true;
        }
        if (!this.f344462d.f384766c) {
            this.f344462d.g(null);
        }
        try {
            d dVar = this.f344467i;
            if (dVar != null) {
                dVar.s(17);
            }
            this.f344462d.l();
        } catch (Exception e16) {
            m2.e("MicroMsg.Voip.CaptureRender", "stopPreview:error" + e16.toString(), null);
        }
        this.f344468j = false;
        return true;
    }

    @Override // pd4.a
    public boolean g(int i16, int i17) {
        if (!this.f344459a ? e.f326674a.f335700h == null : e.f326674a.f335699g == null) {
            return false;
        }
        Size size = this.f344464f;
        try {
            Size sizeH = h(this.f344462d, i16, i17);
            if (sizeH.getWidth() / sizeH.getHeight() != i16 / i17) {
                return false;
            }
            if (size.getWidth() == this.f344464f.getWidth() && sizeH.getHeight() == this.f344464f.getHeight()) {
                return false;
            }
            f();
            boolean zK = !j(this.f344462d, sizeH.getWidth(), sizeH.getHeight()) ? k(this.f344462d, 1920, 1080) : false;
            l(this.f344462d, this.f344459a);
            Camera.Parameters parametersC = this.f344462d.c();
            this.f344463e = parametersC;
            Camera.Size previewSize = parametersC.getPreviewSize();
            if (previewSize != null) {
                this.f344464f = new Size(previewSize.width, previewSize.height);
            }
            d();
            m2.j("MicroMsg.Voip.CaptureRender", "switchPreviewSize w:" + i16 + ", h: " + i17, null);
            this.f344469k = i16;
            this.f344470l = i17;
            Size size2 = this.f344464f;
            return (size2 == null || size2 == size || zK) ? false : true;
        } catch (Exception unused) {
            if (size != null) {
                try {
                    f();
                    this.f344468j = false;
                    j(this.f344462d, size.getWidth(), size.getHeight());
                    d();
                    m2.j("MicroMsg.Voip.CaptureRender", "error repreview", null);
                } catch (Exception unused2) {
                    m2.e("MicroMsg.Voip.CaptureRender", "boom in recovery camera preview", null);
                }
            }
            return false;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:298|(3:520|(1:300)(1:301)|(3:303|509|304)(1:308))|(3:517|313|(4:315|320|353|(3:355|(1:357)|358)(1:359))(2:316|317))(1:321)|524|322|526|323|327|(3:329|(2:332|330)|536)|333|515|334|(3:338|(2:341|339)|537)|342|(3:346|(2:349|347)|538)|353|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(19:298|520|(1:300)(1:301)|(3:303|509|304)(1:308)|(3:517|313|(4:315|320|353|(3:355|(1:357)|358)(1:359))(2:316|317))(1:321)|524|322|526|323|327|(3:329|(2:332|330)|536)|333|515|334|(3:338|(2:341|339)|537)|342|(3:346|(2:349|347)|538)|353|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x015a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x015b, code lost:
    
        r0.toString();
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x01ea, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x01eb, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Voip.CaptureRender", r0, "", new java.lang.Object[0]);
     */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x01a7 A[Catch: Exception -> 0x01ea, LOOP:1: B:339:0x01a1->B:341:0x01a7, LOOP_END, TryCatch #5 {Exception -> 0x01ea, blocks: (B:334:0x018d, B:336:0x0197, B:338:0x019d, B:339:0x01a1, B:341:0x01a7, B:342:0x01b0, B:344:0x01ba, B:346:0x01c0, B:347:0x01c4, B:349:0x01ca), top: B:515:0x018d }] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x01ca A[Catch: Exception -> 0x01ea, LOOP:2: B:347:0x01c4->B:349:0x01ca, LOOP_END, TRY_LEAVE, TryCatch #5 {Exception -> 0x01ea, blocks: (B:334:0x018d, B:336:0x0197, B:338:0x019d, B:339:0x01a1, B:341:0x01a7, B:342:0x01b0, B:344:0x01ba, B:346:0x01c0, B:347:0x01c4, B:349:0x01ca), top: B:515:0x018d }] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0586 A[Catch: Exception -> 0x05e5, TRY_LEAVE, TryCatch #13 {Exception -> 0x05e5, blocks: (B:473:0x0578, B:475:0x0586), top: B:530:0x0578 }] */
    /* JADX WARN: Removed duplicated region for block: B:482:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x00cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int i(boolean r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 1620
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rd4.a.i(boolean, int, int):int");
    }

    public final boolean j(d1 d1Var, int i16, int i17) {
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
            m2.e("MicroMsg.Voip.CaptureRender", "TryPreviewSize fail: " + e16.toString() + ",w" + i16 + ",h" + i17, null);
            return false;
        }
    }

    public final boolean k(d1 d1Var, int i16, int i17) {
        if (!e0.h() || !h.c(33)) {
            return false;
        }
        if (j(d1Var, i16, i17)) {
            return true;
        }
        m2.e("MicroMsg.Voip.CaptureRender", "tryPreviewSizeApi33 fail: w" + i16 + ",h" + i17, null);
        return false;
    }

    public final boolean l(d1 d1Var, boolean z16) {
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
}
