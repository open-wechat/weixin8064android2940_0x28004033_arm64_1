package com.tencent.mm.plugin.multitalk.model;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.view.WindowManager;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.autogen.events.PermissionShowDlgEvent;
import com.tencent.wxmm.v2helper;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes13.dex */
public final class r2 {

    /* renamed from: v, reason: collision with root package name */
    public static final p2 f141283v = new p2(null);

    /* renamed from: w, reason: collision with root package name */
    public static final Pattern f141284w = Pattern.compile(",");

    /* renamed from: a, reason: collision with root package name */
    public boolean f141285a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f141286b;

    /* renamed from: c, reason: collision with root package name */
    public int f141287c;

    /* renamed from: d, reason: collision with root package name */
    public volatile vn.d1 f141288d;

    /* renamed from: e, reason: collision with root package name */
    public Camera.Parameters f141289e;

    /* renamed from: f, reason: collision with root package name */
    public vn.q1 f141290f;

    /* renamed from: g, reason: collision with root package name */
    public int f141291g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f141292h;

    /* renamed from: i, reason: collision with root package name */
    public pd4.d f141293i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f141294j;

    /* renamed from: k, reason: collision with root package name */
    public byte[] f141295k;

    /* renamed from: l, reason: collision with root package name */
    public List f141296l;

    /* renamed from: m, reason: collision with root package name */
    public final int f141297m;

    /* renamed from: n, reason: collision with root package name */
    public final int f141298n;

    /* renamed from: o, reason: collision with root package name */
    public int f141299o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f141300p;

    /* renamed from: q, reason: collision with root package name */
    public byte[] f141301q;

    /* renamed from: r, reason: collision with root package name */
    public SurfaceTexture f141302r;

    /* renamed from: s, reason: collision with root package name */
    public int f141303s = -1;

    /* renamed from: t, reason: collision with root package name */
    public boolean f141304t = true;

    /* renamed from: u, reason: collision with root package name */
    public final Camera.PreviewCallback f141305u = new q2(this);

    public r2(int i16, int i17) {
        this.f141297m = km.f31538e;
        this.f141298n = 240;
        this.f141297m = i16;
        this.f141298n = i17;
        pd4.e.b(com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationContext());
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x05e3 A[Catch: Exception -> 0x0671, TryCatch #6 {Exception -> 0x0671, blocks: (B:219:0x05d6, B:221:0x05e3, B:224:0x05eb, B:226:0x05fa), top: B:276:0x05d6 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x05eb A[Catch: Exception -> 0x0671, TryCatch #6 {Exception -> 0x0671, blocks: (B:219:0x05d6, B:221:0x05e3, B:224:0x05eb, B:226:0x05fa), top: B:276:0x05d6 }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0512 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0389 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0192 A[Catch: Exception -> 0x01d1, LOOP:1: B:61:0x018c->B:63:0x0192, LOOP_END, TryCatch #8 {Exception -> 0x01d1, blocks: (B:56:0x0178, B:58:0x0182, B:60:0x0188, B:61:0x018c, B:63:0x0192, B:64:0x019b, B:66:0x01a5, B:68:0x01ab, B:69:0x01af, B:71:0x01b5), top: B:280:0x0178 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b5 A[Catch: Exception -> 0x01d1, LOOP:2: B:69:0x01af->B:71:0x01b5, LOOP_END, TRY_LEAVE, TryCatch #8 {Exception -> 0x01d1, blocks: (B:56:0x0178, B:58:0x0182, B:60:0x0188, B:61:0x018c, B:63:0x0192, B:64:0x019b, B:66:0x01a5, B:68:0x01ab, B:69:0x01af, B:71:0x01b5), top: B:280:0x0178 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(boolean r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 1772
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.model.r2.a(boolean, int, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb A[Catch: Exception -> 0x00c6, TRY_LEAVE, TryCatch #0 {Exception -> 0x00c6, blocks: (B:22:0x003e, B:24:0x0042, B:26:0x0046, B:28:0x004a, B:30:0x004e, B:32:0x0057, B:34:0x006e, B:36:0x0078, B:38:0x007c, B:39:0x0083, B:40:0x0086, B:42:0x0094, B:44:0x0098, B:45:0x00ad, B:46:0x00b0, B:47:0x00bb), top: B:56:0x003e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(pd4.d r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.model.r2.b(pd4.d, boolean):int");
    }

    public final void c(vn.d1 d1Var) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(this.f141285a ? pd4.e.f326675b : pd4.e.f326676c, cameraInfo);
        Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        int rotation = ((WindowManager) systemService).getDefaultDisplay().getRotation();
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
        int i17 = this.f141285a ? (360 - ((cameraInfo.orientation + i16) % v2helper.VOIP_ENC_HEIGHT_LV1)) % v2helper.VOIP_ENC_HEIGHT_LV1 : ((cameraInfo.orientation - i16) + v2helper.VOIP_ENC_HEIGHT_LV1) % v2helper.VOIP_ENC_HEIGHT_LV1;
        kotlin.jvm.internal.o.d(d1Var);
        d1Var.e(i17);
        this.f141299o = i17;
    }

    public final int d() {
        Object objM311constructorimpl;
        Camera.Parameters parametersC;
        String str;
        oh5.f0 f0Var = null;
        if (!this.f141292h) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.CaptureRender", "StartCapture: failed without open camera", null);
            this.f141287c = 1;
            return -1;
        }
        if (this.f141294j) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.CaptureRender", "StartCapture: is in capture already ", null);
            return -1;
        }
        if (this.f141302r != null) {
            try {
                vn.d1 d1Var = this.f141288d;
                kotlin.jvm.internal.o.d(d1Var);
                d1Var.i(this.f141302r);
            } catch (Exception e16) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.idkeyStat(159L, 0L, 1L, false);
                g0Var.idkeyStat(159L, 2L, 1L, false);
                this.f141287c = 1;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.CaptureRender", "StartCapture:error:" + e16, null);
            }
        }
        try {
            vn.d1 d1Var2 = this.f141288d;
            kotlin.jvm.internal.o.d(d1Var2);
            d1Var2.k();
        } catch (Exception e17) {
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.idkeyStat(159L, 0L, 1L, false);
            g0Var2.idkeyStat(159L, 2L, 1L, false);
            this.f141287c = 1;
            pd4.d dVar = this.f141293i;
            if (dVar != null) {
                kotlin.jvm.internal.o.d(dVar);
                dVar.r();
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.CaptureRender", "startPreview:error" + e17, null);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            vn.d1 d1Var3 = this.f141288d;
            if (d1Var3 != null && (parametersC = d1Var3.c()) != null && (str = parametersC.get("preview-size-values")) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.CaptureRender", "startCaptureUseSurfaceHolder: preview-size-values ".concat(str), null);
                f0Var = oh5.f0.f319900a;
            }
            objM311constructorimpl = Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.CaptureRender", "startCaptureUseSurfaceHolder: get parameters error", thM314exceptionOrNullimpl);
        }
        if (this.f141288d != null && this.f141304t) {
            vn.d1 d1Var4 = this.f141288d;
            kotlin.jvm.internal.o.d(d1Var4);
            d1Var4.g(this.f141305u);
        }
        this.f141294j = true;
        return 1;
    }

