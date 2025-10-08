package com.tencent.mm.plugin.game.commlib;

import android.content.Context;
import android.content.IntentFilter;
import bv4.w;
import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

@cv4.b
/* loaded from: classes6.dex */
public class p extends w {

    /* renamed from: d, reason: collision with root package name */
    public final k2 f130988d = new o(this);

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        this.f130988d.alive();
        if (com.tencent.mm.plugin.game.commlib.util.c.f130996b == null) {
            com.tencent.mm.plugin.game.commlib.util.c.f130996b = new com.tencent.mm.plugin.game.commlib.util.b(null);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        a3.f181960a.registerReceiver(com.tencent.mm.plugin.game.commlib.util.c.f130996b, intentFilter);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        if (com.tencent.mm.plugin.game.commlib.util.i.f131004a != null) {
            synchronized (com.tencent.mm.plugin.game.commlib.util.i.f131005b) {
                try {
                    if (com.tencent.mm.plugin.game.commlib.util.i.f131004a != null) {
                        ((ConcurrentHashMap) f65.i.f226151a).remove("GameCommLib#WorkThread".toUpperCase(Locale.ENGLISH));
                        com.tencent.mm.plugin.game.commlib.util.i.f131004a.quit();
                        com.tencent.mm.plugin.game.commlib.util.i.f131004a = null;
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            }
        }
        this.f130988d.dead();
        com.tencent.mm.plugin.game.commlib.util.b bVar = com.tencent.mm.plugin.game.commlib.util.c.f130996b;
        if (bVar != null) {
            a3.f181960a.unregisterReceiver(bVar);
        }
        com.tencent.mm.plugin.game.commlib.util.c.f130996b = null;
    }
}
