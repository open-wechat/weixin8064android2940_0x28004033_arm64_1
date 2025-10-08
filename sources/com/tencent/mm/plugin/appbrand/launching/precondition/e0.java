package com.tencent.mm.plugin.appbrand.launching.precondition;

import android.R;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.view.View;
import bv4.n0;
import com.tencent.luggage.sdk.launching.ActivityStarterIpcDelegate;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.mm.modelappbrand.LaunchParamsOptional;
import com.tencent.mm.plugin.appbrand.api.WeAppOpenDeclarePromptBundle;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI;
import com.tencent.mm.plugin.appbrand.launching.dd;
import com.tencent.mm.plugin.appbrand.launching.g5;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import com.tencent.mm.plugin.appbrand.report.quality.u1;
import com.tencent.mm.plugin.appbrand.report.y2;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.mm.plugin.appbrand.task.s0;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import nt0.b2;

/* loaded from: classes8.dex */
public final class e0 extends com.tencent.mm.plugin.appbrand.launching.a {
    public static void e(Intent intent, Activity activity) {
        try {
            intent.putExtra("extra_from_activity_status_bar_color", activity.getWindow().getStatusBarColor());
            intent.putExtra("extra_from_activity_navigation_bar_color", activity.getWindow().getNavigationBarColor());
            intent.putExtra("extra_from_activity_window_attributes", activity.getWindow().getAttributes());
        } catch (NullPointerException unused) {
        }
    }

