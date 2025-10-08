package com.tencent.mm.sdk.platformtools;

import android.app.ActivityManager;
import java.lang.reflect.Field;

/* loaded from: classes9.dex */
public class q1 implements r1 {

    /* renamed from: a, reason: collision with root package name */
    public Field f182439a;

    public q1() {
        this.f182439a = null;
        try {
            Field declaredField = ActivityManager.RunningAppProcessInfo.class.getDeclaredField("processState");
            declaredField.setAccessible(true);
            this.f182439a = declaredField;
        } catch (Throwable th6) {
            m2.n("MicroMsg.GreenManUtil", th6, "", new Object[0]);
        }
    }
}
