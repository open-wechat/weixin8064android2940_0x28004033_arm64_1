package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import android.os.SystemClock;
import android.util.ArraySet;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class b implements com.tencent.mm.ipcinvoker.s0 {

    /* renamed from: a */
    public final /* synthetic */ String f73445a;

    /* renamed from: b */
    public final /* synthetic */ MonitoredBluetoothDeviceInfo f73446b;

    /* renamed from: c */
    public final /* synthetic */ a f73447c;

    public b(a aVar, String str, MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo) {
        this.f73447c = aVar;
        this.f73445a = str;
        this.f73446b = monitoredBluetoothDeviceInfo;
    }

    @Override // com.tencent.mm.ipcinvoker.s0
    public void a() {
        boolean z16;
        com.tencent.mm.ipcinvoker.d0.i(this.f73445a, this);
        synchronized (this.f73447c) {
            Pair pair = new Pair(this.f73446b, this.f73445a);
            if (((ArraySet) this.f73447c.f73437b).contains(pair)) {
                ((ArraySet) this.f73447c.f73437b).remove(pair);
                z16 = true;
            } else {
                z16 = false;
            }
            ((ArraySet) this.f73447c.f73438c).remove(this.f73446b);
        }
        m2.s("MicroMsg.AppBrandBleKeepAlive", "onDied: " + this.f73446b + " processName: " + this.f73445a + " shouldStart: " + z16, null);
        if (z16 && this.f73447c.b()) {
            this.f73447c.f73436a.j(this.f73446b, true);
            a aVar = this.f73447c;
            synchronized (aVar) {
                ((ArrayList) aVar.f73439d).add(Long.valueOf(SystemClock.elapsedRealtime()));
            }
        }
    }
}
