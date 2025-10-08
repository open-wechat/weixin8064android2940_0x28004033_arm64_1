package ht;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.tencent.mm.plugin.audio.BizAudioFlutterActivity;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes9.dex */
public final class e implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d */
    public final /* synthetic */ f f264719d;

    public e(f fVar) {
        this.f264719d = fVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
        boolean z16 = activity instanceof BizAudioFlutterActivity;
        f fVar = this.f264719d;
        if (z16) {
            activity.toString();
            fVar.aa((BizAudioFlutterActivity) activity);
            return;
        }
        if (fVar.f264722d != null) {
            StringBuilder sb6 = new StringBuilder("onActivityCreated activity: ");
            sb6.append(activity);
            sb6.append(", taskId: ");
            sb6.append(activity.getTaskId());
            sb6.append(", currentBizAudioTaskId: ");
            sb6.append(fVar.f264723e);
            sb6.append(", activityListAboveBizAudio.size: ");
            List list = fVar.f264724f;
            sb6.append(list.size());
            m2.j("MicroMsg.BizAudioFlutterActivityManagerService", sb6.toString(), null);
            Integer num = fVar.f264723e;
            int taskId = activity.getTaskId();
            if (num != null && num.intValue() == taskId) {
                list.add(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        f fVar = this.f264719d;
        if (!kotlin.jvm.internal.o.b(activity, fVar.f264722d)) {
            fVar.f264724f.remove(activity);
            return;
        }
        m2.j("MicroMsg.BizAudioFlutterActivityManagerService", "onActivityDestroyed BizAudioFlutterActivity destroy: " + activity, null);
        fVar.aa(null);
        fVar.f264724f.clear();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }
}
