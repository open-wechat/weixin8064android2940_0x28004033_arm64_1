package jk;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class c implements BluetoothProfile.ServiceListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f280436a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothAdapter f280437b;

    public c(g gVar, BluetoothAdapter bluetoothAdapter) {
        this.f280436a = gVar;
        this.f280437b = bluetoothAdapter;
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public void onServiceConnected(int i16, BluetoothProfile bluetoothProfile) {
        kotlin.jvm.internal.o.e(bluetoothProfile, "null cannot be cast to non-null type android.bluetooth.BluetoothHeadset");
        g gVar = this.f280436a;
        gVar.f280459o = (BluetoothHeadset) bluetoothProfile;
        m2.j("MicroMsg.AudioRouteManager", "bt onServiceConnected " + gVar.f280459o, null);
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public void onServiceDisconnected(int i16) {
        g gVar = this.f280436a;
        BluetoothHeadset bluetoothHeadset = gVar.f280459o;
        if (bluetoothHeadset == null) {
            return;
        }
        this.f280437b.closeProfileProxy(1, bluetoothHeadset);
        m2.j("MicroMsg.AudioRouteManager", "bt closeProfileProxy " + bluetoothHeadset, null);
        gVar.f280459o = null;
    }
}
