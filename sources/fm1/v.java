package fm1;

import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public class v extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f231752a;

    public v(t tVar) {
        this.f231752a = tVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            m2.j("MicroMsg.CardLbsOrBluetooth", "Receive intent failed", null);
            return;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null) {
            int state = defaultAdapter.getState();
            t tVar = this.f231752a;
            if (state == 12) {
                tVar.f231742c = true;
                x3.i(tVar.f231746g, tVar.f231745f);
            } else if (state == 10) {
                x3.l(tVar.f231746g);
                tVar.f231742c = false;
                ((ConcurrentHashMap) tVar.f231743d).clear();
            }
        }
    }
}
