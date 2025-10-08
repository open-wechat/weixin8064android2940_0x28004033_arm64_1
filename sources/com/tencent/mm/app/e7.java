package com.tencent.mm.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes9.dex */
public class e7 implements com.tencent.mm.splash.f {
    public boolean a(Context context, Activity activity, Intent intent, int i16, Bundle bundle) {
        boolean z16;
        String className = (intent == null || intent.getComponent() == null) ? "" : intent.getComponent().getClassName();
        List list = oq4.l.f321457a;
        kotlin.jvm.internal.o.f(list, "getInterceptors(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            if (((oq4.i) it.next()).b(context, className, intent, 0, null)) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            return true;
        }
        Iterator it5 = ((CopyOnWriteArrayList) oq4.l.f321458b).iterator();
        while (it5.hasNext()) {
            if (((oq4.j) it5.next()).a(context, activity, intent, i16, bundle)) {
                return true;
            }
        }
        return false;
    }
}
