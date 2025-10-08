package com.tencent.mm.app;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class w extends BroadcastReceiver {

    /* renamed from: a */
    public String f51225a;

    /* renamed from: b */
    public final /* synthetic */ x f51226b;

    public w(x xVar, g gVar) {
        this.f51226b = xVar;
    }

    public void a(boolean z16, String str) {
        Intent intent = new Intent();
        intent.setAction(z16 ? "com.tencent.mm.AppForegroundDelegate.ACTION_ACTIVE" : "com.tencent.mm.AppForegroundDelegate.ACTION_DEAD");
        intent.setPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
        intent.putExtra("com.tencent.mm.AppForegroundDelegate.ACTIVITY_NAME", str);
        intent.putExtra("com.tencent.mm.AppForegroundDelegate.DISPATCH_TIME", SystemClock.uptimeMillis());
        com.tencent.mm.sdk.platformtools.a3.f181960a.sendBroadcast(intent, x.f51231s);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        this.f51225a = intent.getStringExtra("com.tencent.mm.AppForegroundDelegate.ACTIVITY_NAME");
        long longExtra = intent.getLongExtra("com.tencent.mm.AppForegroundDelegate.DISPATCH_TIME", 0L);
        boolean zEqualsIgnoreCase = "com.tencent.mm.AppForegroundDelegate.ACTION_ACTIVE".equalsIgnoreCase(action);
        long jUptimeMillis = SystemClock.uptimeMillis() - longExtra;
        boolean z16 = true;
        if (zEqualsIgnoreCase) {
            x xVar = this.f51226b;
            String str = this.f51225a;
            if (xVar.f51246n || !xVar.f51248p) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppForeground", "onAppForeground... activity[%s] expired[%sms]", str, Long.valueOf(jUptimeMillis));
            xVar.f51246n = true;
            xVar.f51240e.post(new i(xVar, str));
            return;
        }
        x xVar2 = this.f51226b;
        String str2 = this.f51225a;
        if (xVar2.f51246n && xVar2.f51248p) {
            if (x.f51233u) {
                LinkedList linkedList = new LinkedList();
                LinkedList linkedList2 = new LinkedList();
                Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                if (context2 != null && com.tencent.mm.sdk.platformtools.a3.f181961b != null) {
                    if (com.tencent.mm.sdk.platformtools.a3.f181965f == null) {
                        com.tencent.mm.sdk.platformtools.a3.f181965f = (ActivityManager) context2.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                    }
                    try {
                        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : com.tencent.mm.sdk.platformtools.a3.f181965f.getRunningAppProcesses()) {
                            linkedList2.add(runningAppProcessInfo.processName + "@" + runningAppProcessInfo.pid);
                        }
                    } catch (Error e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMApplicationContext", "isMMProcessExist Error: " + e16.toString(), null);
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMApplicationContext", "isMMProcessExist Exception: " + e17.toString(), null);
                    }
                }
                ConcurrentHashMap concurrentHashMap = x.f51237y;
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    if (!linkedList2.contains(entry.getKey())) {
                        linkedList.add((String) entry.getKey());
                    } else if (((v) entry.getValue()).f51218a.size() > 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppForegroundDelegate", "[isFallbackBackgroundValid] printRecord=%s", ((v) entry.getValue()).f51218a.toString());
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("isFallbackBackgroundValid=false", ((v) entry.getValue()).f51218a.toString());
                        } catch (JSONException unused) {
                        }
                        ql3.f.INSTANCE.c(20459, jSONObject.toString().replaceAll(",", ";"), 3L);
                        z16 = false;
                    }
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    concurrentHashMap.remove((String) it.next());
                }
            }
            if (z16) {
                xVar2.f51246n = false;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppForeground", "onAppBackground... activity[%s] expired[%sms]", str2, Long.valueOf(jUptimeMillis));
                xVar2.f51240e.post(new k(xVar2, str2));
            }
        }
    }
}
