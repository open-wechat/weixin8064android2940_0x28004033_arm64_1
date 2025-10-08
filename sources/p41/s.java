package p41;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.jsapi.audio.j3;
import com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView;
import com.tencent.mm.plugin.mmsight.api.MMSightRecordView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class s implements m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandCameraView f324187a;

    public s(AppBrandCameraView appBrandCameraView, e eVar) {
        this.f324187a = appBrandCameraView;
    }

    public static void e(s sVar, String str) {
        sVar.getClass();
        boolean zK0 = x8.K0(str);
        AppBrandCameraView appBrandCameraView = sVar.f324187a;
        if (zK0) {
            sVar.i(-1, "record file not exist", appBrandCameraView.H, str);
            return;
        }
        ((e50.i) ((f50.l) bv4.n0.c(f50.l.class))).getClass();
        sVar.f(s63.d.p(str), appBrandCameraView.H);
        sVar.i(0, "", appBrandCameraView.H, str);
    }

    @Override // p41.m
    public void a(byte[] bArr, int i16, int i17) {
        boolean z16 = this.f324187a.f75663s;
    }

    @Override // p41.m
    public void b(boolean z16) {
        m2.j("MicroMsg.AppBrandCameraView", "takePicture.", null);
        AppBrandCameraView appBrandCameraView = this.f324187a;
        if (appBrandCameraView.F == null) {
            m2.j("MicroMsg.AppBrandCameraView", "recordView is null", null);
            return;
        }
        if (appBrandCameraView.f75649J == 2) {
            m2.s("MicroMsg.AppBrandCameraView", "takePicture is recording!!", null);
            return;
        }
        if (!appBrandCameraView.K) {
            long j16 = appBrandCameraView.L;
            boolean z17 = x8.f182599a;
            if (SystemClock.elapsedRealtime() - j16 >= 300) {
                if (!appBrandCameraView.Q) {
                    m2.s("MicroMsg.AppBrandCameraView", "takePicture err, isn't init done", null);
                    AppBrandCameraView.a(appBrandCameraView, -1, null, "camera has not been initialized");
                    return;
                } else {
                    appBrandCameraView.L = SystemClock.elapsedRealtime();
                    appBrandCameraView.K = true;
                    appBrandCameraView.f75649J = 3;
                    appBrandCameraView.F.j(new n(this, z16), "on".equals(appBrandCameraView.f75657n));
                    return;
                }
            }
        }
        m2.j("MicroMsg.AppBrandCameraView", "not the right time to take picture.", null);
    }

    @Override // p41.m
    public void c() {
        long j16 = this.f324187a.M;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        if (jElapsedRealtime >= 1500) {
            j();
            return;
        }
        long j17 = 1500 - jElapsedRealtime;
        m2.j("MicroMsg.AppBrandCameraView", "stopRecord in %d ms later", Long.valueOf(j17));
        x3.i(new r(this), j17);
    }

    @Override // p41.m
    public void d(boolean z16, boolean z17) {
        m2.j("MicroMsg.AppBrandCameraView", "startRecord.", null);
        c cVar = b.f324142a;
        if (!cVar.f324143a || !cVar.f324144b) {
            m2.j("MicroMsg.AppBrandCameraMrg", "no all permission", null);
        }
        boolean z18 = cVar.f324143a && cVar.f324144b;
        AppBrandCameraView appBrandCameraView = this.f324187a;
        if (!z18) {
            co.a.makeText(appBrandCameraView.f75650d, R.string.gw7, 1).show();
            m2.s("MicroMsg.AppBrandCameraView", "no micro phone permission", null);
            h(-1, "permission");
        } else if (appBrandCameraView.f75649J == 2) {
            m2.s("MicroMsg.AppBrandCameraView", "startRecord is recording!!", null);
            h(-1, "is recording");
        } else {
            if (!appBrandCameraView.Q) {
                m2.s("MicroMsg.AppBrandCameraView", "startRecord err, isn't init done", null);
                h(-1, "camera has not been initialized");
                return;
            }
            appBrandCameraView.F.g(z16, z17);
            boolean z19 = x8.f182599a;
            appBrandCameraView.M = SystemClock.elapsedRealtime();
            appBrandCameraView.f75649J = 2;
            h(0, "");
            appBrandCameraView.l();
        }
    }

    public final boolean f(Bitmap bitmap, String str) {
        AppBrandCameraView appBrandCameraView = this.f324187a;
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                appBrandCameraView.f75667w = bitmap.getWidth();
                appBrandCameraView.f75668x = bitmap.getHeight();
                int i16 = "normal".equals(appBrandCameraView.f75658o) ? 44 : "low".equals(appBrandCameraView.f75658o) ? 25 : "original".equals(appBrandCameraView.f75658o) ? 100 : 90;
                com.tencent.mm.sdk.platformtools.x.z0(bitmap, i16, Bitmap.CompressFormat.JPEG, str, true);
                m2.j("MicroMsg.AppBrandCameraView", "bitmap filelen %s", Long.valueOf(w6.l(str)));
                m2.j("MicroMsg.AppBrandCameraView", "mQuality:%s, quality:%d", appBrandCameraView.f75658o, Integer.valueOf(i16));
                return true;
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandCameraView", "error for saveBitmapToImage %s", e16.getMessage());
            }
        }
        return false;
    }

    public final String g(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
        if (x8.K0(str)) {
            return str;
        }
        zc1.e0 e0Var = new zc1.e0();
        if (lVar.getFileSystem().createTempFileFrom(new r6(z7.a(str)), "", true, e0Var) == i1.OK) {
            return (String) e0Var.f443487a;
        }
        return null;
    }

    public final void h(int i16, String str) {
        v vVar = this.f324187a.C;
        if (vVar != null) {
            q0 q0Var = ((r0) vVar).f324186a;
            if (i16 == 0) {
                q0Var.f324180e.a(q0Var.f324181f, q0Var.f324182g.o("ok"));
            } else {
                q0Var.f324180e.a(q0Var.f324181f, q0Var.f324182g.o("fail:" + str));
            }
        }
    }

    public final void i(int i16, String str, String str2, String str3) {
        long jL;
        int i17;
        int i18;
        fo.d dVar;
        AppBrandCameraView appBrandCameraView = this.f324187a;
        if (appBrandCameraView.C != null) {
            int iRound = 0;
            if (i16 == 0) {
                int[] iArr = new int[3];
                if (w6.k(str3)) {
                    try {
                        dVar = new fo.d();
                    } catch (Throwable th6) {
                        th = th6;
                        dVar = null;
                    }
                    try {
                        dVar.setDataSource(str3);
                        iArr[0] = x8.O(dVar.extractMetadata(9), 0);
                        int iO = x8.O(dVar.extractMetadata(24), 0);
                        if (iO == 90 || iO == 270) {
                            iArr[1] = x8.O(dVar.extractMetadata(19), 0);
                            iArr[2] = x8.O(dVar.extractMetadata(18), 0);
                        } else {
                            iArr[1] = x8.O(dVar.extractMetadata(18), 0);
                            iArr[2] = x8.O(dVar.extractMetadata(19), 0);
                        }
                        try {
                            dVar.release();
                        } catch (IOException unused) {
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        if (dVar != null) {
                            try {
                                dVar.release();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } else {
                    m2.j("MicroMsg.AppBrandCameraView", "getInfoFromMetaData file isn't exist, filename: %s", str3);
                }
                iRound = (int) Math.round((iArr[0] * 1.0d) / 1000.0d);
                jL = w6.l(str3);
                i18 = iArr[1];
                i17 = iArr[2];
            } else {
                jL = 0;
                i17 = 0;
                i18 = 0;
            }
            v vVar = appBrandCameraView.C;
            String strG = g(appBrandCameraView.f75651e, str2);
            String strG2 = g(appBrandCameraView.f75651e, str3);
            q0 q0Var = ((r0) vVar).f324186a;
            if (i16 == 0) {
                HashMap map = new HashMap();
                map.put("tempThumbPath", strG);
                map.put("tempVideoPath", strG2);
                map.put("duration", Integer.valueOf(iRound));
                map.put("size", Long.valueOf(jL));
                map.put("height", Integer.valueOf(i17));
                map.put("width", Integer.valueOf(i18));
                q0Var.f324180e.a(q0Var.f324181f, q0Var.f324182g.r("ok", map));
            } else {
                q0Var.f324180e.a(q0Var.f324181f, q0Var.f324182g.o("fail:" + str));
            }
        }
        appBrandCameraView.l();
    }

    @Override // p41.m
    public void init() {
    }

    public void j() {
        m2.j("MicroMsg.AppBrandCameraView", j3.NAME, null);
        AppBrandCameraView appBrandCameraView = this.f324187a;
        MMSightRecordView mMSightRecordView = appBrandCameraView.F;
        if (mMSightRecordView == null) {
            m2.j("MicroMsg.AppBrandCameraView", "recordView is null", null);
            i(-1, "camera is null", null, null);
        } else if (appBrandCameraView.f75649J != 2) {
            m2.s("MicroMsg.AppBrandCameraView", "stopRecord is not recording!!", null);
            i(-1, "is not recording", null, null);
        } else if (appBrandCameraView.f75664t) {
            m2.j("MicroMsg.AppBrandCameraView", "recordView is IsStopping", null);
            i(-1, "is stopping", null, null);
        } else {
            appBrandCameraView.f75664t = true;
            mMSightRecordView.h(new o(this));
        }
    }

    @Override // p41.m
    public void release() {
    }
}
