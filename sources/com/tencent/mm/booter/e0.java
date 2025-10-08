package com.tencent.mm.booter;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Process;
import com.tencent.mm.app.u6;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

/* loaded from: classes6.dex */
public class e0 implements g0 {
    @Override // com.tencent.mm.booter.g0
    public void a(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("tools_process_action_code_key");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolsProcessReceiver", "onReceive, action = " + stringExtra, null);
        if (x8.K0(stringExtra)) {
            return;
        }
        if (stringExtra.equals("com.tencent.mm.intent.ACTION_KILL_TOOLS_PROCESS")) {
            com.tencent.mm.sdk.platformtools.m2.c();
            boolean zB = u6.b();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolsProcessReceiver", "onReceive, ACTION_KILL_TOOLS_PROCESS, x5 kernel video isLocked = %b", Boolean.valueOf(zB));
            if (zB) {
                return;
            }
            int iMyPid = Process.myPid();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iMyPid));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/booter/MMProcessReceivers$ToolsProcessReceiverImpl", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
            Process.killProcess(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(obj, "com/tencent/mm/booter/MMProcessReceivers$ToolsProcessReceiverImpl", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
            return;
        }
        if (stringExtra.equals("com.tencent.mm.intent.ACTION_RELOAD_RESOURCES")) {
            String stringExtra2 = intent.getStringExtra("tools_language");
            if (stringExtra2 == null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolsProcessReceiver", "onReceive, language %s", stringExtra2);
            Locale localeR = com.tencent.mm.sdk.platformtools.k2.r(stringExtra2);
            if ("language_default".equalsIgnoreCase(stringExtra2)) {
                localeR = com.tencent.mm.sdk.platformtools.k2.f182306a;
                Locale.setDefault(localeR);
            }
            com.tencent.mm.sdk.platformtools.k2.t(context.getApplicationContext(), localeR);
            Resources resources = context.getApplicationContext().getResources();
            Context applicationContext = context.getApplicationContext();
            Method method = js4.i.f284040f;
            com.tencent.mm.sdk.platformtools.a3.f181964e = js4.i.d(resources, applicationContext, js4.r.g(applicationContext, stringExtra2), false);
            com.tencent.xweb.z2.D(localeR);
            return;
        }
        if (stringExtra.equals("com.tencent.mm.intent.ACTION_TOOLS_REMOVE_COOKIE")) {
            try {
                r4.H("__webView_ad").R("AdWUID");
                com.tencent.xweb.z2.c(true);
                return;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolsProcessReceiver", "clear cookie faild : " + e16.getMessage(), null);
                return;
            }
        }
        if (stringExtra.equals("com.tencent.mm.intent.ACIONT_TOOLS_LOAD_DEX")) {
            return;
        }
        if (stringExtra.equals("com.tencent.mm.intent.ACTION_CLEAR_WEBVIEW_CACHE")) {
            boolean booleanExtra = intent.getBooleanExtra("tools_clean_webview_cache_ignore_cookie", true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolsProcessReceiver", "WebViewCacheClearTask, clearAllWebViewCache, includeCookie = %b", Boolean.valueOf(booleanExtra));
            com.tencent.xweb.z2.c(booleanExtra);
            return;
        }
        if (stringExtra.equals("com.tencent.mm.intent.ACTION_START_TOOLS_PROCESS")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolsProcessReceiver", "start tools process task, try to pre load tbs", null);
            return;
        }
        if (stringExtra.equals("com.tencent.mm.intent.ACTION_START_TOOLS_PROCESS_DO_NOTHING")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolsProcessReceiver", "start tools process and do nothing", null);
            return;
        }
        if (stringExtra.equals("com.tencent.mm.intent.ACTION_CHECK_MINIQB_CAN_OPEN_FILE")) {
            com.tencent.mm.pluginsdk.model.o3.a(intent);
            return;
        }
        if (stringExtra.equals("com.tencent.mm.intent.ACTION_PRELOAD_SEARCH")) {
            String url = intent.getStringExtra("tools_param_preload_url");
            intent.getIntExtra("tools_param_preload_search_biz", -1);
            boolean booleanExtra2 = intent.getBooleanExtra("tools_param_preload_search_biz_need_reset", false);
            ik4.f0 f0Var = ik4.f0.f270625a;
            kotlin.jvm.internal.o.g(url, "url");
            f0Var.c(url, booleanExtra2, 0);
        }
    }
}
