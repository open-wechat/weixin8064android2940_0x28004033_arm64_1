package p41;

import android.graphics.Point;
import android.graphics.Rect;
import com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wxmm.v2helper;
import java.util.concurrent.atomic.AtomicBoolean;
import w80.t2;

/* loaded from: classes13.dex */
public class u implements m, q41.f {

    /* renamed from: a, reason: collision with root package name */
    public q41.g f324189a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f324190b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public int f324191c = 200;

    /* renamed from: d, reason: collision with root package name */
    public final float f324192d;

    /* renamed from: e, reason: collision with root package name */
    public int f324193e;

    /* renamed from: f, reason: collision with root package name */
    public int f324194f;

    /* renamed from: g, reason: collision with root package name */
    public Point f324195g;

    /* renamed from: h, reason: collision with root package name */
    public Rect f324196h;

    /* renamed from: i, reason: collision with root package name */
    public int f324197i;

    /* renamed from: j, reason: collision with root package name */
    public int f324198j;

    /* renamed from: k, reason: collision with root package name */
    public int f324199k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ AppBrandCameraView f324200l;

    public u(AppBrandCameraView appBrandCameraView) {
        this.f324200l = appBrandCameraView;
        this.f324192d = (appBrandCameraView.f75665u * 1.0f) / appBrandCameraView.f75666v;
        this.f324198j = appBrandCameraView.f75661q ? 1 : 0;
    }

    @Override // p41.m
    public void a(byte[] bArr, int i16, int i17) {
        Point point;
        q41.g gVar;
        int i18 = this.f324193e;
        AppBrandCameraView appBrandCameraView = this.f324200l;
        if (i18 != appBrandCameraView.f75665u || this.f324194f != appBrandCameraView.f75666v) {
            int rotation = appBrandCameraView.N.getDefaultDisplay().getRotation();
            int i19 = rotation != 1 ? rotation != 2 ? rotation != 3 ? 0 : 270 : 180 : 90;
            int cameraRotation = appBrandCameraView.F.getCameraRotation();
            if ("front".equals(appBrandCameraView.f75656m)) {
                int i26 = cameraRotation % v2helper.VOIP_ENC_HEIGHT_LV1;
                this.f324197i = i26;
                this.f324197i = (360 - i26) % v2helper.VOIP_ENC_HEIGHT_LV1;
            } else {
                this.f324197i = ((cameraRotation - i19) + v2helper.VOIP_ENC_HEIGHT_LV1) % v2helper.VOIP_ENC_HEIGHT_LV1;
            }
            if (appBrandCameraView.F != null) {
                this.f324193e = appBrandCameraView.f75665u;
                this.f324194f = appBrandCameraView.f75666v;
            }
            int i27 = this.f324197i;
            Rect rect = null;
            if (i16 <= 0 || i17 <= 0) {
                point = null;
            } else {
                float f16 = this.f324192d;
                if (i27 == 90 || i27 == 270) {
                    f16 = 1.0f / f16;
                }
                boolean z16 = ((float) i17) * f16 < ((float) i16);
                float f17 = 1.0f / f16;
                if (z16) {
                    int iMin = Math.min(i17, i16);
                    int i28 = (int) (iMin / f17);
                    point = (i27 == 90 || i27 == 270) ? new Point(iMin, i28) : new Point(i28, iMin);
                } else {
                    this.f324198j = 1;
                    int iMax = Math.max(i17, i16);
                    int i29 = (int) (iMax * f17);
                    point = (i27 == 90 || i27 == 270) ? new Point(i29, iMax) : new Point(iMax, i29);
                }
            }
            this.f324195g = point;
            if (point != null) {
                Rect rect2 = appBrandCameraView.f75669y;
                int i36 = appBrandCameraView.f75665u;
                int i37 = point.x;
                if (rect2 != null) {
                    float f18 = (i36 * 1.0f) / i37;
                    rect = new Rect(Math.round(rect2.left / f18), Math.round(rect2.top / f18), Math.round(rect2.right / f18), Math.round(rect2.bottom / f18));
                }
                this.f324196h = rect;
            }
        }
        if (this.f324190b.get() || (gVar = this.f324189a) == null || appBrandCameraView.F == null) {
            return;
        }
        int i38 = appBrandCameraView.f75665u;
        int i39 = appBrandCameraView.f75666v;
        Point point2 = this.f324195g;
        Rect rect3 = this.f324196h;
        int i46 = this.f324197i;
        int i47 = this.f324198j;
        gVar.getClass();
        q41.a aVar = ((q41.h) gVar).f333056b;
        if (bArr == null) {
            aVar.getClass();
        } else {
            aVar.f333036c.postToWorker(new q41.c(aVar, bArr, i46, i16, i17, i38, i39, point2, rect3, i47));
        }
    }

    @Override // p41.m
    public void b(boolean z16) {
        m2.e("MicroMsg.AppBrandCameraView", "ScanCodeMode, takePicture err", null);
    }

    @Override // p41.m
    public void c() {
        m2.e("MicroMsg.AppBrandCameraView", "ScanCodeMode, safeStopRecord err", null);
    }

    @Override // p41.m
    public void d(boolean z16, boolean z17) {
        m2.e("MicroMsg.AppBrandCameraView", "ScanCodeMode, startRecord err", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00af A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:8:0x002c, B:10:0x0031, B:11:0x0039, B:13:0x003c, B:15:0x0048, B:17:0x007f, B:22:0x0089, B:24:0x00af, B:28:0x00c9, B:29:0x00e4, B:31:0x00e6, B:32:0x00ef, B:40:0x0102, B:48:0x011a, B:33:0x00f0, B:35:0x00f4, B:37:0x00f8, B:38:0x00fd, B:39:0x0101), top: B:51:0x002c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e6 A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:8:0x002c, B:10:0x0031, B:11:0x0039, B:13:0x003c, B:15:0x0048, B:17:0x007f, B:22:0x0089, B:24:0x00af, B:28:0x00c9, B:29:0x00e4, B:31:0x00e6, B:32:0x00ef, B:40:0x0102, B:48:0x011a, B:33:0x00f0, B:35:0x00f4, B:37:0x00f8, B:38:0x00fd, B:39:0x0101), top: B:51:0x002c, inners: #1 }] */
    @Override // p41.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void init() {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p41.u.init():void");
    }

    @Override // p41.m
    public void release() {
        q41.g gVar = this.f324189a;
        if (gVar != null) {
            Object[] objArr = new Object[1];
            q41.a aVar = ((q41.h) gVar).f333056b;
            t2 t2Var = aVar.f333029e;
            objArr[0] = t2Var != null ? Integer.valueOf(t2Var.hashCode()) : "null";
            m2.j("MicroMsg.appbrand.ScanQBarDecoder", "release %s", objArr);
            synchronized (aVar.f333030f) {
                if (aVar.f333031g) {
                    t2 t2Var2 = aVar.f333029e;
                    if (t2Var2 != null) {
                        ((gc5.w) t2Var2).release();
                    }
                    aVar.f333029e = null;
                    aVar.f333031g = false;
                }
            }
        }
        this.f324195g = null;
        this.f324199k = 0;
    }
}