    public static String f(LaunchParcel launchParcel) {
        return (String) je.g.a(String.format(Locale.ENGLISH, "tryGetAppId(%s, %s)", launchParcel.f80015d, launchParcel.f80016e), new g0(launchParcel));
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.a
    public boolean d(Context context, final LaunchParcel launchParcel) throws IllegalAccessException, PendingIntent.CanceledException, IllegalArgumentException, InvocationTargetException {
        boolean zC;
        com.tencent.luggage.sdk.processes.s sVarC;
        final String strF = f(launchParcel);
        final String strF2 = com.tencent.mm.plugin.appbrand.report.quality.s.f(launchParcel, strF, false);
        jc1.l.d(strF, false);
        com.tencent.mm.plugin.appbrand.report.quality.s.g(launchParcel, strF2, strF);
        y2 y2Var = y2.f83335a;
        y2Var.d(launchParcel, strF2);
        if (u1.a()) {
            u1.f83278a.g(strF, strF2);
            com.tencent.mm.plugin.appbrand.keylogger.w.j(KSProcessWeAppLaunch.class, strF);
            com.tencent.mm.plugin.appbrand.keylogger.w.a(KSProcessWeAppLaunch.class, strF, String.format("Network:%s", w4.l(context)));
        }
        int i16 = launchParcel.f80018g;
        if (!x8.K0(strF)) {
            if (i16 == 0 || i16 == 1) {
                zC = true;
            } else {
                if (i16 != 2) {
                    nh5.a.h("Invalid versionType");
                    throw null;
                }
                zC = g5.f79741a.c();
            }
            if (zC && (sVarC = s0.B().c(strF, i16)) != null) {
                m2.j("MicroMsg.AppBrand.Precondition.MMLaunchEntry", "start we app without ProxyUI with username(%s) and appId(%s) and statObj(%s)", launchParcel.f80015d, strF, launchParcel.f80024o);
                AppBrandInitConfigWC appBrandInitConfigWC = (AppBrandInitConfigWC) sVarC.f29203d;
                if (appBrandInitConfigWC.f72851g == i16) {
                    launchParcel.b(appBrandInitConfigWC);
                    dd.b(appBrandInitConfigWC, launchParcel);
                    appBrandInitConfigWC.S = launchParcel.f80035u;
                    appBrandInitConfigWC.V = launchParcel.f80037w;
                    appBrandInitConfigWC.C1 = launchParcel.F;
                    LaunchParamsOptional launchParamsOptional = launchParcel.f80028q;
                    appBrandInitConfigWC.F1 = launchParamsOptional == null ? 0 : launchParamsOptional.f66313h;
                    appBrandInitConfigWC.f28807v1 = launchParcel.D;
                    appBrandInitConfigWC.f28812x1 = launchParcel.E;
                    appBrandInitConfigWC.f72862a2 = new QualitySession(strF2, appBrandInitConfigWC, launchParcel.f80024o, com.tencent.mm.plugin.appbrand.report.quality.s.d());
                    appBrandInitConfigWC.g(strF2);
                    appBrandInitConfigWC.f72862a2.f83049n = false;
                    appBrandInitConfigWC.f72867f2 = launchParcel.G;
                    Parcelable parcelable = launchParcel.L;
                    if (parcelable != null) {
                        appBrandInitConfigWC.f72876o2 = (WeAppOpenDeclarePromptBundle) parcelable;
                    } else {
                        appBrandInitConfigWC.f72876o2 = null;
                    }
                    appBrandInitConfigWC.K1 = false;
                    appBrandInitConfigWC.D1 = launchParcel.H;
                    appBrandInitConfigWC.f28809w1 = launchParcel.R;
                    appBrandInitConfigWC.f72880s2 = launchParcel.S;
                    appBrandInitConfigWC.f72881t2 = launchParcel.U;
                    appBrandInitConfigWC.f72882u2 = launchParcel.T;
                    appBrandInitConfigWC.f28817z1 = js4.d.b();
                    appBrandInitConfigWC.A1 = ((l44.a0) n0.c(l44.a0.class)).isTeenMode();
                    appBrandInitConfigWC.B1 = b2.X();
                    LaunchParamsOptional launchParamsOptional2 = launchParcel.f80028q;
                    appBrandInitConfigWC.H = launchParamsOptional2 == null ? "" : launchParamsOptional2.f66315m;
                    appBrandInitConfigWC.S1 = launchParcel.f80021l1;
                    int i17 = launchParcel.f80017f;
                    if (i17 > 0) {
                        appBrandInitConfigWC.f72884w2 = i17;
                    }
                    appBrandInitConfigWC.T1 = launchParcel.f80027p1;
                    try {
                        l0.a(context, launchParcel.f80038x, appBrandInitConfigWC, launchParcel.f80024o);
                        y2Var.e(appBrandInitConfigWC);
                        return true;
                    } finally {
                        launchParcel.c();
                    }
                }
            }
        }
        AppBrandLaunchReferrer appBrandLaunchReferrer = launchParcel.f80025p;
        boolean z16 = appBrandLaunchReferrer != null && 4 == appBrandLaunchReferrer.f72894d;
        AppBrandStatObject appBrandStatObject = launchParcel.f80024o;
        boolean z17 = appBrandStatObject != null && 1225 == appBrandStatObject.f82713f;
        boolean z18 = appBrandStatObject != null && 1023 == appBrandStatObject.f82713f;
        c71.b2.a(strF);
        String str = "Token@" + e0.class.hashCode() + "#" + System.nanoTime();
        final s sVar = new s(context, str, (z16 || z17 || z18) ? false : true);
        sVar.f80068h = launchParcel;
        s4.b(new e(sVar, launchParcel, strF2));
        m2.j("MicroMsg.AppBrand.Precondition.MMLaunchEntry", "start we app show ProxyUI with username(%s) and appId(%s) and statObj(%s)", launchParcel.f80015d, strF, launchParcel.f80024o);
        final Activity activityA = mt4.a.a(context);
        final Intent intent = new Intent(context, (Class<?>) AppBrandLaunchProxyUI.class);
        if (activityA == null) {
            intent.addFlags(268435456);
        } else {
            e(intent, activityA);
        }
        intent.putExtra("extra_from_mm", true);
        intent.putExtra("extra_entry_token", str);
        intent.putExtra("extra_add_wmpf_voip_window_flags", z17);
        if (activityA != null && !activityA.isFinishing() && launchParcel.f80038x == null) {
            final int i18 = launchParcel.A;
            if (i18 < 0) {
                i18 = -1;
            }
            if (i18 >= 0) {
                activityA.startActivityForResult(intent, i18, null);
            } else {
                final long jBa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Ba(iw1.c0.clicfg_android_appbrand_launch_proxy_ui_start_delay, com.tencent.mm.sdk.platformtools.z.f182623h <= 671097855 ? 250L : 0L);
                final int andIncrement = jc1.f.f279083b.getAndIncrement();
                Method method = c4.v.f19481b;
                if (Build.VERSION.SDK_INT >= 29) {
                    c4.u.a("MMLaunchEntry-CountDownLatch", andIncrement);
                } else {
                    try {
                        c4.v.f19481b.invoke(null, Long.valueOf(c4.v.f19480a), "MMLaunchEntry-CountDownLatch", Integer.valueOf(andIncrement));
                    } catch (Exception unused) {
                    }
                }
                final ts4.a aVar = new ts4.a(1, new Runnable() { // from class: com.tencent.mm.plugin.appbrand.launching.precondition.e0$$a
                    @Override // java.lang.Runnable
                    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                        AtomicBoolean atomicBoolean = jc1.f.f279082a;
                        Method method2 = c4.v.f19481b;
                        int i19 = Build.VERSION.SDK_INT;
                        int i26 = andIncrement;
                        if (i19 >= 29) {
                            c4.u.b("MMLaunchEntry-CountDownLatch", i26);
                        } else {
                            try {
                                c4.v.f19482c.invoke(null, Long.valueOf(c4.v.f19480a), "MMLaunchEntry-CountDownLatch", Integer.valueOf(i26));
                            } catch (Exception unused2) {
                            }
                        }
                        final Activity activity = activityA;
                        boolean zIsFinishing = activity.isFinishing();
                        final Intent intent2 = intent;
                        if (!zIsFinishing) {
                            final int i27 = i18;
                            activity.runOnUiThread(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.launching.precondition.e0$$e
                                @Override // java.lang.Runnable
                                public final void run() {
                                    activity.startActivityForResult(intent2, i27, null);
                                }
                            });
                            return;
                        }
                        intent2.addFlags(268435456);
                        Context context2 = a3.f181960a;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intent2);
                        Collections.reverse(arrayList);
                        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/launching/precondition/MMLaunchEntry", "lambda$startWithParcel$2", "(ILandroid/app/Activity;Landroid/content/Intent;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        context2.startActivity((Intent) arrayList.get(0));
                        ie0.a.f(context2, "com/tencent/mm/plugin/appbrand/launching/precondition/MMLaunchEntry", "lambda$startWithParcel$2", "(ILandroid/app/Activity;Landroid/content/Intent;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    }
                });
                if (jBa <= 0 || z17) {
                    aVar.b();
                } else if (z18) {
                    intent.putExtra("extra_launch_use_default_color_as_background", true);
                    aVar.b();
                } else {
                    Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.appbrand.launching.precondition.e0$$b
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (aVar.b()) {
                                Object[] objArr = new Object[3];
                                LaunchParcel launchParcel2 = launchParcel;
                                String str2 = launchParcel2.f80015d;
                                boolean z19 = x8.f182599a;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                objArr[0] = str2;
                                String str3 = launchParcel2.f80016e;
                                objArr[1] = str3 != null ? str3 : "";
                                objArr[2] = strF2;
                                m2.j("MicroMsg.AppBrand.Precondition.MMLaunchEntry", "LaunchProxyUIDelegate.timeoutRunnable.run() username:%s, appId:%s, instanceId:%s", objArr);
                                final s sVar2 = sVar;
                                final long j16 = jBa;
                                sVar2.j(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.launching.precondition.e0$$d
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        View viewFindViewById;
                                        final Context baseContext = sVar2.getBaseContext();
                                        if (!(baseContext instanceof AppBrandLaunchProxyUI) || (viewFindViewById = ((AppBrandLaunchProxyUI) baseContext).findViewById(R.id.content)) == null) {
                                            return;
                                        }
                                        viewFindViewById.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.launching.precondition.e0$$f
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                ((AppBrandLaunchProxyUI) baseContext).U6();
                                            }
                                        }, Math.max(0L, 500 - j16));
                                    }
                                }, false);
                            }
                        }
                    };
                    sVar.f80153n = new f0(this, aVar, launchParcel, strF2, runnable);
                    x3.i(runnable, jBa);
                }
            }
        } else if (launchParcel.f80038x != null) {
            int flags = intent.getFlags();
            try {
                intent.setFlags((-268435457) & flags);
                ActivityStarterIpcDelegate activityStarterIpcDelegate = launchParcel.f80038x;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(activityStarterIpcDelegate, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/launching/precondition/MMLaunchEntry", "startWithParcel", "(Landroid/content/Context;Lcom/tencent/mm/plugin/appbrand/launching/params/LaunchParcel;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                activityStarterIpcDelegate.b((Intent) arrayList.get(0));
                ie0.a.f(activityStarterIpcDelegate, "com/tencent/mm/plugin/appbrand/launching/precondition/MMLaunchEntry", "startWithParcel", "(Landroid/content/Context;Lcom/tencent/mm/plugin/appbrand/launching/params/LaunchParcel;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } catch (Exception unused2) {
                intent.setFlags(flags);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/launching/precondition/MMLaunchEntry", "startWithParcel", "(Landroid/content/Context;Lcom/tencent/mm/plugin/appbrand/launching/params/LaunchParcel;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/appbrand/launching/precondition/MMLaunchEntry", "startWithParcel", "(Landroid/content/Context;Lcom/tencent/mm/plugin/appbrand/launching/params/LaunchParcel;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        } else if (!z16 || !ProcessExplicitBackgroundOwner.INSTANCE.isBackground() || Build.VERSION.SDK_INT < 29 || ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_opensdk_launch_wxa_use_pending_intent_when_bg, 1) <= 0) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent);
            Collections.reverse(arrayList3);
            ie0.a.d(context, arrayList3.toArray(), "com/tencent/mm/plugin/appbrand/launching/precondition/MMLaunchEntry", "startWithParcel", "(Landroid/content/Context;Lcom/tencent/mm/plugin/appbrand/launching/params/LaunchParcel;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList3.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/appbrand/launching/precondition/MMLaunchEntry", "startWithParcel", "(Landroid/content/Context;Lcom/tencent/mm/plugin/appbrand/launching/params/LaunchParcel;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            PendingIntent activity = PendingIntent.getActivity(context, -1, intent, 201326592);
            try {
                m2.j("MicroMsg.AppBrand.Precondition.MMLaunchEntry", "start we app with username(%s) and appId(%s) and statObj(%s), start proxyUI using PendingIntent", launchParcel.f80015d, strF, launchParcel.f80024o);
                activity.send(je.a.a(this), new PendingIntent.OnFinished() { // from class: com.tencent.mm.plugin.appbrand.launching.precondition.e0$$c
                    @Override // android.app.PendingIntent.OnFinished
                    public final void onSendFinished(PendingIntent pendingIntent, Intent intent2, int i19, String str2, Bundle bundle) {
                        LaunchParcel launchParcel2 = launchParcel;
                        m2.j("MicroMsg.AppBrand.Precondition.MMLaunchEntry", "start we app with username(%s) and appId(%s) and statObj(%s), send PendingIntent finished", launchParcel2.f80015d, strF, launchParcel2.f80024o);
                    }
                }, (Handler) null);
            } catch (Exception e16) {
                m2.j("MicroMsg.AppBrand.Precondition.MMLaunchEntry", "start we app with username(%s) and appId(%s) and statObj(%s), send PendingIntent failed by %s", launchParcel.f80015d, strF, launchParcel.f80024o, e16);
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(intent);
                Collections.reverse(arrayList4);
                ie0.a.d(context, arrayList4.toArray(), "com/tencent/mm/plugin/appbrand/launching/precondition/MMLaunchEntry", "startWithParcel", "(Landroid/content/Context;Lcom/tencent/mm/plugin/appbrand/launching/params/LaunchParcel;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList4.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/appbrand/launching/precondition/MMLaunchEntry", "startWithParcel", "(Landroid/content/Context;Lcom/tencent/mm/plugin/appbrand/launching/params/LaunchParcel;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
        if (!z16 || !(activityA instanceof MMActivity)) {
            return true;
        }
        ((MMActivity) context).hideAllManagedDialogs();
        return true;
    }
}
