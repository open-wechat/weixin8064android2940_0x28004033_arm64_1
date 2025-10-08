package gk2;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.z0;
import th5.m;

/* loaded from: classes9.dex */
public final class b implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d */
    public final /* synthetic */ e f247890d;

    public b(e eVar) {
        this.f247890d = eVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        o.g(activity, "activity");
        if (activity instanceof MMFragmentActivity) {
            MMFragmentActivity mMFragmentActivity = (MMFragmentActivity) activity;
            e eVar = this.f247890d;
            eVar.getClass();
            int iHashCode = mMFragmentActivity.hashCode();
            Integer num = (Integer) eVar.f247897b.get(Integer.valueOf(iHashCode));
            if (num == null) {
                num = 0;
            }
            if (num.intValue() <= 0) {
                d dVar = new d(mMFragmentActivity, eVar, iHashCode, null);
                l.c(eVar.f247896a, m.f364638d, z0.DEFAULT, dVar);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        o.g(activity, "activity");
        int iHashCode = activity.hashCode();
        ConcurrentHashMap concurrentHashMap = this.f247890d.f247897b;
        concurrentHashMap.remove(Integer.valueOf(iHashCode));
        m2.j("FinderJumpDataManager", "[clearTaskId] activityId=" + iHashCode + ", taskIdMap.size=" + concurrentHashMap.size(), null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        jz jzVar;
        o.g(activity, "activity");
        e eVar = this.f247890d;
        eVar.getClass();
        int iHashCode = activity.hashCode();
        Integer num = (Integer) eVar.f247897b.get(Integer.valueOf(iHashCode));
        if (num == null) {
            return;
        }
        int iIntValue = num.intValue();
        ConcurrentHashMap concurrentHashMap = eVar.f247898c;
        a aVar = (a) concurrentHashMap.get(Integer.valueOf(iIntValue));
        if (aVar == null || aVar.f247889b != iHashCode) {
            return;
        }
        concurrentHashMap.remove(Integer.valueOf(iIntValue));
        HashMap map = eVar.f247899d;
        if (((f) map.get(Integer.valueOf(iHashCode))) != null) {
            if (activity instanceof MMFragmentActivity) {
                jzVar = (jz) z.f207384a.a((AppCompatActivity) activity).a(jz.class);
            } else {
                jzVar = null;
            }
            if (jzVar != null) {
                jzVar.f126855z = "";
            }
            m2.j("Finder.FinderCommonFeatureService", "[onClear] jumpInfo", null);
        }
        map.remove(Integer.valueOf(iHashCode));
        m2.j("FinderJumpDataManager", "[clearIds] activityId=" + iHashCode + ", sourceId=" + aVar.f247888a + " jumpDataMap.size=" + concurrentHashMap.size(), null);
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
    }
}
