package te1;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.launching.sc;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.c3;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.l5;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import rd5.t0;

/* loaded from: classes13.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public static final t f363833a = new t();

    /* renamed from: b, reason: collision with root package name */
    public static ue1.m f363834b;

    /* renamed from: c, reason: collision with root package name */
    public static f f363835c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f363836d;

    /* renamed from: e, reason: collision with root package name */
    public static Runnable f363837e;

    /* renamed from: f, reason: collision with root package name */
    public static l5 f363838f;

    /* renamed from: g, reason: collision with root package name */
    public static final vw.i f363839g;

    static {
        com.tencent.mm.app.x.INSTANCE.a(new e());
        ((uw.e) ((vw.e) n0.c(vw.e.class))).getClass();
        f363839g = new c3();
    }

    public final void a(Context context, String appId, String enterPath, int i16, long j16, sc scVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(enterPath, "enterPath");
        f(new h(j16, appId, enterPath, i16, scVar, context));
    }

    public final void b(Context context, boolean z16) {
        f fVar = f363835c;
        if (fVar != null) {
            long j16 = fVar.f363812k;
            String roomId = fVar.f363803b;
            kotlin.jvm.internal.o.g(roomId, "roomId");
            String appId = fVar.f363802a;
            kotlin.jvm.internal.o.g(appId, "appId");
            g0.INSTANCE.c(28142, roomId, 6, appId, Long.valueOf(fVar.f363811j), Long.valueOf(j16));
            f363833a.a(context, fVar.f363802a, z16 ? fVar.f363805d : fVar.f363804c, fVar.f363806e, fVar.f363807f, null);
        }
    }

    public final void c() {
        f(n.f363826d);
    }

    public final void d() {
        f(p.f363828d);
        vw.i iVar = f363839g;
        if (iVar != null) {
            c3 c3Var = (c3) iVar;
            c3Var.f90449a = null;
            c3Var.b();
        }
    }

    public final void e(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, str);
        bundle.putBoolean("isVideoCall", true);
        bundle.putBoolean("isOutCall", false);
        ((tl3.u) ((tl3.j) n0.c(tl3.j.class))).ma(tl3.i.WMPF_CALL_IN, bundle);
    }

    public final void f(Runnable runnable) {
        if (kotlin.jvm.internal.o.b(Looper.myLooper(), Looper.getMainLooper())) {
            runnable.run();
        } else {
            ((t0) t0.f344539d).B(runnable);
        }
    }
}
