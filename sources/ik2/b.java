package ik2;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.o;
import nt0.kc;
import pp2.k9;
import wq4.al2;

/* loaded from: classes9.dex */
public final class b implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d */
    public final /* synthetic */ d f270567d;

    public b(d dVar) {
        this.f270567d = dVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        o.g(activity, "activity");
        String name = activity.getClass().getName();
        d dVar = this.f270567d;
        if (dVar.a(activity) > 0) {
            ConcurrentHashMap concurrentHashMap = dVar.f270570a;
            a aVar = (a) concurrentHashMap.get(name);
            if (aVar != null) {
                aVar.f270565c = kc.c();
                dVar.b(name, aVar, "onDestroy");
            }
            m0.c(concurrentHashMap).remove(name);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        o.g(activity, "activity");
        String name = activity.getClass().getName();
        d dVar = this.f270567d;
        if (dVar.f270570a.contains(name)) {
            return;
        }
        if (dVar.a(activity) > 0) {
            long jC = kc.c();
            z zVar = z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) ((k9) zVar.a((AppCompatActivity) activity).c(k9.class))).J3();
            int iA = dVar.a(activity);
            dVar.f270570a.put(name, new a(iA, jC, 0L, al2VarJ3, 4, null));
            m2.j("FinderProcessOutReporter", "onActivityResumed activity:" + name + " processId:" + iA + " inTime:" + jC, null);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        o.g(activity, "activity");
        o.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        o.g(activity, "activity");
        String name = activity.getClass().getName();
        if (activity.isFinishing()) {
            d dVar = this.f270567d;
            if (dVar.a(activity) > 0) {
                ConcurrentHashMap concurrentHashMap = dVar.f270570a;
                a aVar = (a) concurrentHashMap.get(name);
                if (aVar != null) {
                    aVar.f270565c = kc.c();
                    dVar.b(name, aVar, "onStop");
                }
                m0.c(concurrentHashMap).remove(name);
            }
        }
    }
}
