package kn1;

import android.os.BatteryManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b f291720d;

    public a(b bVar) {
        this.f291720d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.f291720d;
        BatteryManager batteryManager = bVar.f291724d;
        long longProperty = batteryManager.getLongProperty(5);
        int intProperty = batteryManager.getIntProperty(1);
        int intProperty2 = batteryManager.getIntProperty(2);
        int intProperty3 = batteryManager.getIntProperty(3);
        int intProperty4 = batteryManager.getIntProperty(4);
        m2.j("MicroMsg.BatteryUtils", "mBatteryEnergyCounter=" + longProperty + " nanoWattHours ", null);
        m2.j("MicroMsg.BatteryUtils", "mBatteryChargeCounter=" + intProperty + "  microAmpereHours", null);
        m2.j("MicroMsg.BatteryUtils", "mBatteryCurrentNow=" + intProperty2 + "   microAmpere", null);
        m2.j("MicroMsg.BatteryUtils", "mBatteryCurrentAverage=" + intProperty3 + "  microAmpere", null);
        m2.j("MicroMsg.BatteryUtils", "mBatteryCapacity=" + intProperty4 + "  ", null);
        m2.j("MicroMsg.BatteryUtils", "mBatteryEnergyCounter=" + longProperty + " nanoWattHours ", null);
        long j16 = bVar.f291721a;
        bVar.f291721a = j16 != 0 ? (j16 + intProperty3) / 2 : intProperty3;
        bVar.a();
    }
}
