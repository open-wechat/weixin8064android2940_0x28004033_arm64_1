package we1;

import android.app.Activity;
import android.util.SparseArray;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class a extends zc1.a {
    @Override // zc1.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        int iIndexOfValue;
        o.g(activity, "activity");
        SparseArray sparseArray = b.f391272b;
        if (sparseArray.size() > 0 && (iIndexOfValue = sparseArray.indexOfValue(activity)) >= 0) {
            sparseArray.removeAt(iIndexOfValue);
        }
    }
}
