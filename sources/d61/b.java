package d61;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.rw.logic.AbsNFCDiscoverable$sysNfcSwitchToggleListener$1;
import com.tencent.mm.plugin.appbrand.utils.k3;
import com.tencent.mm.plugin.appbrand.utils.m2;
import com.tencent.mm.plugin.appbrand.x0;
import d61.b;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public abstract class b implements d {

    /* renamed from: a */
    public final m2 f208297a;

    /* renamed from: b */
    public volatile di5.q f208298b;

    /* renamed from: c */
    public final Set f208299c;

    /* renamed from: d */
    public final AtomicBoolean f208300d;

    /* renamed from: e */
    public boolean f208301e;

    /* renamed from: f */
    public final AbsNFCDiscoverable$sysNfcSwitchToggleListener$1 f208302f;

    public b(String appId, m2 activityProvider) {
        Context applicationContext;
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(activityProvider, "activityProvider");
        this.f208297a = activityProvider;
        this.f208299c = Collections.newSetFromMap(new ConcurrentHashMap());
        this.f208300d = new AtomicBoolean(false);
        AbsNFCDiscoverable$sysNfcSwitchToggleListener$1 absNFCDiscoverable$sysNfcSwitchToggleListener$1 = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.appbrand.jsapi.nfc.rw.logic.AbsNFCDiscoverable$sysNfcSwitchToggleListener$1
            public AbsNFCDiscoverable$sysNfcSwitchToggleListener$1() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.AbsNFCDiscoverable", "onReceive#sysNfcSwitchToggleListener, state is null", null);
                    return;
                }
                int intExtra = intent.getIntExtra("android.nfc.extra.ADAPTER_STATE", -1);
                if (-1 == intExtra) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.AbsNFCDiscoverable", "onReceive#sysNfcSwitchToggleListener, state is invalid", null);
                    return;
                }
                boolean z16 = 3 == intExtra;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AbsNFCDiscoverable", "onReceive#sysNfcSwitchToggleListener, isNFCEnabled: " + z16, null);
                if (z16) {
                    return;
                }
                b bVar = this.f77561a;
                bVar.f208300d.set(false);
                bVar.f208301e = false;
            }
        };
        this.f208302f = absNFCDiscoverable$sysNfcSwitchToggleListener$1;
        Activity activityA = ((k3) activityProvider).a();
        if (activityA != null && (applicationContext = activityA.getApplicationContext()) != null) {
            applicationContext.registerReceiver(absNFCDiscoverable$sysNfcSwitchToggleListener$1, new IntentFilter("android.nfc.action.ADAPTER_STATE_CHANGED"));
        }
        x0.a(appId, new a(this));
    }
}
