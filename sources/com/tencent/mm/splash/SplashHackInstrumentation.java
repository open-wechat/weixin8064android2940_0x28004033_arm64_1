package com.tencent.mm.splash;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import com.tencent.mm.app.e7;
import com.tencent.mm.ui.oj;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
class SplashHackInstrumentation extends Instrumentation {

    /* renamed from: a */
    public final Instrumentation f183152a;

    /* renamed from: b */
    public MethodHandle f183153b;

    /* renamed from: c */
    public Method f183154c;

    public SplashHackInstrumentation(Instrumentation instrumentation) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        this.f183152a = instrumentation;
        Field[] declaredFields = Instrumentation.class.getDeclaredFields();
        for (int i16 = 0; i16 < declaredFields.length; i16++) {
            declaredFields[i16].setAccessible(true);
            declaredFields[i16].set(this, declaredFields[i16].get(this.f183152a));
        }
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, Activity activity, Intent intent, int i16, Bundle bundle) throws Throwable {
        try {
            f fVar = j.f183171o;
            if (fVar != null && ((e7) fVar).a(context, activity, intent, i16, bundle)) {
                return null;
            }
            if (!(j.f183170n != null ? oj.t0() : false) || Build.VERSION.SDK_INT < 26) {
                j.d("WxSplash.SplashHackInstrumentation", "execStartActivity use method.invoke", new Object[0]);
                if (this.f183154c == null) {
                    this.f183154c = Instrumentation.class.getDeclaredMethod("execStartActivity", Context.class, IBinder.class, IBinder.class, Activity.class, Intent.class, Integer.TYPE, Bundle.class);
                }
                Object objInvoke = this.f183154c.invoke(this.f183152a, context, iBinder, iBinder2, activity, intent, Integer.valueOf(i16), bundle);
                if (objInvoke == null) {
                    return null;
                }
                return (Instrumentation.ActivityResult) objInvoke;
            }
            j.d("WxSplash.SplashHackInstrumentation", "execStartActivity use methodHandle", new Object[0]);
            if (this.f183153b == null) {
                this.f183153b = MethodHandles.lookup().findSpecial(Instrumentation.class, "execStartActivity", MethodType.methodType(Instrumentation.ActivityResult.class, Context.class, IBinder.class, IBinder.class, Activity.class, Intent.class, Integer.TYPE, Bundle.class), SplashHackInstrumentation.class);
            }
            Object objInvokeWithArguments = this.f183153b.invokeWithArguments(this, context, iBinder, iBinder2, activity, intent, Integer.valueOf(i16), bundle);
            if (objInvokeWithArguments == null) {
                return null;
            }
            return (Instrumentation.ActivityResult) objInvokeWithArguments;
        } catch (InvocationTargetException e16) {
            j.d("WxSplash.SplashHackInstrumentation", "Guard ignore throwableL " + e16.getMessage(), new Object[0]);
            throw e16.getTargetException();
        } catch (Throwable th6) {
            j.d("WxSplash.SplashHackInstrumentation", "Guard invoke Error" + th6.getMessage(), new Object[0]);
            throw th6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0084  */
    @Override // android.app.Instrumentation
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.app.Activity newActivity(java.lang.ClassLoader r11, java.lang.String r12, android.content.Intent r13) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.ClassNotFoundException {
        /*
            r10 = this;
            com.tencent.mm.splash.e r0 = com.tencent.mm.splash.j.f183163g
            r1 = 0
            r2 = 1
            java.lang.String r3 = "com.tencent.mm.ui.LauncherUI"
            if (r0 == 0) goto L1f
            r0 = 512(0x200, float:7.17E-43)
            boolean r0 = ol.a.a(r0)
            if (r0 == 0) goto L1f
            boolean r0 = r3.equals(r12)
            if (r0 == 0) goto L1f
            ol.a.f320391w = r2
            java.lang.String r0 = "MicroMsg.BlinkStartup"
            java.lang.String r4 = "report this time"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r4, r1)
        L1f:
            boolean r0 = com.tencent.mm.splash.j.f183165i
            r4 = 0
            java.lang.String r5 = "WxSplash.SplashHackInstrumentation"
            if (r0 == 0) goto L99
            java.lang.Class r0 = com.tencent.mm.splash.j.f183172p
            java.lang.String r0 = r0.getCanonicalName()
            boolean r0 = r0.equals(r12)
            if (r0 != 0) goto L99
            java.util.Set r0 = com.tencent.mm.splash.j.f183173q
            java.util.HashSet r0 = (java.util.HashSet) r0
            boolean r0 = r0.contains(r12)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r6 = new java.lang.Object[]{r12, r6}
            java.lang.String r7 = "WxSplash.Splash"
            java.lang.String r8 = "ignore activity %s ?, %s"
            com.tencent.mm.splash.j.d(r7, r8, r6)
            if (r0 != 0) goto L99
            com.tencent.mm.splash.SplashHackActivity r11 = new com.tencent.mm.splash.SplashHackActivity
            com.tencent.mm.splash.b r13 = com.tencent.mm.splash.j.f183170n
            com.tencent.mm.legacy.app.z r13 = (com.tencent.mm.legacy.app.z) r13
            r13.getClass()
            java.lang.String r13 = "WxSplash.WeChatSplash"
            boolean r0 = r12.equals(r3)
            if (r0 == 0) goto L84
            boolean r2 = com.tencent.mm.ui.oj.R()     // Catch: java.lang.Throwable -> L77
            if (r2 != 0) goto L6e
            boolean r2 = com.tencent.mm.ui.oj.T()     // Catch: java.lang.Throwable -> L77
            if (r2 != 0) goto L6e
            boolean r2 = com.tencent.mm.ui.oj.S()     // Catch: java.lang.Throwable -> L77
            if (r2 == 0) goto L84
        L6e:
            java.lang.String r0 = "Disable replay mode."
            com.tencent.mm.sdk.platformtools.m2.j(r13, r0, r1)     // Catch: java.lang.Throwable -> L74
            goto L85
        L74:
            r0 = move-exception
            r1 = r4
            goto L7b
        L77:
            r1 = move-exception
            r9 = r1
            r1 = r0
            r0 = r9
        L7b:
            java.lang.String r2 = ""
            java.lang.Object[] r3 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r13, r0, r2, r3)
            r4 = r1
            goto L85
        L84:
            r4 = r0
        L85:
            r11.<init>(r4)
            r11.f183150d = r12
            java.lang.String r13 = "new splash hack activity. replace activity %s"
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            com.tencent.mm.splash.j.d(r5, r13, r12)
            java.util.ArrayList r12 = com.tencent.mm.splash.j.f183157a
            r12.add(r11)
            return r11
        L99:
            android.app.Activity r11 = super.newActivity(r11, r12, r13)
            com.tencent.mm.splash.c r0 = com.tencent.mm.splash.j.f183162f
            if (r0 == 0) goto Lb3
            com.tencent.mm.legacy.app.v r0 = (com.tencent.mm.legacy.app.v) r0
            android.app.Activity r0 = r0.a(r11)
            if (r0 == r11) goto Lb3
            java.lang.String r11 = "Activity %s is intercepted by %s."
            java.lang.Object[] r12 = new java.lang.Object[]{r12, r0}
            com.tencent.mm.splash.j.d(r5, r11, r12)
            r11 = r0
        Lb3:
            boolean r12 = com.tencent.mm.splash.p.f183184i
            if (r12 == 0) goto Lc3
            java.lang.String r12 = "processing relaunch activity."
            java.lang.Object[] r0 = new java.lang.Object[r4]
            com.tencent.mm.splash.j.d(r5, r12, r0)
            java.lang.String r12 = "splash-hack-activity-recreate"
            r13.putExtra(r12, r2)
        Lc3:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.splash.SplashHackInstrumentation.newActivity(java.lang.ClassLoader, java.lang.String, android.content.Intent):android.app.Activity");
    }
}
