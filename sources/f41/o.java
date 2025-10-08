package f41;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.AdvertiseData;
import android.bluetooth.le.AdvertiseSettings;
import android.bluetooth.le.BluetoothLeAdvertiser;
import android.os.ParcelUuid;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;
import wk5.n0;

/* loaded from: classes8.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q f225838d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f225839e;

    /* renamed from: f */
    public final /* synthetic */ int f225840f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f225841g;

    public o(q qVar, JSONObject jSONObject, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f225838d = qVar;
        this.f225839e = jSONObject;
        this.f225840f = i16;
        this.f225841g = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() throws JSONException, InterruptedException, NumberFormatException {
        k kVar;
        AdvertiseData advertiseDataBuild;
        int i16;
        int i17;
        String str;
        String str2;
        int i18;
        int i19;
        int i26 = this.f225840f;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f225841g;
        q qVar = this.f225838d;
        qVar.getClass();
        JSONObject jSONObject = this.f225839e;
        if (jSONObject == null) {
            kVar = null;
        } else {
            kVar = new k(-1, true, new ArrayList(), new ArrayList(), oa.b.MEDIUM, "", null);
            try {
                kVar.f225826a = jSONObject.optInt("serverId");
                String strOptString = jSONObject.optString("powerLevel", oa.b.MEDIUM);
                kotlin.jvm.internal.o.f(strOptString, "optString(...)");
                kVar.f225830e = strOptString;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("advertiseRequest");
                kotlin.jvm.internal.o.d(jSONObjectOptJSONObject);
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("beacon");
                if (jSONObjectOptJSONObject2 != null) {
                    kVar.f225832g = m.f225833e.a(jSONObjectOptJSONObject2);
                } else {
                    kVar.f225827b = jSONObjectOptJSONObject.optBoolean("connectable", true);
                    String strOptString2 = jSONObjectOptJSONObject.optString("deviceName", "");
                    kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
                    kVar.f225831f = strOptString2;
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("serviceUuids");
                    if (jSONArrayOptJSONArray != null) {
                        int length = jSONArrayOptJSONArray.length();
                        String[] strArr = new String[length];
                        for (int i27 = 0; i27 < length; i27++) {
                            Object obj = jSONArrayOptJSONArray.get(i27);
                            if (obj == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            strArr[i27] = obj;
                        }
                        ArrayList arrayList = new ArrayList(length);
                        for (int i28 = 0; i28 < length; i28++) {
                            arrayList.add(new ParcelUuid(n41.a.a(strArr[i28])));
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            kVar.f225828c.add((ParcelUuid) it.next());
                        }
                    }
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("manufacturerData");
                    if (jSONArrayOptJSONArray2 != null) {
                        int length2 = jSONArrayOptJSONArray2.length();
                        JSONObject[] jSONObjectArr = new JSONObject[length2];
                        for (int i29 = 0; i29 < length2; i29++) {
                            Object obj2 = jSONArrayOptJSONArray2.get(i29);
                            if (obj2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                            }
                            jSONObjectArr[i29] = obj2;
                        }
                        for (int i36 = 0; i36 < length2; i36++) {
                            gi1.e eVar = jSONObjectArr[i36];
                            String strOptString3 = eVar.optString("manufacturerId");
                            kotlin.jvm.internal.o.d(strOptString3);
                            if (i0.w(strOptString3, "0x", false)) {
                                strOptString3 = i0.r(strOptString3, "0x", "", false);
                                i18 = 16;
                            } else {
                                i18 = 10;
                            }
                            try {
                                i19 = Integer.parseInt(strOptString3, i18);
                            } catch (NumberFormatException unused) {
                                m2.e("MicroMsg.BLE.JsApiStartBlePeripheralAdvertising", "NumberFormatException: input = " + strOptString3, null);
                                i19 = 0;
                            }
                            kVar.f225829d.add(new oh5.l(Integer.valueOf(i19), eVar.optString("manufacturerSpecificData", "")));
                        }
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.BLE.JsApiStartBlePeripheralAdvertising", "parseData: error ", e16);
            }
        }
        if (kVar == null) {
            m2.e("MicroMsg.BLE.JsApiStartBlePeripheralAdvertising", "createBLEPeripheralServer data is invalid", null);
            m41.a.a(qVar, i26, lVar, 10013, "fail:invalid data", null, 16, null);
            return;
        }
        a0 a0VarB = d0.f225808a.b(kVar.f225826a);
        if (a0VarB == null) {
            m2.j("MicroMsg.BLE.JsApiStartBlePeripheralAdvertising", "invoke: retrieve a null server", null);
            m41.a.a(qVar, i26, lVar, 10020, "fail: no server", null, 16, null);
            return;
        }
        BluetoothAdapter bluetoothAdapterD = m41.b.d();
        BluetoothLeAdvertiser bluetoothLeAdvertiser = bluetoothAdapterD != null ? bluetoothAdapterD.getBluetoothLeAdvertiser() : null;
        if (bluetoothAdapterD == null || bluetoothLeAdvertiser == null) {
            m2.j("MicroMsg.BLE.JsApiStartBlePeripheralAdvertising", "invoke: adapter is null", null);
            m41.a.a(qVar, i26, lVar, 10001, "fail:not available", null, 16, null);
            return;
        }
        kotlin.jvm.internal.o.g(lVar, "<set-?>");
        a0VarB.f225793c = lVar;
        m mVar = kVar.f225832g;
        if (mVar != null) {
            AdvertiseData.Builder builder = new AdvertiseData.Builder();
            int i37 = mVar.f225835b;
            int i38 = mVar.f225836c;
            byte[] bArr = {(byte) 2, (byte) 21, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (byte) (i37 >>> 8), (byte) i37, (byte) (i38 >>> 8), (byte) i38, (byte) mVar.f225837d};
            System.arraycopy(mVar.f225834a, 0, bArr, 2, 16);
            builder.setIncludeTxPowerLevel(false).setIncludeDeviceName(false).addManufacturerData(76, bArr);
            advertiseDataBuild = builder.build();
            kotlin.jvm.internal.o.f(advertiseDataBuild, "build(...)");
        } else {
            AdvertiseData.Builder includeDeviceName = new AdvertiseData.Builder().setIncludeDeviceName(!n0.K(kVar.f225831f));
            for (oh5.l lVar2 : kVar.f225829d) {
                includeDeviceName.addManufacturerData(((Number) lVar2.f319907d).intValue(), m41.b.a(Base64.decode((String) lVar2.f319908e, 2)));
            }
            Iterator it5 = kVar.f225828c.iterator();
            while (it5.hasNext()) {
                includeDeviceName.addServiceUuid((ParcelUuid) it5.next());
            }
            advertiseDataBuild = includeDeviceName.build();
            kotlin.jvm.internal.o.f(advertiseDataBuild, "build(...)");
        }
        AdvertiseData advertiseData = advertiseDataBuild;
        String str3 = kVar.f225830e;
        int iHashCode = str3.hashCode();
        if (iHashCode != -1078030475) {
            if (iHashCode != 107348) {
                if (iHashCode == 3202466) {
                    str3.equals("high");
                }
            } else if (str3.equals("low")) {
                i16 = 0;
                i17 = 1;
            }
            i16 = 2;
            i17 = 3;
        } else if (str3.equals(oa.b.MEDIUM)) {
            i16 = 1;
            i17 = 2;
        } else {
            i16 = 2;
            i17 = 3;
        }
        AdvertiseSettings advertiseSettingsBuild = new AdvertiseSettings.Builder().setAdvertiseMode(Integer.valueOf(i16).intValue()).setTxPowerLevel(Integer.valueOf(i17).intValue()).setTimeout(0).setConnectable(kVar.f225827b).build();
        kotlin.jvm.internal.o.f(advertiseSettingsBuild, "build(...)");
        AdvertiseData advertiseDataBuild2 = new AdvertiseData.Builder().setIncludeDeviceName(false).build();
        kotlin.jvm.internal.o.f(advertiseDataBuild2, "build(...)");
        String deviceName = kVar.f225831f;
        p pVar = new p(qVar, i26, lVar);
        kotlin.jvm.internal.o.g(deviceName, "deviceName");
        CopyOnWriteArrayList copyOnWriteArrayList = a0VarB.f225795e;
        copyOnWriteArrayList.add(pVar);
        if (m41.a.d("android.permission.BLUETOOTH_CONNECT")) {
            try {
                if ((!n0.K(deviceName)) && !kotlin.jvm.internal.o.b(bluetoothAdapterD.getName(), deviceName)) {
                    if (!bluetoothAdapterD.setName(deviceName)) {
                        m2.s("MicroMsg.BLE.PeripheralBleServer", "set BLE adapter name fail, may under wrong state! [%d]", Integer.valueOf(bluetoothAdapterD.getState()));
                    }
                    for (int i39 = 0; i39 < 21; i39++) {
                        String name = bluetoothAdapterD.getName();
                        m2.j("MicroMsg.BLE.PeripheralBleServer", "round [%d] sys = [%s], want = [%s]", Integer.valueOf(i39), name, deviceName);
                        if (kotlin.jvm.internal.o.b(deviceName, name)) {
                            break;
                        }
                        try {
                            Thread.sleep(50L);
                        } catch (InterruptedException e17) {
                            throw e17;
                        }
                    }
                }
            } catch (SecurityException e18) {
                m2.e("MicroMsg.BLE.PeripheralBleServer", "startAdvertising: " + e18.getMessage(), null);
            }
            str = "MicroMsg.BLE.PeripheralBleServer";
            str2 = "startAdvertising: ";
        } else {
            str = "MicroMsg.BLE.PeripheralBleServer";
            str2 = "startAdvertising: ";
            m41.a.a(qVar, i26, lVar, 3, "fail:system permission denied", null, 16, null);
            copyOnWriteArrayList.remove(pVar);
        }
        if (!m41.a.d("android.permission.BLUETOOTH_ADVERTISE")) {
            m41.a.a(pVar.f225842a, pVar.f225843b, pVar.f225844c, 3, "fail:system permission denied", null, 16, null);
            copyOnWriteArrayList.remove(pVar);
            return;
        }
        try {
            bluetoothLeAdvertiser.startAdvertising(advertiseSettingsBuild, advertiseData, advertiseDataBuild2, pVar);
        } catch (SecurityException e19) {
            m2.e(str, str2 + e19.getMessage(), null);
        }
    }
}
