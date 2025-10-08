package g05;

import android.app.Activity;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class b {
    public void a(Activity activity, Bundle bundle) {
        o.g(activity, "activity");
        ArrayList arrayListA = e.a(e.f234759a);
        if (arrayListA != null) {
            Iterator it = arrayListA.iterator();
            while (it.hasNext()) {
                ((d05.a) it.next()).onActivityPostCreated(activity, bundle);
            }
        }
    }

    public void b(Activity activity) {
        o.g(activity, "activity");
        ArrayList arrayListA = e.a(e.f234759a);
        if (arrayListA != null) {
            Iterator it = arrayListA.iterator();
            while (it.hasNext()) {
                ((d05.a) it.next()).onActivityPostDestroyed(activity);
            }
        }
    }

    public void c(Activity activity, Bundle bundle) {
        o.g(activity, "activity");
        ArrayList arrayListA = e.a(e.f234759a);
        if (arrayListA != null) {
            Iterator it = arrayListA.iterator();
            while (it.hasNext()) {
                ((d05.a) it.next()).onActivityPreCreated(activity, bundle);
            }
        }
    }

    public void d(Activity activity) {
        o.g(activity, "activity");
        ArrayList arrayListA = e.a(e.f234759a);
        if (arrayListA != null) {
            Iterator it = arrayListA.iterator();
            while (it.hasNext()) {
                ((d05.a) it.next()).onActivityPreDestroyed(activity);
            }
        }
    }
}
