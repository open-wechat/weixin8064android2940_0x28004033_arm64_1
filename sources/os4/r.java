package os4;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import bv4.n0;
import bv4.y;
import com.tencent.mm.app.q0;
import com.tencent.mm.app.q5;
import com.tencent.mm.app.r0;
import com.tencent.mm.app.z;
import com.tencent.mm.booter.o3;
import com.tencent.mm.legacy.app.WeChatSplash;
import com.tencent.mm.minigame.s0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.xwebutil.h0;
import com.tencent.shadow.core.common.LoggerFactory;
import com.tencent.shadow.dynamic.host.HostOpenPathDelegator;
import com.tencent.tinker.entry.ApplicationLike;
import com.tencent.xweb.a3;
import com.tencent.xweb.b0;
import eo.d0;
import gg5.t0;
import java.lang.reflect.InvocationTargetException;
import of5.s;
import rd5.u;
import rg0.c2;
import v55.u0;
import zq.f2;

/* loaded from: classes11.dex */
public class r extends a {

    /* renamed from: c, reason: collision with root package name */
    public final Application f322186c;

    /* renamed from: d, reason: collision with root package name */
    public final ApplicationLike f322187d;

    /* renamed from: e, reason: collision with root package name */
    public final String f322188e;

    /* renamed from: f, reason: collision with root package name */
    public final long f322189f = System.currentTimeMillis();

    public r() {
        ApplicationLike applicationLike = z.f51270a;
        applicationLike.getApplicationStartMillisTime();
        long applicationStartElapsedTime = applicationLike.getApplicationStartElapsedTime();
        int[] iArr = ol.a.f320369a;
        c2.f345476a = applicationStartElapsedTime;
        Application application = applicationLike.getApplication();
        this.f322186c = application;
        this.f322187d = applicationLike;
        this.f322188e = u0.a(application);
    }

    @Override // os4.a
    public void c(ApplicationLike applicationLike) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean zEquals = Build.MANUFACTURER.equals("samsung");
        Application application = this.f322186c;
        if (zEquals && Build.VERSION.SDK_INT <= 24) {
            application.registerActivityLifecycleCallbacks(new fh0.d(application));
        }
        WeChatSplash.a();
        u.a(application.getApplicationContext(), new o3());
    }

    @Override // os4.a
    public void d(ApplicationLike applicationLike) {
        tg0.a.f364315b = SystemClock.elapsedRealtime();
        System.currentTimeMillis();
        f2 f2Var = f2.INSTANCE;
        r0 r0Var = r0.INSTANCE;
        Application application = this.f322186c;
        zq.h[] hVarArr = zq.g.f446837a;
        if (hVarArr[0] == null) {
            synchronized (hVarArr) {
                if (hVarArr[0] == null) {
                    zq.g.f446839c = application;
                    hVarArr[0] = f2Var;
                    zq.g.f446838b = r0Var;
                }
            }
        }
        n0.d(application, (y) q0.f51118e.b(), r0Var);
        ApplicationLike applicationLike2 = this.f322187d;
        String str = this.f322188e;
        vg0.c cVar = new vg0.c(str, application, applicationLike2);
        vg0.a aVar = cVar.f381492e;
        long j16 = this.f322189f;
        aVar.f381482a = j16;
        if (str.contains("isolated_process2")) {
            s.f319413b.i(application);
            s0 loggerFactory = s0.f65080c;
            kotlin.jvm.internal.o.g(loggerFactory, "loggerFactory");
            LoggerFactory.setILoggerFactory(loggerFactory);
            HostOpenPathDelegator.setCallback(new p(this));
            return;
        }
        a3.f204197b = j16;
        bg5.n0.f15792a = new q(this);
        t0.f247072c = h0.f201463b;
        b0.f204203a = h0.f201466e;
        Context context = cVar.f381490c;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        b3.E = context;
        application.getClassLoader();
        d0.n("stlport_shared");
        application.getClassLoader();
        d0.n("c++_shared");
        m2.j("MicroMsg.XWeb.IsolatedStartupRoutine", "is plain process. load nothing", null);
        WeChatSplash.b(cVar, null);
        q5.f51142a = null;
        q5.f51143b = "com.tencent.mm.boot";
    }
}
