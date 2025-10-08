package sl0;

import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.mm.autogen.mmdata.rpt.CameraKitMethodReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import rd5.t0;

/* loaded from: classes13.dex */
public abstract class m extends f {

    /* renamed from: q */
    public static String f357159q = "";

    /* renamed from: m */
    public final HandlerThread f357160m;

    /* renamed from: n */
    public final x0 f357161n;

    /* renamed from: o */
    public final Handler f357162o;

    /* renamed from: p */
    public final kotlinx.coroutines.sync.d f357163p = kotlinx.coroutines.sync.l.a(false, 1, null);

    static {
        ((t0) t0.f344539d).g(g.f357104d);
    }

    public m() {
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("CameraKit-Use", 10);
        this.f357160m = handlerThreadA;
        handlerThreadA.start();
        Handler handler = new Handler(handlerThreadA.getLooper());
        this.f357162o = handler;
        this.f357161n = y0.a(yk5.e.b(handler, null, 1, null));
        this.f357101i.registerDisplayListener(this, handler);
        m2.j("MicroMsg.Camera.Coroutines", "[" + hashCode() + "]CameraKit new instance,camera thread id:" + handlerThreadA.getThreadId(), null);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        l("execute", new l(runnable, null));
    }

    public q2 l(String str, di5.p block) {
        kotlin.jvm.internal.o.g(block, "block");
        m2.j("MicroMsg.Camera.Coroutines", "Launch Start[" + str + ']', null);
        return kotlinx.coroutines.l.d(this.f357161n, null, null, new j(block, str, System.currentTimeMillis(), this, null), 3, null);
    }

    public q2 m(String str, di5.p block) {
        kotlin.jvm.internal.o.g(block, "block");
        m2.j("MicroMsg.Camera.Coroutines", "SyncLaunch Start[" + str + ']', null);
        return kotlinx.coroutines.l.d(this.f357161n, null, null, new k(str, this, System.currentTimeMillis(), block, null), 3, null);
    }

    public final void o(String str, long j16) {
        if (tl0.a.f365396c) {
            CameraKitMethodReportStruct cameraKitMethodReportStruct = new CameraKitMethodReportStruct();
            cameraKitMethodReportStruct.f52835i = cameraKitMethodReportStruct.b("SessionId", String.valueOf(this.f357096d), true);
            if (str == null) {
                str = "";
            }
            cameraKitMethodReportStruct.f52830d = cameraKitMethodReportStruct.b("MethodName", str, true);
            cameraKitMethodReportStruct.f52831e = (int) j16;
            cameraKitMethodReportStruct.f52834h = cameraKitMethodReportStruct.b("CpuInfo", f357159q, true);
            cameraKitMethodReportStruct.k();
        }
    }
}
