package com.tencent.mm.plugin.appbrand.debugger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public final class DebuggerShell extends BroadcastReceiver {

    /* renamed from: b, reason: collision with root package name */
    public static final v55.d1 f73157b = new d();

    /* renamed from: c, reason: collision with root package name */
    public static boolean f73158c = true;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f73159d;

    /* renamed from: a, reason: collision with root package name */
    public final Map f73160a = new HashMap();

    static {
        a();
    }

    public static void a() {
        f73159d = false;
        if (!f73159d) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (vs4.c.a()) {
                f73159d = r4.H("ENABLE_APPBRAND_DEBUGGER").getBoolean("ENABLE_APPBRAND_DEBUGGER", false);
            }
        }
        if (f73159d) {
            f73158c = r4.H("ENABLE_APPBRAND_DEBUGGER").getBoolean("KEY_SKIP_APPBRAND_PROCESS_SUICIDE", true);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("action");
        if (x8.K0(stringExtra)) {
            return;
        }
        Map map = this.f73160a;
        if (((HashMap) map).containsKey(stringExtra)) {
            ((e) ((HashMap) map).get(stringExtra)).a(intent);
        }
    }
}
