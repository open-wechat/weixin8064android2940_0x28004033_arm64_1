package dj1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.m2;
import yv1.a2;
import yv1.q0;

/* loaded from: classes10.dex */
public class a extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f211886a;

    public a(c cVar) {
        this.f211886a = cVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            m2.e("McroMsg.exdevice.BluetoohtStateMonitor", "null == intent", null);
            return;
        }
        if (!intent.getAction().equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
            return;
        }
        m2.j("McroMsg.exdevice.BluetoohtStateMonitor", "onReceive, action = " + intent.getAction(), null);
        int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
        if (10 != intExtra && 12 != intExtra) {
            return;
        }
        a2 a2Var = (a2) this.f211886a.f211887a;
        a2Var.getClass();
        m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "OnBluetoothStateChange, state = %d", Integer.valueOf(intExtra));
        RemoteCallbackList remoteCallbackList = a2Var.f439872n;
        int iBeginBroadcast = remoteCallbackList.beginBroadcast();
        while (true) {
            iBeginBroadcast--;
            if (iBeginBroadcast < 0) {
                remoteCallbackList.finishBroadcast();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("key_state", intExtra);
            try {
                ((q0) remoteCallbackList.getBroadcastItem(iBeginBroadcast)).Fa(0, bundle);
            } catch (RemoteException e16) {
                m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mCBListIExDeviceInvoker.getBroadcastItem(%d).onExdeviceInvoke failed!!!", Integer.valueOf(iBeginBroadcast));
                m2.n("MicroMsg.exdevice.RemoteBTDeviceAdapter", e16, "", new Object[0]);
            }
        }
    }
}
