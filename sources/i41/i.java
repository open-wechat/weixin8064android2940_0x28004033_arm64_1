package i41;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class i extends BroadcastReceiver {

    /* renamed from: a */
    public final Context f266680a;

    /* renamed from: b */
    public final BluetoothDevice f266681b;

    /* renamed from: c */
    public final /* synthetic */ j f266682c;

    public i(j jVar, Context context, BluetoothDevice device) {
        o.g(context, "context");
        o.g(device, "device");
        this.f266682c = jVar;
        this.f266680a = context;
        this.f266681b = device;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Parcelable parcelableExtra = intent != null ? intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE") : null;
        BluetoothDevice bluetoothDevice = this.f266681b;
        if (o.b(bluetoothDevice, parcelableExtra)) {
            j jVar = this.f266682c;
            m2.j(jVar.f266687r, "onReceive, intent: " + intent, new Object[0]);
            if (!o.b("android.bluetooth.device.action.PAIRING_REQUEST", intent.getAction())) {
                if (o.b("android.bluetooth.device.action.BOND_STATE_CHANGED", intent.getAction())) {
                    if (!intent.hasExtra("android.bluetooth.device.extra.BOND_STATE")) {
                        m2.s(jVar.f266687r, "Cannot find EXTRA_BOND_STATE", new Object[0]);
                        return;
                    }
                    switch (intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", -1)) {
                        case 10:
                            m2.j(jVar.f266687r, "BOND_NONE, reason: " + intent.getIntExtra("android.bluetooth.device.extra.REASON", -1), new Object[0]);
                            jVar.p(k41.m.a(null));
                            jVar.m();
                            break;
                        case 11:
                            m2.j(jVar.f266687r, "BOND_BONDING", new Object[0]);
                            break;
                        case 12:
                            m2.j(jVar.f266687r, "BOND_BONDED", new Object[0]);
                            jVar.p(k41.m.f286144e);
                            jVar.m();
                            break;
                    }
                }
                return;
            }
            if (!intent.hasExtra("android.bluetooth.device.extra.PAIRING_VARIANT")) {
                m2.s(jVar.f266687r, "Cannot find EXTRA_PAIRING_VARIANT", new Object[0]);
                return;
            }
            int intExtra = intent.getIntExtra("android.bluetooth.device.extra.PAIRING_VARIANT", -1);
            if (intExtra != 0) {
                if (intExtra != 2) {
                    return;
                }
                m2.j(jVar.f266687r, "PAIRING_VARIANT_PASSKEY_CONFIRMATION", new Object[0]);
                return;
            }
            m2.j(jVar.f266687r, "PAIRING_VARIANT_PIN", new Object[0]);
            if (jVar.f266684o == null) {
                jVar.p(k41.m.f286161v);
                jVar.m();
                return;
            }
            m2.j(jVar.f266687r, "setPin", new Object[0]);
            if (!bluetoothDevice.setPin(jVar.f266684o) || jVar.f266686q) {
                return;
            }
            jVar.p(k41.m.f286144e);
            jVar.m();
        }
    }
}
