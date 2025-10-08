package pl2;

import ah0.v;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Looper;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.trtc.hardwareearmonitor.honor.HonorResultCode;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import kotlin.jvm.internal.o;
import rd5.t0;
import wk5.n0;

/* loaded from: classes2.dex */
public final class j implements Application.ActivityLifecycleCallbacks {

    /* renamed from: f, reason: collision with root package name */
    public static Runnable f328147f;

    /* renamed from: g, reason: collision with root package name */
    public static Future f328148g;

    /* renamed from: h, reason: collision with root package name */
    public static Future f328149h;

    /* renamed from: n, reason: collision with root package name */
    public static volatile boolean f328152n;

    /* renamed from: d, reason: collision with root package name */
    public static final j f328145d = new j();

    /* renamed from: e, reason: collision with root package name */
    public static final q3 f328146e = new q3(Looper.getMainLooper());

    /* renamed from: i, reason: collision with root package name */
    public static final CopyOnWriteArrayList f328150i = new CopyOnWriteArrayList();

    /* renamed from: m, reason: collision with root package name */
    public static final HashSet f328151m = new HashSet();

    public final Future a(final di5.a aVar, long j16, String str) {
        g0.INSTANCE.y(HonorResultCode.BLUETOOTH_HD_FB_NOT_SUPPORT, 0);
        if (j16 < 0) {
            m2.j("MicroMsg.FinderLifecycleCallback", str + " return for delayMs:" + j16, null);
            return null;
        }
        m2.j("MicroMsg.FinderLifecycleCallback", str + " delayMs:" + j16, null);
        return ((t0) t0.f344539d).j(new Runnable(aVar) { // from class: pl2.h

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f328144d;

            {
                o.g(aVar, "function");
                this.f328144d = aVar;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f328144d.invoke();
            }
        }, j16);
    }

    public final String b(Activity activity) {
        return activity.getClass().getName() + '_' + activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity p06, Bundle bundle) {
        o.g(p06, "p0");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity p06) {
        o.g(p06, "p0");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity p06) {
        o.g(p06, "p0");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity p06) {
        o.g(p06, "p0");
        b(p06);
        String simpleName = p06.getClass().getSimpleName();
        boolean z16 = (p06 instanceof MMFinderUI) || n0.y(p06.getClass().getName(), "com.tencent.mm.plugin.topstory.ui.home.TopStoryHomeUI", false) || n0.y(p06.getClass().getName(), "com.tencent.mm.plugin.topstory.ui.home.TopStoryHomeAffinityUI", false);
        m2.j("MicroMsg.FinderLifecycleCallback", "isFinder=" + z16 + ",activity=" + p06 + ",name=" + p06.getClass().getName(), null);
        if (!z16) {
            p06 = null;
        }
        if (p06 != null) {
            f328151m.add(f328145d.b(p06));
            if (f328152n) {
                return;
            }
            f328152n = true;
            ((t0) t0.f344539d).A("FINDER-BG");
            v.M("FINDER-FG", false, new b(simpleName));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity p06, Bundle p16) {
        o.g(p06, "p0");
        o.g(p16, "p1");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity p06) {
        o.g(p06, "p0");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity p06) {
        o.g(p06, "p0");
        b(p06);
        HashSet hashSet = f328151m;
        hashSet.remove(b(p06));
        String simpleName = p06.getClass().getSimpleName();
        if (f328152n && hashSet.isEmpty()) {
            f328152n = false;
            v.O("FINDER-BG", false, new c(simpleName), 600L);
        }
    }
}
