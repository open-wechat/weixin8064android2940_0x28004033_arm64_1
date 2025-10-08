package l41;

import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class f extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f295648a;

    public f(i iVar) {
        this.f295648a = iVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        i iVar = this.f295648a;
        if (intent == null) {
            m2.j(iVar.f295653a, "Receive intent failed", null);
            return;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null) {
            int state = defaultAdapter.getState();
            String str = iVar.f295653a;
            if (state == 12 || state == 11) {
                return;
            }
            if (state == 10 || state == 13) {
                m2.j(iVar.f295653a, "bluetooth is disable, stop scan", new Object[0]);
                iVar.f295657e.set(false);
                iVar.d();
            }
        }
    }
}
