package com.tencent.mm.plugin.appbrand;

import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class v implements Runnable {
    public v(p pVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/AppBrandCommand$6", "run", "()V", "java/lang/System_EXEC_", "exit", "(I)V");
        System.exit(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(obj, "com/tencent/mm/plugin/appbrand/AppBrandCommand$6", "run", "()V", "java/lang/System_EXEC_", "exit", "(I)V");
    }
}