    public final void e() {
        if (this.f141294j && this.f141288d != null) {
            vn.d1 d1Var = this.f141288d;
            kotlin.jvm.internal.o.d(d1Var);
            if (!d1Var.f384766c) {
                vn.d1 d1Var2 = this.f141288d;
                kotlin.jvm.internal.o.d(d1Var2);
                d1Var2.g(null);
            }
            try {
                vn.d1 d1Var3 = this.f141288d;
                kotlin.jvm.internal.o.d(d1Var3);
                d1Var3.l();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.CaptureRender", "stopPreview:error" + e16, null);
            }
            this.f141294j = false;
        }
        if (1 == this.f141287c) {
            PermissionShowDlgEvent permissionShowDlgEvent = new PermissionShowDlgEvent();
            permissionShowDlgEvent.f51962g.f213302a = 2;
            permissionShowDlgEvent.e();
        }
        if (this.f141292h) {
            this.f141287c = 0;
            if (this.f141288d != null) {
                vn.d1 d1Var4 = this.f141288d;
                kotlin.jvm.internal.o.d(d1Var4);
                if (!d1Var4.f384766c) {
                    vn.d1 d1Var5 = this.f141288d;
                    kotlin.jvm.internal.o.d(d1Var5);
                    d1Var5.g(null);
                    vn.d1 d1Var6 = this.f141288d;
                    kotlin.jvm.internal.o.d(d1Var6);
                    d1Var6.d();
                }
            }
            this.f141288d = null;
            this.f141292h = false;
        } else if (this.f141288d != null) {
            vn.d1 d1Var7 = this.f141288d;
            kotlin.jvm.internal.o.d(d1Var7);
            if (!d1Var7.f384766c) {
                vn.d1 d1Var8 = this.f141288d;
                kotlin.jvm.internal.o.d(d1Var8);
                d1Var8.g(null);
            }
            vn.d1 d1Var9 = this.f141288d;
            kotlin.jvm.internal.o.d(d1Var9);
            d1Var9.d();
            this.f141288d = null;
            this.f141292h = false;
        }
        this.f141295k = null;
        List list = this.f141296l;
        if (list != null) {
            kotlin.jvm.internal.o.d(list);
            list.clear();
        }
        this.f141296l = null;
    }

    public final boolean f(vn.d1 d1Var, int i16, int i17) {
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
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(159L, 0L, 1L, false);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.CaptureRender", "TryPreviewSize fail:" + e16, null);
            return false;
        }
    }
}
