package pa0;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.TingFlutterActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import vj.v8;

@cv4.b
/* loaded from: classes9.dex */
public final class i3 extends bv4.w implements v8 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f325979d;

    /* renamed from: e, reason: collision with root package name */
    public TingFlutterActivity f325980e;

    /* renamed from: f, reason: collision with root package name */
    public Integer f325981f;

    /* renamed from: g, reason: collision with root package name */
    public final List f325982g = Collections.synchronizedList(new ArrayList());

    public i3() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        Application application = context instanceof Application ? (Application) context : null;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(new h3(this));
        }
    }

    public boolean aa() {
        Intent intent;
        TingFlutterActivity tingFlutterActivity = this.f325980e;
        if (tingFlutterActivity == null || (intent = tingFlutterActivity.getIntent()) == null) {
            return false;
        }
        return intent.getBooleanExtra("key_enter_from_float_ball", false);
    }

    public boolean da(boolean z16) {
        TingFlutterActivity tingFlutterActivity;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingFlutterActivityManagerService", "finishUtilTingFlutterActivity hasTingInstance: " + fa() + ", withFinishTingActivity: " + z16, null);
        int i16 = 0;
        if (!fa()) {
            return false;
        }
        List activityListAboveTing = this.f325982g;
        int size = activityListAboveTing.size();
        kotlin.jvm.internal.o.f(activityListAboveTing, "activityListAboveTing");
        for (Object obj : activityListAboveTing) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            Activity activity = (Activity) obj;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingFlutterActivityManagerService", "finishUtilTingFlutterActivity index: " + i16 + ", " + activity, null);
            if (activity != null) {
                activity.finish();
                if (i16 == size - 1) {
                    activity.overridePendingTransition(R.anim.f34573p, R.anim.f34736ed);
                } else if (i16 == 0) {
                    activity.overridePendingTransition(R.anim.f34727e4, R.anim.f34574q);
                } else {
                    activity.overridePendingTransition(R.anim.f34574q, R.anim.f34574q);
                }
            }
            i16 = i17;
        }
        activityListAboveTing.clear();
        if (z16 && (tingFlutterActivity = this.f325980e) != null) {
            tingFlutterActivity.finish();
        }
        return true;
    }

    public boolean fa() {
        return this.f325980e != null;
    }

    public final void ga(TingFlutterActivity tingFlutterActivity) {
        this.f325980e = tingFlutterActivity;
        this.f325981f = tingFlutterActivity != null ? Integer.valueOf(tingFlutterActivity.getTaskId()) : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingFlutterActivityManagerService", "updateCurrentTingActivityInstance instance: " + tingFlutterActivity + ", taskId: " + this.f325981f, null);
    }
}
