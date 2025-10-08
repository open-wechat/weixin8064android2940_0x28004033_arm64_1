package com.tencent.mm.xwebutil;

import android.content.ComponentName;
import android.content.Intent;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.v2;
import com.tencent.xweb.t1;

/* loaded from: classes6.dex */
public abstract class r0 {
    public static void a(Intent intent) {
        if (t3.b() || intent == null) {
            return;
        }
        intent.setComponent(new ComponentName(v2.f197718a, "com.tencent.mm.booter.MMReceivers$ToolsProcessReceiver"));
        a3.f181960a.sendBroadcast(intent);
    }

    public static void b(String str) {
        m2.j("XWeb.MM.XWebToolsProcessUtil", "sendBroadCastToToolsProcess, action:" + str, null);
        if (!AppUIForegroundOwner.INSTANCE.isForeground() && "com.tencent.mm.intent.ACTION_START_TOOLS_PROCESS".equals(str)) {
            m2.o("XWeb.MM.XWebToolsProcessUtil", "sendBroadCastToToolsProcess, ignore in background", new Object[0]);
            return;
        }
        if (t3.b() && "com.tencent.mm.intent.ACTION_START_TOOLS_PROCESS".equals(str)) {
            if (t1.f()) {
                m2.j("XWeb.MM.XWebToolsProcessUtil", "sendBroadCastToToolsProcess, already downgrade to sys", null);
                return;
            }
            m2.j("XWeb.MM.XWebToolsProcessUtil", "sendBroadCastToToolsProcess, preinit child process", null);
            zf5.j.d(80019, null);
            zf5.j.d(80020, null);
            return;
        }
        if ("com.tencent.mm.intent.ACTION_KILL_TOOLS_PROCESS".equals(str)) {
            if (!a3.r(a3.f181961b + ":tools")) {
                return;
            }
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(v2.f197718a, "com.tencent.mm.booter.MMReceivers$ToolsProcessReceiver"));
        intent.putExtra("tools_process_action_code_key", str);
        a3.f181960a.sendBroadcast(intent);
    }
}
