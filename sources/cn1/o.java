package cn1;

import an1.t;
import an1.u;
import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.hardware.display.VirtualDisplay;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.view.Surface;
import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import iw1.d0;
import iw1.e0;
import java.util.List;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.h2;
import rd5.t0;
import vn.v1;

/* loaded from: classes13.dex */
public final class o {

    /* renamed from: a */
    public ym1.b f25401a;

    /* renamed from: b */
    public MediaProjection f25402b;

    /* renamed from: c */
    public VirtualDisplay f25403c;

    /* renamed from: d */
    public int f25404d;

    /* renamed from: e */
    public Intent f25405e;

    /* renamed from: f */
    public t f25406f;

    /* renamed from: g */
    public u f25407g;

    /* renamed from: h */
    public en1.h f25408h;

    /* renamed from: i */
    public HandlerThread f25409i;

    /* renamed from: j */
    public q3 f25410j;

    /* renamed from: k */
    public boolean f25411k;

    /* renamed from: l */
    public long f25412l = -1;

    /* renamed from: m */
    public long f25413m = -1;

    /* renamed from: n */
    public long f25414n = -1;

    /* renamed from: o */
    public long f25415o = -1;

    /* renamed from: p */
    public kn1.b f25416p;

    /* renamed from: q */
    public fn1.c f25417q;

    /* renamed from: r */
    public gn1.c f25418r;

    /* renamed from: s */
    public di5.l f25419s;

    /* renamed from: t */
    public boolean f25420t;

    public static final void c(o oVar, int i16, String address, int i17, fn1.a callback) {
        m2.j("MicroMsg.ScreenCastManager", "realExecuteTcpConnect " + i16 + " connecting " + address + ':' + i17, null);
        fn1.c cVar = oVar.f25417q;
        if (cVar != null) {
            kotlin.jvm.internal.o.g(address, "address");
            kotlin.jvm.internal.o.g(callback, "callback");
            m2.j("ScreenRecord.Main", "try connect to server " + address + ':' + i17, null);
            kotlinx.coroutines.l.d(h2.f293122d, null, null, new fn1.b(address, i17, cVar, callback, null), 3, null);
        }
    }

    public final void a(Context context, ym1.b bVar) {
        this.f25408h = new en1.h(bVar.f263309b, bVar.f263310c, bVar.f263312e);
        Intent intent = this.f25405e;
        kotlin.jvm.internal.o.d(intent);
        int i16 = this.f25404d;
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.ScreenCastManager", "createMediaProjection", null);
        Object systemService = context.getSystemService("media_projection");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
        MediaProjection mediaProjection = ((MediaProjectionManager) systemService).getMediaProjection(i16, intent);
        kotlin.jvm.internal.o.d(mediaProjection);
        m2.j("MicroMsg.ScreenCastManager", "createVirtualDisplay", null);
        mediaProjection.registerCallback(new g(this), null);
        VirtualDisplay virtualDisplayCreateVirtualDisplay = mediaProjection.createVirtualDisplay("MicroMsg.ScreenCastManager", bVar.f263309b, bVar.f263310c, (int) is4.a.g(context), 16, null, null, null);
        kotlin.jvm.internal.o.d(virtualDisplayCreateVirtualDisplay);
        this.f25403c = virtualDisplayCreateVirtualDisplay;
        this.f25402b = mediaProjection;
        en1.h hVar = this.f25408h;
        if (hVar != null) {
            hVar.b(new f(this, bVar, context));
        }
    }

    public final void b() {
        List list;
        Integer num;
        List list2;
        ym1.b bVar = this.f25401a;
        int iIntValue = 0;
        if (!((bVar == null || (list2 = bVar.f437783q) == null || !(list2.isEmpty() ^ true)) ? false : true)) {
            this.f25418r = gn1.c.f254669i;
            ((t0) t0.f344539d).B(new i(this));
            return;
        }
        this.f25420t = true;
        ym1.b bVar2 = this.f25401a;
        if (bVar2 == null || (list = bVar2.f437783q) == null) {
            return;
        }
        if (bVar2 != null && (num = bVar2.f437781o) != null) {
            iIntValue = num.intValue();
        }
        f0 f0Var = new f0();
        int i16 = f0Var.f292775d;
        c(this, i16, (String) list.get(i16), iIntValue, new l(f0Var, this, list, iIntValue));
    }

