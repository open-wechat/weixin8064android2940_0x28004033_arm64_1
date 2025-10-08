package dj1;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class c {

    /* renamed from: a */
    public final b f211887a;

    /* renamed from: b */
    public final BroadcastReceiver f211888b;

    public c(b bVar) {
        a aVar = new a(this);
        this.f211888b = aVar;
        m2.j("McroMsg.exdevice.BluetoohtStateMonitor", "register BluetoothState receiver", null);
        this.f211887a = bVar;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        a3.f181960a.registerReceiver(aVar, intentFilter);
    }
}
