package com.tencent.mm.plugin.appbrand.jsapi.camera;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.scanner.p;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.jsapi.v;
import com.tencent.mm.plugin.appbrand.jsapi.w;
import com.tencent.mm.plugin.appbrand.jsapi.x;
import com.tencent.mm.plugin.appbrand.utils.e4;
import com.tencent.mm.plugin.appbrand.utils.g4;
import com.tencent.mm.plugin.mmsight.api.MMSightRecordView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import p41.a0;
import p41.b;
import p41.c;
import p41.d;
import p41.e;
import p41.f0;
import p41.k;
import p41.m;
import p41.o0;
import p41.q0;
import p41.r0;
import p41.s;
import p41.u;
import p41.z;
import wh3.n;

/* loaded from: classes8.dex */
public class AppBrandCameraView extends RelativeLayout implements x, v, w, a0 {

    /* renamed from: x0 */
    public static final /* synthetic */ int f75648x0 = 0;
    public Size A;
    public boolean B;
    public p41.v C;
    public z D;
    public ImageView E;
    public MMSightRecordView F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J */
    public int f75649J;
    public boolean K;
    public long L;
    public long M;
    public final WindowManager N;
    public p41.x P;
    public boolean Q;
    public float R;
    public long S;
    public boolean T;
    public e4 U;
    public final AtomicBoolean V;
    public List W;

    /* renamed from: d */
    public Context f75650d;

    /* renamed from: e */
    public l f75651e;

    /* renamed from: f */
    public String f75652f;

    /* renamed from: g */
    public int f75653g;

    /* renamed from: h */
    public m f75654h;

    /* renamed from: i */
    public int f75655i;

    /* renamed from: m */
    public String f75656m;

    /* renamed from: n */
    public String f75657n;

    /* renamed from: o */
    public String f75658o;

    /* renamed from: p */
    public String f75659p;

    /* renamed from: p0 */
    public final g4 f75660p0;

    /* renamed from: q */
    public boolean f75661q;

    /* renamed from: r */
    public boolean f75662r;

    /* renamed from: s */
    public boolean f75663s;

    /* renamed from: t */
    public boolean f75664t;

    /* renamed from: u */
    public int f75665u;

    /* renamed from: v */
    public int f75666v;

    /* renamed from: w */
    public int f75667w;

    /* renamed from: x */
    public int f75668x;

    /* renamed from: y */
    public Rect f75669y;

    /* renamed from: z */
    public int f75670z;

    public AppBrandCameraView(Context context) {
        super(context);
        this.f75652f = p.NAME;
        this.f75656m = "back";
        this.f75657n = "auto";
        this.f75658o = "high";
        this.f75661q = false;
        this.f75662r = false;
        this.f75664t = false;
        this.f75665u = 1080;
        this.f75666v = 1920;
        this.f75667w = 1080;
        this.f75668x = 1920;
        this.f75649J = -1;
        this.K = false;
        this.L = -1L;
        this.M = -1L;
        this.N = (WindowManager) a3.f181960a.getSystemService("window");
        this.U = e4.LANDSCAPE;
        this.V = new AtomicBoolean(false);
        this.f75660p0 = new g4(a3.f181960a, new e(this));
        f(context);
    }

    public static void a(AppBrandCameraView appBrandCameraView, int i16, String str, String str2) {
        appBrandCameraView.getClass();
        m2.j("MicroMsg.AppBrandCameraView", "onTakePhoto.ret:%d, path:%s, errMsg:%s", Integer.valueOf(i16), str, str2);
        p41.v vVar = appBrandCameraView.C;
        if (vVar != null) {
            int i17 = appBrandCameraView.f75667w;
            int i18 = appBrandCameraView.f75668x;
            q0 q0Var = ((r0) vVar).f324186a;
            if (i16 == 0) {
                HashMap map = new HashMap();
                map.put("tempImagePath", str);
                map.put("width", Integer.valueOf(i17));
                map.put("height", Integer.valueOf(i18));
                q0Var.f324180e.a(q0Var.f324181f, q0Var.f324182g.r("ok", map));
            } else {
                q0Var.f324180e.a(q0Var.f324181f, q0Var.f324182g.o("fail:" + str2));
            }
        }
        appBrandCameraView.K = false;
        appBrandCameraView.m();
        appBrandCameraView.f75649J = 1;
    }

