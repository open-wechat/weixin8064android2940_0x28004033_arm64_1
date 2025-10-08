package com.tencent.tmsqmsp.oaid2;

import android.content.Context;
import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public class g0 {
    public static final boolean a() throws NoSuchMethodException, SecurityException {
        Context context = null;
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]);
            method.setAccessible(true);
            context = (Context) method.invoke(null, new Object[0]);
        } catch (Exception e16) {
            e16.toString();
        }
        if (context == null) {
            return false;
        }
        return f0.a().a(context, false);
    }

    public static String b(Context context) {
        f0 f0VarA = f0.a();
        return f0VarA.a(context.getApplicationContext(), f0VarA.f202200b);
    }

    public static String a(Context context) {
        f0 f0VarA = f0.a();
        return f0VarA.a(context.getApplicationContext(), f0VarA.f202201c);
    }
}
