package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class b3 extends zc1.a {
    @Override // zc1.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
        rq4.b.c(com.tencent.mm.sdk.platformtools.a3.f181960a);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandDebugUI$onPostCreate$56$1$1$1$1", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "java/lang/System_EXEC_", "exit", "(I)V");
        System.exit(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(obj, "com/tencent/mm/plugin/appbrand/ui/AppBrandDebugUI$onPostCreate$56$1$1$1$1", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "java/lang/System_EXEC_", "exit", "(I)V");
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }
}
