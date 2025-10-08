package ac2;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b extends com.tencent.mm.app.e {
    @Override // com.tencent.mm.app.e, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        o.g(activity, "activity");
        if (c.f2368c) {
            String simpleName = activity.getClass().getSimpleName();
            ((ArrayList) c.f2367b).add(simpleName);
            m2.j("ExitLiveEventRecorder", "#onActivityCreated name=".concat(simpleName), null);
        }
    }
}