    public static void d(AppBrandCameraView appBrandCameraView) {
        if (appBrandCameraView.T) {
            m2.j("MicroMsg.AppBrandCameraView", "camera already in pre rotate mode", null);
            return;
        }
        appBrandCameraView.T = true;
        e4 e4Var = appBrandCameraView.U;
        m2.j("MicroMsg.AppBrandCameraView", "wait for another release called", null);
        x3.i(new p41.l(appBrandCameraView, e4Var), 750L);
    }

    private void f(Context context) {
        this.f75650d = context;
        this.V.set(false);
        LayoutInflater.from(context).inflate(R.layout.ef, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void g() {
        /*
            Method dump skipped, instructions count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView.g():void");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.x
    public void b() {
        m2.j("MicroMsg.AppBrandCameraView", "onUIResume", null);
        synchronized (AppBrandCameraView.class) {
            if (this.B) {
                g4 g4Var = this.f75660p0;
                g4Var.getClass();
                g4Var.f85207b = 60;
                this.f75660p0.enable();
            }
            if (!this.V.get()) {
                m2.s("MicroMsg.AppBrandCameraView", "no execute initView", null);
                return;
            }
            g();
            r();
            p41.x xVar = this.P;
            if (xVar != null) {
                xVar.a(this.F);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.v
    public void c() {
        Bitmap currentFramePicture;
        if (b.f324142a.f324145c) {
            m2.j("MicroMsg.AppBrandCameraView", "onBackground, but is requesting microphone permission", null);
            return;
        }
        m2.j("MicroMsg.AppBrandCameraView", "onUIPause", null);
        if (this.B) {
            this.f75660p0.disable();
        }
        if (this.f75649J == 2) {
            HashMap map = new HashMap();
            map.put("cameraId", Integer.valueOf(this.f75655i));
            map.put("errMsg", "stop on record");
            String string = new JSONObject(map).toString();
            o0 o0Var = new o0();
            o0Var.f76779f = string;
            this.f75651e.j(o0Var, null);
        }
        MMSightRecordView mMSightRecordView = this.F;
        if (mMSightRecordView != null && (currentFramePicture = mMSightRecordView.getCurrentFramePicture()) != null) {
            this.E.setImageBitmap(currentFramePicture);
        }
        p41.x xVar = this.P;
        if (xVar != null) {
            MMSightRecordView mMSightRecordView2 = this.F;
            m2.j("MicroMsg.FrameDataCallbackHelper", "onUIPause mNeedCallback:%b", Boolean.valueOf(xVar.f324203c));
            if (mMSightRecordView2 == null) {
                m2.s("MicroMsg.FrameDataCallbackHelper", "onUIPause recordView null", null);
            } else {
                mMSightRecordView2.c(null, null);
            }
        }
        i();
        HashMap map2 = new HashMap();
        map2.put("cameraId", Integer.valueOf(getCameraId()));
        String string2 = new JSONObject(map2).toString();
        f0 f0Var = new f0();
        f0Var.f76779f = string2;
        this.f75651e.j(f0Var, null);
    }

    public MMSightRecordView e(Context context, int i16, int i17) {
        return null;
    }

    @Override // p41.a0
    public int getCameraId() {
        return this.f75655i;
    }

    public MMSightRecordView getRecordView() {
        return this.F;
    }

    @Override // p41.a0
    public View getView() {
        return this;
    }

    public void h() {
        m2.j("MicroMsg.AppBrandCameraView", "initView", null);
        c cVar = b.f324142a;
        if (!cVar.f324143a) {
            m2.j("MicroMsg.AppBrandCameraMrg", "no camera permission", null);
        }
        if (cVar.f324143a) {
            o();
            m();
            g();
            r();
            this.V.compareAndSet(false, true);
            if (this.B) {
                g4 g4Var = this.f75660p0;
                g4Var.getClass();
                g4Var.f85207b = 60;
                g4Var.enable();
            }
        }
    }

    public void i() {
        m2.j("MicroMsg.AppBrandCameraView", "release", null);
        synchronized (AppBrandCameraView.class) {
            try {
                boolean z16 = x8.f182599a;
                this.S = SystemClock.elapsedRealtime();
                if (this.B) {
                    this.f75660p0.disable();
                }
                MMSightRecordView mMSightRecordView = this.F;
                if (mMSightRecordView != null) {
                    n nVar = (n) mMSightRecordView.f140029d;
                    wh3.l lVar = nVar.f392116d;
                    if (lVar != null) {
                        lVar.release();
                    }
                    nVar.f392125p = null;
                    removeView(this.F);
                    this.f75649J = -1;
                    this.F.setFrameDataCallback(null);
                    this.F.setInitErrorCallback(null);
                    this.F.setInitDoneCallback(null);
                    this.F = null;
                }
                ImageView imageView = this.E;
                if (imageView != null) {
                    imageView.setImageBitmap(null);
                }
                List list = this.W;
                if (list != null) {
                    ((ArrayList) list).clear();
                }
                this.R = 0.0f;
            } catch (Throwable th6) {
                throw th6;
            }
        }
        m mVar = this.f75654h;
        if (mVar != null) {
            mVar.release();
            this.f75654h = null;
        }
        z zVar = this.D;
        if (zVar != null) {
            zVar.b();
        }
    }

    public m j(String str) {
        return (x8.K0(str) || !str.equals(p.NAME)) ? new s(this, null) : new u(this);
    }

    public void k(String str, boolean z16) {
        MMSightRecordView mMSightRecordView;
        if (x8.D0(this.f75656m, str) || x8.D0(this.f75652f, p.NAME)) {
            return;
        }
        this.f75656m = str;
        if (z16 || (mMSightRecordView = this.F) == null) {
            return;
        }
        mMSightRecordView.i();
    }

    public final void l() {
        if (this.F == null || this.f75657n == null) {
            return;
        }
        k kVar = new k(this);
        if (this.Q) {
            kVar.run();
            return;
        }
        if (this.W == null) {
            this.W = new ArrayList();
        }
        this.W.add(kVar);
        m2.j("MicroMsg.AppBrandCameraView", "set flash mode before camera init done", null);
    }

    public final void m() {
        this.I = vj0.b.L() + String.format("%s%d.%s", "capture", Long.valueOf(System.currentTimeMillis()), "jpg");
    }

    public void n(int i16, int i17, int i18, int i19) {
        m2.j("MicroMsg.AppBrandCameraView", "x:%d, y:%d, w:%d, h:%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
        if (i18 <= 0 || i19 <= 0) {
            return;
        }
        this.f75669y = new Rect(i16, i17, i18 + i16, i19 + i17);
    }

    public final void o() {
        String str = "MicroMsg_" + System.currentTimeMillis();
        if (!w6.k(vj0.b.L())) {
            w6.v(vj0.b.L());
        }
        this.G = vj0.b.L() + str + ".mp4";
        this.H = vj0.b.L() + str + ".jpeg";
        MMSightRecordView mMSightRecordView = this.F;
        if (mMSightRecordView != null) {
            mMSightRecordView.setVideoFilePath(this.G);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        p41.x xVar = this.P;
        if (xVar != null) {
            MMSightRecordView mMSightRecordView = this.F;
            xVar.f324203c = false;
            if (mMSightRecordView != null) {
                mMSightRecordView.c(null, null);
            }
            int i16 = xVar.f324204d;
            if (i16 != Integer.MIN_VALUE) {
                ((com.tencent.mm.plugin.appbrand.jsruntime.n) xVar.f324202b).Z(i16);
                xVar.f324204d = Integer.MIN_VALUE;
            }
        }
        i();
        this.V.compareAndSet(true, false);
    }

    public boolean p(int i16, int i17, boolean z16) {
        if (this.f75665u == i16 && this.f75666v == i17) {
            return false;
        }
        m2.j("MicroMsg.AppBrandCameraView", "setViewSize", null);
        this.f75665u = i16;
        this.f75666v = i17;
        return true;
    }

    public float q(float f16) {
        if (this.F == null) {
            return 0.0f;
        }
        if (f16 < 1.0f) {
            return f16;
        }
        float fRound = Math.round(f16 * 10.0f) / 10.0f;
        float f17 = this.R;
        if (fRound > f17) {
            fRound = f17;
        }
        while (!this.F.e(fRound) && fRound > 0.0f) {
            fRound -= 0.1f;
        }
        return fRound;
    }

    public void r() {
        if (this.F == null) {
            m2.j("MicroMsg.AppBrandCameraView", "recordView is null", null);
            return;
        }
        m2.j("MicroMsg.AppBrandCameraView", "setCameraMode mode:%s", this.f75652f);
        m mVar = this.f75654h;
        if (mVar != null) {
            mVar.release();
            this.f75654h = null;
        }
        m mVarJ = j(this.f75652f);
        this.f75654h = mVarJ;
        mVarJ.init();
        l();
    }

    @Override // p41.a0
    public void setAppId(String str) {
    }

    @Override // p41.a0
    public void setCameraId(int i16) {
        this.f75655i = i16;
    }

    @Override // p41.a0
    public void setCameraLife(z zVar) {
        this.D = zVar;
    }

    @Override // p41.a0
    public void setCompressRecord(boolean z16) {
        this.f75662r = z16;
    }

    @Override // p41.a0
    public void setDisplayScreenSize(Size size) {
        if (size == null || size.getHeight() <= 0 || size.getWidth() <= 0) {
            return;
        }
        this.A = size;
    }

    @Override // p41.a0
    public void setFlash(String str) {
        if (x8.D0(this.f75657n, str)) {
            return;
        }
        this.f75657n = str;
    }

    @Override // p41.a0
    public void setFrameLimitSize(int i16) {
        m2.j("MicroMsg.AppBrandCameraView", "setFrameLimitSize:%d", Integer.valueOf(i16));
        this.f75653g = i16;
    }

    @Override // p41.a0
    public void setMode(String str) {
        this.f75652f = str;
    }

    @Override // p41.a0
    public void setNeedOutput(boolean z16) {
        this.f75663s = z16;
    }

    @Override // p41.a0
    public void setOperateCallBack(p41.v vVar) {
        this.C = vVar;
    }

    @Override // p41.a0
    public void setOutPutCallBack(d dVar) {
    }

    @Override // p41.a0
    public void setPage(t tVar) {
        this.f75651e = tVar;
    }

    @Override // p41.a0
    public void setPageOrientation(boolean z16) {
        this.B = z16;
        m2.j("MicroMsg.AppBrandCameraView", "setPageOrientation: %b", Boolean.valueOf(z16));
    }

    @Override // p41.a0
    public void setPreviewCenterCrop(boolean z16) {
        this.f75661q = z16;
    }

    @Override // p41.a0
    public void setQuality(String str) {
        if (x8.D0(this.f75658o, str)) {
            return;
        }
        this.f75658o = str;
    }

    @Override // p41.a0
    public void setResolution(String str) {
        if (x8.D0(this.f75659p, str)) {
            return;
        }
        m2.j("MicroMsg.AppBrandCameraView", "setPreviewResolution: %s", str);
        this.f75659p = str;
    }

    @Override // p41.a0
    public void setScanFreq(int i16) {
        m2.j("MicroMsg.AppBrandCameraView", "scanFreq:%d", Integer.valueOf(i16));
        if (i16 <= 0) {
            m2.e("MicroMsg.AppBrandCameraView", "scanFreq is err", null);
        } else {
            this.f75670z = i16;
        }
    }

    public AppBrandCameraView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f75652f = p.NAME;
        this.f75656m = "back";
        this.f75657n = "auto";
        this.f75658o = "high";
        this.f75661q = false;
        this.f75662r = false;
        this.f75664t = false;
        this.f75665u = 1080;
        this.f75666v = 1920;
        this.f75667w = 1080;
        this.f75668x = 1920;
        this.f75649J = -1;
        this.K = false;
        this.L = -1L;
        this.M = -1L;
        this.N = (WindowManager) a3.f181960a.getSystemService("window");
        this.U = e4.LANDSCAPE;
        this.V = new AtomicBoolean(false);
        this.f75660p0 = new g4(a3.f181960a, new e(this));
        f(context);
    }

    public AppBrandCameraView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f75652f = p.NAME;
        this.f75656m = "back";
        this.f75657n = "auto";
        this.f75658o = "high";
        this.f75661q = false;
        this.f75662r = false;
        this.f75664t = false;
        this.f75665u = 1080;
        this.f75666v = 1920;
        this.f75667w = 1080;
        this.f75668x = 1920;
        this.f75649J = -1;
        this.K = false;
        this.L = -1L;
        this.M = -1L;
        this.N = (WindowManager) a3.f181960a.getSystemService("window");
        this.U = e4.LANDSCAPE;
        this.V = new AtomicBoolean(false);
        this.f75660p0 = new g4(a3.f181960a, new e(this));
        f(context);
    }
}
