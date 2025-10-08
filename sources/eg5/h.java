package eg5;

import com.tencent.xweb.updater.XWebAutoUpdateWorker;
import gg5.w3;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes11.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static long f221251a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f221252b;

    /* renamed from: c, reason: collision with root package name */
    public static AtomicBoolean f221253c;

    public static synchronized void a(boolean z16) {
        w3.f("XWebAutoUpdater", "enableAutoCheckUpdate, flag:" + z16);
        AtomicBoolean atomicBoolean = f221253c;
        if (atomicBoolean == null) {
            f221253c = new AtomicBoolean(z16);
        } else {
            if (atomicBoolean.get() == z16) {
                w3.f("XWebAutoUpdater", "enableAutoCheckUpdate, flag not changed");
                return;
            }
            f221253c.set(z16);
        }
        if (f221253c.get()) {
            b();
        } else {
            c();
        }
    }

    public static synchronized void b() {
        boolean z16;
        if (!XWalkEnvironment.p()) {
            w3.g("XWebAutoUpdater", "startAutoCheckUpdate, xweb environment not inited");
            return;
        }
        try {
            u5.w.c(XWalkEnvironment.f321769c);
            z16 = true;
        } catch (Exception e16) {
            w3.d("XWebAutoUpdater", "checkWorkManagerInit error", e16);
            z16 = false;
        }
        if (!z16) {
            w3.g("XWebAutoUpdater", "startAutoCheckUpdate, work manager not init");
            return;
        }
        long jL = gg5.m0.l();
        if (f221251a == jL) {
            w3.f("XWebAutoUpdater", "startAutoCheckUpdate, timeThreshold not changed");
            return;
        }
        f221251a = jL;
        w3.f("XWebAutoUpdater", "startAutoCheckUpdate, timeThreshold:" + jL);
        long j16 = jL + 600000;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        new u5.h(u5.w.c(XWalkEnvironment.f321769c), "auto_check_update", t5.n.REPLACE, Collections.singletonList((t5.m0) ((t5.l0) new t5.l0(XWebAutoUpdateWorker.class, j16, timeUnit).d(j16, timeUnit)).a()), null).a();
        f221252b = true;
    }

    public static synchronized void c() {
        boolean z16;
        if (!XWalkEnvironment.p()) {
            w3.g("XWebAutoUpdater", "stopAutoCheckUpdate, xweb environment not inited");
            return;
        }
        try {
            u5.w.c(XWalkEnvironment.f321769c);
            z16 = true;
        } catch (Exception e16) {
            w3.d("XWebAutoUpdater", "checkWorkManagerInit error", e16);
            z16 = false;
        }
        if (!z16) {
            w3.g("XWebAutoUpdater", "stopAutoCheckUpdate, work manager not init");
            return;
        }
        w3.f("XWebAutoUpdater", "stopAutoCheckUpdate");
        u5.w wVarC = u5.w.c(XWalkEnvironment.f321769c);
        ((f6.c) wVarC.f369967d).a(new d6.c(wVarC, "auto_check_update", true));
        f221252b = false;
    }
}
