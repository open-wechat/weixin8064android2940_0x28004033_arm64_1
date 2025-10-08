package com.tencent.mm.ui.chatting.manager;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.tencent.mm.app.h6;
import com.tencent.mm.sdk.platformtools.m2;
import wk5.n0;

/* loaded from: classes.dex */
public final class a implements h6 {
    @Override // com.tencent.mm.app.h6
    public void onActivityCreated(Activity activity, Bundle bundle) throws PackageManager.NameNotFoundException {
        kotlin.jvm.internal.o.g(activity, "activity");
        m2.j("MicroMsg.ActivityStatusManager", "onActivityCreate[" + activity.getClass().getName() + "][" + h.f189734a.e(activity) + ']', null);
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityDestroyed(Activity activity) throws PackageManager.NameNotFoundException {
        kotlin.jvm.internal.o.g(activity, "activity");
        m2.j("MicroMsg.ActivityStatusManager", "onActivityDestroy[" + activity.getClass().getName() + "][" + h.f189734a.e(activity) + ']', null);
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityPaused(Activity activity) throws PackageManager.NameNotFoundException {
        kotlin.jvm.internal.o.g(activity, "activity");
        h hVar = h.f189734a;
        m2.j("MicroMsg.ActivityStatusManager", "onActivityPaused[" + activity.getClass().getName() + "][" + hVar.e(activity) + ']', null);
        if (!n0.K(r1)) {
            hVar.g("MMKVKey_ResumedActivity", activity);
        }
        m2.j("MicroMsg.ActivityStatusManager", "[onActivityPaused] getResumedActivities:".concat(ph5.n0.e0(hVar.c(), ";", null, null, 0, null, d.f189730d, 30, null)), null);
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityResumed(Activity activity) throws PackageManager.NameNotFoundException {
        kotlin.jvm.internal.o.g(activity, "activity");
        h hVar = h.f189734a;
        m2.j("MicroMsg.ActivityStatusManager", "onActivityResumed[" + activity.getClass().getName() + "][" + hVar.e(activity) + ']', null);
        if (!n0.K(r1)) {
            hVar.a("MMKVKey_ResumedActivity", activity);
        }
        m2.j("MicroMsg.ActivityStatusManager", "[onActivityResumed] getResumedActivities:".concat(ph5.n0.e0(hVar.c(), ";", null, null, 0, null, e.f189731d, 30, null)), null);
    }

    @Override // com.tencent.mm.app.h6
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(bundle, "bundle");
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityStarted(Activity activity) throws PackageManager.NameNotFoundException {
        kotlin.jvm.internal.o.g(activity, "activity");
        h hVar = h.f189734a;
        ((oh5.n) h.f189736c).getValue();
        m2.j("MicroMsg.ActivityStatusManager", "onActivityStarted[" + activity.getClass().getName() + "][" + hVar.e(activity) + ']', null);
        if (!n0.K(r1)) {
            hVar.a("MMKVKey_StartedActivity", activity);
        }
        m2.j("MicroMsg.ActivityStatusManager", "[onActivityStarted] getStartedActivities:".concat(ph5.n0.e0(hVar.d(), ";", null, null, 0, null, f.f189732d, 30, null)), null);
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityStopped(Activity activity) throws PackageManager.NameNotFoundException {
        kotlin.jvm.internal.o.g(activity, "activity");
        h hVar = h.f189734a;
        m2.j("MicroMsg.ActivityStatusManager", "onActivityStopped[" + activity.getClass().getName() + "][" + hVar.e(activity) + ']', null);
        if (!n0.K(r1)) {
            hVar.g("MMKVKey_StartedActivity", activity);
        }
        m2.j("MicroMsg.ActivityStatusManager", "[onActivityStopped] getStartedActivities:".concat(ph5.n0.e0(hVar.d(), ";", null, null, 0, null, g.f189733d, 30, null)), null);
    }
}
