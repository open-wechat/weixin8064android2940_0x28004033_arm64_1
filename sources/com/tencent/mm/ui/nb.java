package com.tencent.mm.ui;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Process;
import android.os.SystemClock;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import com.tencent.mars.Mars;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BackupCoreResetEvent;
import com.tencent.mm.autogen.events.LogoutEvent;
import com.tencent.mm.booter.CoreService;
import com.tencent.mm.booter.NotifyReceiver;
import com.tencent.mm.sdk.platformtools.MMNativeJpeg;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class nb {

    /* renamed from: d */
    public static StringBuffer f196240d;

    /* renamed from: e */
    public static long f196241e;

    /* renamed from: a */
    public String f196242a;

    /* renamed from: b */
    public long f196243b;

    /* renamed from: c */
    public MMAppMgr$Receiver f196244c;

    public static void a(nb nbVar, Intent intent, boolean z16) {
        nbVar.getClass();
        String stringExtra = intent.getStringExtra("classname");
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAppMgr", "dealWithClickStream className is null, broadcast should set this intent flag", null);
            return;
        }
        String strSubstring = stringExtra.substring(stringExtra.lastIndexOf(".") + 1);
        vs4.c.f385906b = strSubstring;
        if (f196240d == null) {
            f196240d = new StringBuffer(800);
            f196241e = com.tencent.mm.sdk.platformtools.x8.i1();
            f196240d.append("start:");
            f196240d.append(com.tencent.mm.sdk.platformtools.x8.i1());
            f196240d.append("|");
        }
        if (z16) {
            if ("desktop".equals(nbVar.f196242a)) {
                f196240d.append("desktop:");
                f196240d.append((SystemClock.elapsedRealtime() - nbVar.f196243b) + 800);
                f196240d.append("|");
            }
            nbVar.f196243b = SystemClock.elapsedRealtime();
            nbVar.f196242a = strSubstring;
        } else {
            f196240d.append(nbVar.f196242a + ":");
            f196240d.append(SystemClock.elapsedRealtime() - nbVar.f196243b);
            f196240d.append("|");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAppMgr", "dkact classname %s, isAcitvity %b", strSubstring, Boolean.valueOf(z16));
    }

    public static void b(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0);
        if (sharedPreferences.getBoolean("Main_ShortCut", false)) {
            return;
        }
        Intent intent = new Intent("com.android.launcher.action.INSTALL_SHORTCUT");
        intent.putExtra("android.intent.extra.shortcut.NAME", context.getString(R.string.gb3));
        intent.putExtra("duplicate", false);
        Intent intent2 = new Intent("android.intent.action.MAIN");
        intent2.addCategory("android.intent.category.LAUNCHER");
        intent2.setComponent(new ComponentName(context.getPackageName(), "com.tencent.mm.ui.LauncherUI"));
        intent.putExtra("android.intent.extra.shortcut.INTENT", intent2);
        intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(context, R.drawable.icon));
        intent.putExtra("shortcut_icon_resource_id", R.drawable.icon);
        intent.putExtra("shortcut_is_adaptive_icon", true);
        intent.putExtra("is_main_shortcut", true);
        ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).getClass();
        qi1.c.a(context, intent, null, null, false);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("Main_ShortCut", true);
        editorEdit.commit();
    }

    public static void c(Context context) {
        d(context, true, 2);
    }

    public static void d(Context context, boolean z16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMAppMgr", "on kill proc: exitApplication, pid=" + Process.myPid(), null);
        nl.g0.f312543a.d(ph5.b0.c(Integer.valueOf(Process.myPid())));
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.MMAppMgr", "exitApplication", new Object[0]);
        rg0.j1.i().f345513a.f345606g.g(z16);
        Mars.onSingalCrash(0);
        MMNativeJpeg.Destroy();
        com.tencent.mm.booter.p2.c();
        if (nt0.n8.e() != null && nt0.n8.e().f66669d != null) {
            nt0.n8.e().f66669d.i1(z16);
        }
        if (i16 == 1) {
            LauncherUI launcherUI = LauncherUI.getInstance();
            if (launcherUI != null) {
                launcherUI.finish();
            }
            f(z16);
            return;
        }
        if (i16 == 2) {
            Intent intent = new Intent().setClass(context, LauncherUI.class);
            intent.addFlags(67108864);
            intent.putExtra("absolutely_exit_pid", Process.myPid());
            intent.putExtra("kill_service", z16);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/MMAppMgr", "exitApplication", "(Landroid/content/Context;ZI)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/ui/MMAppMgr", "exitApplication", "(Landroid/content/Context;ZI)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return;
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMAppMgr", th6, "[-] Fail to start launcherUI in suicide.", new Object[0]);
                return;
            }
        }
        if (i16 != 3) {
            throw new IllegalArgumentException("Unknown exit by type " + i16);
        }
        Intent intent2 = new Intent().setClass(context, LauncherUI.class);
        intent2.addFlags(32768);
        intent2.putExtra("absolutely_exit_pid", Process.myPid());
        intent2.putExtra("kill_service", z16);
        if (context instanceof Activity) {
            ((Activity) context).finish();
        } else {
            intent2.addFlags(268435456);
        }
        try {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/ui/MMAppMgr", "exitApplication", "(Landroid/content/Context;ZI)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/ui/MMAppMgr", "exitApplication", "(Landroid/content/Context;ZI)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Throwable th7) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMAppMgr", th7, "[-] Fail to start launcherUI in suicide.", new Object[0]);
        }
    }

    public static void e() {
        ((com.tencent.mm.booter.notification.x) nt0.n8.f()).e();
    }

    public static void f(boolean z16) {
        com.tencent.mm.plugin.report.service.f0.e(8);
        h(z16);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/MMAppMgr", "killApplication", "(Z)V", "java/lang/System_EXEC_", "exit", "(I)V");
        System.exit(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(obj, "com/tencent/mm/ui/MMAppMgr", "killApplication", "(Z)V", "java/lang/System_EXEC_", "exit", "(I)V");
    }

    public static void g() {
        h(true);
    }

    public static void h(boolean z16) {
        String name = Thread.currentThread().getName();
        Integer numValueOf = Integer.valueOf(Process.myPid());
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMAppMgr", "killProcess thread:%s proc:%d stack:%s, killService:%b", name, numValueOf, new com.tencent.mm.sdk.platformtools.c4(), Boolean.valueOf(z16));
        if (z16) {
            i();
        }
        new BackupCoreResetEvent().e();
        LogoutEvent logoutEvent = new LogoutEvent();
        dl.ij ijVar = logoutEvent.f51831g;
        ijVar.getClass();
        ijVar.f213154a = 2;
        logoutEvent.e();
        k();
        if (z16) {
            rg0.m.f345539v = com.tencent.mm.sdk.platformtools.c4.b(true);
            rg0.j1.i().r();
        }
        com.tencent.mm.sdk.platformtools.m2.a();
        Mars.onSingalCrash(0);
        rq4.b.d(com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.sdk.platformtools.a3.f181961b + ":recovery", com.tencent.mm.sdk.platformtools.a3.f181961b + ":support", com.tencent.mm.sdk.platformtools.a3.f181961b + ":tools", com.tencent.mm.sdk.platformtools.a3.f181961b + ":appbrand0", com.tencent.mm.sdk.platformtools.a3.f181961b + ":appbrand1", com.tencent.mm.sdk.platformtools.a3.f181961b + ":appbrand2", com.tencent.mm.sdk.platformtools.a3.f181961b + ":appbrand3", com.tencent.mm.sdk.platformtools.a3.f181961b + ":appbrand4");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAppMgr", "clearAllWebViewCache", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAppMgr", "clear cookie failed : %s", e16);
        }
        int iMyPid = Process.myPid();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iMyPid));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/MMAppMgr", "killProcess", "(Z)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(obj, "com/tencent/mm/ui/MMAppMgr", "killProcess", "(Z)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
    }

    public static void i() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (context != null) {
            if (com.tencent.mm.booter.o.d()) {
                com.tencent.mm.app.e0.e();
            } else {
                try {
                    context.stopService(new Intent(context, (Class<?>) CoreService.class));
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAppMgr", "killService() Exception:%s", e16.getMessage());
                }
            }
            oq4.l.D(new Intent(context, (Class<?>) NotifyReceiver.NotifyService.class));
            gu4.f0.f(new Intent().setClassName(context, "com.tencent.mm.plugin.exdevice.service.ExDeviceService"), "exdevice", true, oq4.l.e("exdevice"));
        }
    }

    public static boolean j(Activity activity, DialogInterface.OnClickListener onClickListener) {
        SharedPreferences sharedPreferences = activity.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0);
        boolean z16 = sharedPreferences.getBoolean("gprs_alert", true);
        com.tencent.mm.sdk.platformtools.a0.f181954i &= z16;
        if (z16) {
            Context baseContext = activity.getBaseContext();
            if (!com.tencent.mm.app.d7.f50705a) {
                synchronized (com.tencent.mm.app.d7.class) {
                    if (!com.tencent.mm.app.d7.f50705a) {
                        nt0.jd.h();
                        c05.b.f18977a = new com.tencent.mm.app.v6();
                        com.tencent.mm.app.d7.a(baseContext);
                        nt0.jd.f314292a.add(new com.tencent.mm.app.w6(baseContext));
                        com.tencent.mm.app.d7.f50705a = true;
                    }
                }
            }
            View viewInflate = View.inflate(activity, R.layout.bih, null);
            String strE = com.tencent.mm.sdk.platformtools.s9.e(activity.getString(R.string.hln));
            String strE2 = com.tencent.mm.sdk.platformtools.s9.e(activity.getString(R.string.gqu));
            String strE3 = com.tencent.mm.sdk.platformtools.s9.e(activity.getString(R.string.gqt, strE, strE2));
            Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(strE3);
            spannableNewSpannable.setSpan(new jb(activity), strE3.indexOf(strE), strE3.indexOf(strE) + strE.length(), 33);
            spannableNewSpannable.setSpan(new StyleSpan(1), strE3.indexOf(strE2), strE3.indexOf(strE2) + strE2.length(), 33);
            TextView textView = (TextView) viewInflate.findViewById(R.id.j8q);
            textView.setText(spannableNewSpannable);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            com.tencent.mm.ui.widget.dialog.g0 g0VarH = tw4.e1.H(activity, false, null, viewInflate, activity.getString(R.string.bb1), activity.getString(R.string.gqq), new kb(sharedPreferences, activity, onClickListener), new ya(activity));
            if (g0VarH == null) {
                return false;
            }
            g0VarH.setOnCancelListener(new za(activity));
        }
        return z16;
    }

    public static void k() {
        StringBuffer stringBuffer = new StringBuffer(800);
        StringBuffer stringBuffer2 = f196240d;
        if (stringBuffer2 == null) {
            f196240d = stringBuffer;
            f196241e = com.tencent.mm.sdk.platformtools.x8.i1();
            return;
        }
        String string = stringBuffer2.toString();
        int length = string.length() - 1;
        int i16 = 0;
        while (length >= 0) {
            if (string.charAt(length) == '|') {
                i16++;
            }
            if (i16 == 3) {
                break;
            } else {
                length--;
            }
        }
        stringBuffer.append(string.substring(length + 1));
        f196240d = stringBuffer;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAppMgr", "oreh report clickstream %s", string);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10508, "1," + f196241e + "," + string);
        f196241e = com.tencent.mm.sdk.platformtools.x8.i1();
    }
}
