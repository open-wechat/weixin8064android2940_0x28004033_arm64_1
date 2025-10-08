package nh;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.shadow.core.common.HostConstants;
import java.util.LinkedHashMap;

/* loaded from: classes11.dex */
public class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f311274d;

    public i1(j1 j1Var) {
        this.f311274d = j1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iIntValue;
        Bundle extras;
        Context context = a3.f181960a;
        if (dh.m.w(context)) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null && (extras = intentRegisterReceiver.getExtras()) != null) {
            for (String str : extras.keySet()) {
                linkedHashMap.put("BATTERY_CHANGED_" + str, extras.get(str));
            }
            linkedHashMap.put("BATTERY_CHANGED_size", Integer.valueOf(extras.size()));
        }
        BatteryManager batteryManager = (BatteryManager) context.getSystemService("batterymanager");
        linkedHashMap.put("BATTERY_PROPERTY_CHARGE_COUNTER", Integer.valueOf(batteryManager.getIntProperty(1)));
        linkedHashMap.put("BATTERY_PROPERTY_CURRENT_NOW", Integer.valueOf(batteryManager.getIntProperty(2)));
        linkedHashMap.put("BATTERY_PROPERTY_CURRENT_AVERAGE", Integer.valueOf(batteryManager.getIntProperty(3)));
        linkedHashMap.put("BATTERY_PROPERTY_CAPACITY", Integer.valueOf(batteryManager.getIntProperty(4)));
        linkedHashMap.put("BATTERY_PROPERTY_ENERGY_COUNTER", Long.valueOf(batteryManager.getLongProperty(5)));
        int i16 = Build.VERSION.SDK_INT;
        j1 j1Var = this.f311274d;
        if (i16 >= 26) {
            int intProperty = batteryManager.getIntProperty(6);
            linkedHashMap.put("BATTERY_PROPERTY_STATUS", Integer.valueOf(intProperty));
            j1Var.getClass();
            linkedHashMap.put("BATTERY_PROPERTY_STATUS_STRING", intProperty != 1 ? intProperty != 2 ? intProperty != 3 ? intProperty != 4 ? intProperty != 5 ? "default" : "BATTERY_STATUS_FULL" : "BATTERY_STATUS_NOT_CHARGING" : "BATTERY_STATUS_DISCHARGING" : "BATTERY_STATUS_CHARGING" : "BATTERY_STATUS_UNKNOWN");
        }
        j1Var.getClass();
        int i17 = -1;
        int iA = (dh.n1.f211414f.equals(HostConstants.FRAMEWORK_APPID) || dh.n1.f211414f.equals("custom")) ? (int) dh.n1.j(context).a("battery.capacity") : -1;
        linkedHashMap.put("BATTERY_CAPACITY_PowerProfileXml", Integer.valueOf(iA));
        try {
            Class<?> cls = Class.forName("com.android.internal.os.PowerProfile");
            Object objNewInstance = cls.getConstructor(Context.class).newInstance(context);
            try {
                iIntValue = (int) ((Double) cls.getMethod("getAveragePower", String.class).invoke(objNewInstance, "battery.capacity")).doubleValue();
            } catch (Throwable th6) {
                vi.j.f("Matrix.battery.ModuleJiffiesMonitor", "get PowerProfile failed: " + th6.getMessage(), new Object[0]);
                iIntValue = ((Integer) cls.getMethod("getBatteryCapacity", new Class[0]).invoke(objNewInstance, new Object[0])).intValue();
            }
        } catch (Throwable unused) {
            iIntValue = -1;
        }
        linkedHashMap.put("BATTERY_CAPACITY_ProfileReflect", Integer.valueOf(iIntValue));
        BatteryManager batteryManager2 = (BatteryManager) context.getSystemService("batterymanager");
        int intProperty2 = batteryManager2.getIntProperty(1);
        int intProperty3 = batteryManager2.getIntProperty(4);
        if (intProperty2 > 0 && intProperty3 > 0) {
            i17 = (int) (((intProperty2 / intProperty3) * 100.0f) / 1000.0f);
        }
        linkedHashMap.put("BATTERY_CAPACITY_SystemService", Integer.valueOf(i17));
        linkedHashMap.put("BATTERY_Util_getBatteryPercentage", Integer.valueOf(dh.m.i(context)));
        linkedHashMap.put("BATTERY_Util_getChargingWatt", Integer.valueOf(dh.m.n(context)));
        linkedHashMap.put("BATTERY_Util_getBatteryCapacity", Integer.valueOf(dh.m.g(context)));
        long jH = dh.m.h(context);
        zn.a.a(1, "currencyCollect", null, linkedHashMap, String.valueOf(jH), String.valueOf(wi.i.f(jH, 3000L)), String.valueOf(dh.m.i(context)));
    }
}
