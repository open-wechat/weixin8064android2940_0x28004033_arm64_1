package com.tencent.mm.legacy.app;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.a2;

/* loaded from: classes9.dex */
public class v implements com.tencent.mm.splash.c {
    public Activity a(Activity activity) {
        boolean z16 = false;
        if (w.a(false) || activity == null) {
            return activity;
        }
        Class<?> cls = activity.getClass();
        a2 a2Var = (a2) cls.getAnnotation(a2.class);
        if (a2Var != null || cls.getSuperclass() == null ? a2Var != null : ((a2) cls.getSuperclass().getAnnotation(a2.class)) != null) {
            z16 = true;
        }
        if (!z16) {
            return activity;
        }
        m2.s("MicroMsg.PreventAccountNotReady", "this activity %s need account but account not initiated, so we need replace it with a suicide activity.", activity);
        return new SuicideHackActivity();
    }
}
