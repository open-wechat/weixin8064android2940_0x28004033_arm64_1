package u3;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public abstract class b {
    public static void a(Context context, Intent[] intentArr, Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(bundle);
        arrayList.add(intentArr);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "androidx/core/content/ContextCompat$Api16Impl", "startActivities", "(Landroid/content/Context;[Landroid/content/Intent;Landroid/os/Bundle;)V", "Undefined", "startActivities", "([Landroid/content/Intent;Landroid/os/Bundle;)V");
        context.startActivities((Intent[]) arrayList.get(0), (Bundle) arrayList.get(1));
        ie0.a.f(context, "androidx/core/content/ContextCompat$Api16Impl", "startActivities", "(Landroid/content/Context;[Landroid/content/Intent;Landroid/os/Bundle;)V", "Undefined", "startActivities", "([Landroid/content/Intent;Landroid/os/Bundle;)V");
    }

    public static void b(Context context, Intent intent, Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(bundle);
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "androidx/core/content/ContextCompat$Api16Impl", "startActivity", "(Landroid/content/Context;Landroid/content/Intent;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
        context.startActivity((Intent) arrayList.get(0), (Bundle) arrayList.get(1));
        ie0.a.f(context, "androidx/core/content/ContextCompat$Api16Impl", "startActivity", "(Landroid/content/Context;Landroid/content/Intent;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
    }
}