    public final void d() {
        int i16;
        int iElapsedRealtime;
        boolean zNa;
        boolean zNa2;
        this.f25420t = false;
        ((t0) t0.f344539d).B(n.f25400d);
        Long lValueOf = Long.valueOf(this.f25412l);
        if (!(lValueOf.longValue() != -1)) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            int iLongValue = (int) lValueOf.longValue();
            m2.j("MicroMsg.CastReportHelper", "markVideoRenderFirstFrameCost " + iLongValue, null);
            g0.INSTANCE.m(1634, 25, 26, iLongValue, true);
        }
        Long lValueOf2 = Long.valueOf(this.f25413m);
        if (!(lValueOf2.longValue() != -1)) {
            lValueOf2 = null;
        }
        if (lValueOf2 != null) {
            lValueOf2.longValue();
            int i17 = (int) this.f25413m;
            m2.j("MicroMsg.CastReportHelper", "markVideoEncodeFrameCostAvg " + i17, null);
            g0.INSTANCE.m(1634, 22, 23, i17, true);
        }
        kn1.b bVar = this.f25416p;
        if (bVar != null) {
            bVar.f291723c = false;
            if (bVar.f291721a > 0) {
                m2.j("MicroMsg.BatteryUtils", "sum avgBattery=\uffe5avgAverageBattery} microAmpere and avg avgBattery= " + bVar.f291721a + ' ', null);
                long j16 = bVar.f291721a;
                long j17 = j16 / ((long) 1000);
                int i18 = (int) j16;
                m2.j("MicroMsg.CastReportHelper", "markBatteryCost " + i18, null);
                g0.INSTANCE.m(1634, 28, 29, i18, true);
            }
            i16 = (int) bVar.f291721a;
            q3 q3Var = bVar.f291722b;
            if (q3Var != null) {
                q3Var.removeCallbacksAndMessages(null);
            }
            q3 q3Var2 = bVar.f291722b;
            if (q3Var2 != null) {
                q3Var2.quitSafely();
            }
        } else {
            i16 = 0;
        }
        Long lValueOf3 = Long.valueOf(this.f25415o);
        if (!(lValueOf3.longValue() != -1)) {
            lValueOf3 = null;
        }
        if (lValueOf3 != null) {
            long jLongValue = lValueOf3.longValue();
            boolean z16 = x8.f182599a;
            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - jLongValue);
            m2.j("MicroMsg.CastReportHelper", "markRecordingCost " + iElapsedRealtime, null);
            g0.INSTANCE.m(1634, 31, 32, iElapsedRealtime, true);
        } else {
            iElapsedRealtime = 0;
        }
        ym1.b bVar2 = this.f25401a;
        if (bVar2 != null) {
            int i19 = bVar2.f263311d;
            int i26 = bVar2.f263310c;
            int i27 = bVar2.f263309b;
            int i28 = bVar2.f263312e;
            vn.o oVar = v1.f384945m;
            int i29 = oVar.f384878x;
            int i36 = 2;
            if (i29 != -1) {
                zNa = i29 != 1 ? i29 != 2 ? ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_finder_screec_cast_pc_use_opengl_render, true) : false : true;
            } else {
                String str = z.f182616a;
                zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_finder_screec_cast_pc_use_opengl_render, true);
            }
            int i37 = zNa ? 1 : 2;
            int i38 = oVar.f384877w;
            if (i38 != -1) {
                zNa2 = i38 != 1 ? i38 != 2 ? ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_finder_screec_cast_pc_use_async_codec, true) : false : true;
            } else {
                String str2 = z.f182616a;
                zNa2 = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_finder_screec_cast_pc_use_async_codec, true);
            }
            int i39 = zNa2 ? 1 : 2;
            int i46 = (int) this.f25412l;
            int i47 = i16;
            int i48 = (int) this.f25413m;
            int i49 = (int) this.f25414n;
            gn1.c cVar = this.f25418r;
            int i56 = cVar == null ? -1 : a.f25379a[cVar.ordinal()];
            if (i56 == 1) {
                i36 = 1;
            } else if (i56 != 2) {
                i36 = 3;
                if (i56 != 3) {
                    i36 = 4;
                    if (i56 != 4) {
                        i36 = 5;
                        if (i56 != 5) {
                            i36 = 0;
                        }
                    }
                }
            }
            m2.j("MicroMsg.CastReportHelper", "doScreenCastPcKvReport is bitrate: " + i19 + ",videoHeight : " + i26 + ",videoWidth : " + i27 + ",videoFrameRate: " + i28 + ",times: " + iElapsedRealtime + ",batteryCost : " + i47 + ",encodeStrategy : " + i37 + ",renderStrategy : " + i39 + ",firstFrameRenderCost: " + i46 + ",firstFrameEncodeCost: " + i48 + ",avgFrameRenderCost: " + i49 + ' ', null);
            g0.INSTANCE.q(22393, true, true, Integer.valueOf(i19), Integer.valueOf(i26), Integer.valueOf(i27), Integer.valueOf(i28), Integer.valueOf(iElapsedRealtime), Integer.valueOf(i47), Integer.valueOf(i37), Integer.valueOf(i39), Integer.valueOf(i46), Integer.valueOf(i48), Integer.valueOf(i49), Integer.valueOf(i36));
        }
        fn1.c cVar2 = this.f25417q;
        if (cVar2 != null) {
            cVar2.a();
        }
        q3 q3Var3 = this.f25410j;
        if (q3Var3 != null) {
            q3Var3.removeCallbacksAndMessages(null);
        }
        q3 q3Var4 = this.f25410j;
        if (q3Var4 != null) {
            q3Var4.quitSafely();
        }
        this.f25410j = null;
        HandlerThread handlerThread = this.f25409i;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        u uVar = this.f25407g;
        if (uVar != null) {
            uVar.stopRecord();
        }
        t tVar = this.f25406f;
        if (tVar != null) {
            tVar.c();
        }
        en1.h hVar = this.f25408h;
        if (hVar != null) {
            int i57 = (int) hVar.f222210o;
            m2.j("MicroMsg.CastReportHelper", "markVideoRenderFrameCostAvg " + i57, null);
            g0.INSTANCE.m(1634, 16, 17, i57, true);
            q3 q3Var5 = hVar.f222201f;
            q3Var5.removeCallbacksAndMessages(null);
            q3Var5.quitSafely();
            HandlerThread handlerThread2 = hVar.f222202g;
            if (handlerThread2 != null) {
                handlerThread2.quitSafely();
            }
            rm0.c cVar3 = hVar.f222204i;
            if (cVar3 != null) {
                cVar3.n();
            }
            en1.b bVar3 = hVar.f222203h;
            if (bVar3 != null) {
                Surface surface = bVar3.f222188e;
                if (surface != null) {
                    surface.release();
                }
                Surface surface2 = bVar3.f222187d;
                if (surface2 != null) {
                    surface2.release();
                }
                bVar3.f222187d = null;
                ImageReader imageReader = bVar3.f222186c;
                if (imageReader != null) {
                    imageReader.close();
                }
                bVar3.f222186c = null;
            }
            um0.h hVar2 = hVar.f222207l;
            if (hVar2 != null) {
                um0.i.f374260a.s(hVar2);
            }
            Surface surface3 = hVar.f222206k;
            if (surface3 != null) {
                surface3.release();
            }
            SurfaceTexture surfaceTexture = hVar.f222205j;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
            e4 e4Var = hVar.f222212q;
            e4Var.removeCallbacksAndMessages(null);
            e4Var.d();
            e4Var.quitSafely();
            Surface surface4 = hVar.f222199d;
            if (surface4 != null) {
                surface4.release();
            }
        }
        MediaProjection mediaProjection = this.f25402b;
        if (mediaProjection != null) {
            mediaProjection.stop();
        }
        VirtualDisplay virtualDisplay = this.f25403c;
        if (virtualDisplay != null) {
            virtualDisplay.release();
        }
        this.f25411k = false;
        this.f25418r = null;
    }
}
