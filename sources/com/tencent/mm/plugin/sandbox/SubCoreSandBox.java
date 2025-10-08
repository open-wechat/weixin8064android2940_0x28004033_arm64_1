package com.tencent.mm.plugin.sandbox;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import bv4.w;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.R;
import com.tencent.mm.app.h4;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sandbox.monitor.ExceptionMonitorBroadcastReceiver;
import com.tencent.mm.sandbox.monitor.ExceptionMonitorService;
import com.tencent.mm.sandbox.monitor.m;
import com.tencent.mm.sandbox.updater.Updater;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.z2;
import com.tencent.mm.ui.widget.dialog.r3;
import cv4.b;
import e73.e;
import e73.f;
import ed3.h;
import gd3.j;
import java.util.HashMap;
import nt0.kc;
import rs4.q0;

@b
/* loaded from: classes9.dex */
public class SubCoreSandBox extends w implements f {

    /* renamed from: d */
    public static boolean f149274d;

    /* renamed from: e */
    public static boolean f149275e;

    public void aa(boolean z16) {
        f149274d = true;
        f149275e = z16;
    }

    public e da(Context context, int i16, DialogInterface.OnCancelListener onCancelListener, boolean z16) {
        int i17 = Updater.f181840o;
        a3.f181960a.getSharedPreferences("system_config_prefs", 0).edit().putLong("recomended_update_ignore", x8.i1()).commit();
        ((x) ((h) ((j) n0.c(j.class))).f220517d).f(34);
        m2.j("MicroMsg.Updater", "show update dialog", null);
        Updater updater = (Updater) View.inflate(context, R.layout.d2v, null);
        updater.c();
        r3 r3VarD = r3.d(context, "", true, 0, null);
        r3VarD.setCancelable(true);
        r3VarD.setOnCancelListener(new q0(updater, onCancelListener));
        g0.INSTANCE.idkeyStat(405L, 48L, 1L, true);
        updater.f181842e = r3VarD;
        updater.f181843f = false;
        return updater;
    }

    public void fa(Context context, Intent intent) {
        String str;
        h4.a(10);
        if (context == null || intent == null) {
            return;
        }
        if (a3.q()) {
            m2.j("MicroMsg.CrashSecondReport", "reportCrash() process:mm", null);
            g0.INSTANCE.idkeyStat(1185L, 0L, 1L, true);
            intent.putExtra("exceptionProcess", "mm");
        } else if (a3.s()) {
            m2.j("MicroMsg.CrashSecondReport", "reportCrash() process:push", null);
            g0.INSTANCE.idkeyStat(1185L, 1L, 1L, true);
            intent.putExtra("exceptionProcess", FlattProperty.PROC_PUSH);
        } else {
            m2.j("MicroMsg.CrashSecondReport", "reportCrash() process:other", null);
            g0.INSTANCE.idkeyStat(1185L, 2L, 1L, true);
            intent.putExtra("exceptionProcess", "other");
        }
        boolean booleanExtra = intent.getBooleanExtra("use_bugreporter", false);
        String str2 = "";
        if (booleanExtra) {
            String str3 = m.f181820a;
            try {
                String stringExtra = intent.getStringExtra("tag");
                str = stringExtra != null ? stringExtra : "exception";
                str2 = m.f181820a + intent.getStringExtra("userName") + "." + str + "." + System.currentTimeMillis() + ".preventcrashlog";
            } catch (Exception e16) {
                m2.n("MicroMsg.MMBugReporter", e16, "", new Object[0]);
            }
        } else {
            HashMap map = com.tencent.mm.sandbox.monitor.f.f181809a;
            try {
                String stringExtra2 = intent.getStringExtra("tag");
                str = stringExtra2 != null ? stringExtra2 : "exception";
                str2 = z2.f184811a + "crashprevent/" + intent.getStringExtra("userName") + "." + str + "." + kc.a() + ".crashlog";
            } catch (Exception e17) {
                m2.n("MicroMsg.CrashUpload", e17, "", new Object[0]);
            }
        }
        m2.j("MicroMsg.SubCoreSandBox", "startExceptionMonitorService() crashPreventPath:%s", str2);
        intent.putExtra("exceptionPreventPath", str2);
        try {
            intent.setClass(context, ExceptionMonitorService.class);
            h4.a(11);
            a3.f181960a.startService(intent);
        } catch (Exception e18) {
            m2.e("MicroMsg.SubCoreSandBox", "startExceptionMonitorService() %s %s", e18.getClass().getSimpleName(), e18.getMessage());
            intent.setClass(context, ExceptionMonitorBroadcastReceiver.class);
            h4.a(12);
            a3.f181960a.sendBroadcast(intent);
        }
        if (intent.getBooleanExtra("exceptionJava", false)) {
            if (booleanExtra) {
                m.d(intent, str2);
            } else {
                com.tencent.mm.sandbox.monitor.f.e(intent, str2);
            }
        }
    }
}
