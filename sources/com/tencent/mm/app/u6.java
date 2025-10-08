package com.tencent.mm.app;

import android.content.Context;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public abstract class u6 {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f51216a = new AtomicInteger(0);

    /* renamed from: b, reason: collision with root package name */
    public static Object f51217b;

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cc A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(java.lang.String r8) {
        /*
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r1 = "activity"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            r1 = 0
            if (r0 != 0) goto Le
            return r1
        Le:
            java.util.List r0 = r0.getRunningAppProcesses()
            if (r0 != 0) goto L15
            return r1
        L15:
            r2 = 100
            int[] r2 = new int[]{r2}
            r3 = 300(0x12c, float:4.2E-43)
            r4 = 125(0x7d, float:1.75E-43)
            int[] r3 = new int[]{r3, r4}
            r4 = 1
            r5 = 2
            int[] r5 = new int[]{r4, r5}
            java.util.Iterator r0 = r0.iterator()
        L2d:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto Lcd
            java.lang.Object r6 = r0.next()
            android.app.ActivityManager$RunningAppProcessInfo r6 = (android.app.ActivityManager.RunningAppProcessInfo) r6
            java.lang.String r7 = r6.processName
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto L2d
            int r8 = r6.importance
            boolean r8 = xn.a.a(r2, r8)
            java.lang.String r0 = "MicroMsg.ToolsProcessLocker"
            if (r8 != 0) goto Lb0
            int r8 = r6.importance
            boolean r8 = xn.a.a(r3, r8)
            if (r8 == 0) goto La5
            java.lang.Object r8 = com.tencent.mm.app.u6.f51217b     // Catch: java.lang.Throwable -> L98
            if (r8 != 0) goto La2
            android.content.Context r8 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Throwable -> L98
            java.lang.Object r8 = c(r8)     // Catch: java.lang.Throwable -> L98
            com.tencent.mm.app.u6.f51217b = r8     // Catch: java.lang.Throwable -> L98
            hn5.b r8 = hn5.b.h(r8)     // Catch: java.lang.Throwable -> L98
            java.lang.String r2 = "mServices"
            java.lang.reflect.Field r2 = r8.e(r2)     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> L98
            r2.getType()     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> L98
            java.lang.Object r8 = r8.f263458b     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> L98
            java.lang.Object r8 = r2.get(r8)     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> L98
            android.util.ArrayMap r8 = (android.util.ArrayMap) r8     // Catch: java.lang.Throwable -> L98
            int r2 = r8.size()     // Catch: java.lang.Throwable -> L98
            if (r2 > 0) goto L7b
            goto L8f
        L7b:
            int r2 = r8.size()     // Catch: java.lang.Throwable -> L98
            if (r2 != r4) goto La2
            java.util.Collection r8 = r8.values()     // Catch: java.lang.Throwable -> L98
            java.lang.Object[] r8 = r8.toArray()     // Catch: java.lang.Throwable -> L98
            r8 = r8[r1]     // Catch: java.lang.Throwable -> L98
            boolean r8 = r8 instanceof com.tencent.mm.ipcinvoker.BaseIPCService     // Catch: java.lang.Throwable -> L98
            if (r8 == 0) goto La2
        L8f:
            r8 = r4
            goto La3
        L91:
            r8 = move-exception
            hn5.c r2 = new hn5.c     // Catch: java.lang.Throwable -> L98
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L98
            throw r2     // Catch: java.lang.Throwable -> L98
        L98:
            r8 = move-exception
            java.lang.String r2 = "skipServiceConditionIfOnlyIPCServiceAlive, hack ActivityThread_mServices e=%s"
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r8)
        La2:
            r8 = r1
        La3:
            if (r8 == 0) goto Lb0
        La5:
            int r8 = r6.importanceReasonCode
            boolean r8 = xn.a.a(r5, r8)
            if (r8 == 0) goto Lae
            goto Lb0
        Lae:
            r8 = r1
            goto Lb1
        Lb0:
            r8 = r4
        Lb1:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r8)
            int r3 = r6.importance
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r5 = r6.importanceReasonCode
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r5}
            java.lang.String r3 = "hasRunningServicesOrProviders:%b %d %d"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r3, r2)
            if (r8 == 0) goto Lcd
            return r4
        Lcd:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.app.u6.a(java.lang.String):boolean");
    }

    public static boolean b() {
        return f51216a.get() > 0 || a(((vg0.c) rg0.j1.p().a()).f381488a);
    }

    public static Object c(Context context) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
        method.setAccessible(true);
        Object objInvoke = method.invoke(null, new Object[0]);
        if (objInvoke != null) {
            return objInvoke;
        }
        Field field = context.getClass().getField("mLoadedApk");
        field.setAccessible(true);
        Object obj = field.get(context);
        Field declaredField = obj.getClass().getDeclaredField("mActivityThread");
        declaredField.setAccessible(true);
        return declaredField.get(obj);
    }
}
