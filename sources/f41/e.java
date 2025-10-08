package f41;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Timer;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class e extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 723;
    private static final String NAME = "addBLEPeripheralService";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [org.json.JSONObject[]] */
    /* JADX WARN: Type inference failed for: r12v8, types: [org.json.JSONObject[]] */
    /* JADX WARN: Type inference failed for: r13v11, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v9, types: [int] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [int] */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l env, JSONObject jSONObject, int i16) throws JSONException {
        BluetoothGattService bluetoothGattService;
        BluetoothGattService bluetoothGattService2;
        kotlin.jvm.internal.o.g(env, "env");
        if (!m41.b.b()) {
            m41.a.a(this, i16, env, 10001, "fail:not available", null, 16, null);
            m2.j("MicroMsg.BLE.JsApiAddBlePeripheralService", "invoke: Ble is not open", null);
            return;
        }
        int i17 = 0;
        if (jSONObject == null) {
            bluetoothGattService = null;
        } else {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("service");
                BluetoothGattService bluetoothGattService3 = new BluetoothGattService(n41.a.a(jSONObjectOptJSONObject.optString("uuid")), 0);
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("characteristics");
                if (jSONArrayOptJSONArray == null) {
                    bluetoothGattService2 = bluetoothGattService3;
                } else {
                    int length = jSONArrayOptJSONArray.length();
                    ?? r112 = new JSONObject[length];
                    while (true) {
                        String str = "null cannot be cast to non-null type org.json.JSONObject";
                        if (i17 < length) {
                            Object obj = jSONArrayOptJSONArray.get(i17);
                            if (obj == null) {
                                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                            }
                            r112[i17] = obj;
                            i17++;
                        } else {
                            ArrayList arrayList = new ArrayList(length);
                            int i18 = 0;
                            JSONObject[] jSONObjectArr = r112;
                            while (i18 < length) {
                                int i19 = length;
                                JSONObject jSONObject2 = jSONObjectArr[i18];
                                String strOptString = jSONObject2.optString("uuid");
                                JSONObject[] jSONObjectArr2 = jSONObjectArr;
                                JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("properties");
                                boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("write", false);
                                boolean zOptBoolean2 = jSONObjectOptJSONObject2.optBoolean("read", false);
                                boolean zOptBoolean3 = jSONObjectOptJSONObject2.optBoolean("notify", false);
                                boolean zOptBoolean4 = jSONObjectOptJSONObject2.optBoolean("indicate", false);
                                BluetoothGattService bluetoothGattService4 = bluetoothGattService3;
                                boolean zOptBoolean5 = jSONObjectOptJSONObject2.optBoolean("writeNoResponse", false);
                                int i26 = zOptBoolean ? 8 : 0;
                                if (zOptBoolean2) {
                                    i26 |= 2;
                                }
                                if (zOptBoolean3) {
                                    i26 |= 16;
                                }
                                if (zOptBoolean4) {
                                    i26 |= 32;
                                }
                                if (zOptBoolean5) {
                                    i26 |= 4;
                                }
                                JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("permission");
                                boolean zOptBoolean6 = jSONObjectOptJSONObject3.optBoolean("readable", false);
                                boolean zOptBoolean7 = jSONObjectOptJSONObject3.optBoolean("writeable", false);
                                int i27 = i18;
                                boolean zOptBoolean8 = jSONObjectOptJSONObject3.optBoolean("readEncryptionRequired", false);
                                ArrayList arrayList2 = arrayList;
                                boolean zOptBoolean9 = jSONObjectOptJSONObject3.optBoolean("writeEncryptionRequired", false);
                                ?? r96 = zOptBoolean6;
                                if (zOptBoolean7) {
                                    r96 = (zOptBoolean6 ? 1 : 0) | 16;
                                }
                                if (zOptBoolean9) {
                                    r96 = (r96 == true ? 1 : 0) | 32 | 64;
                                }
                                if (zOptBoolean8) {
                                    r96 = (r96 == true ? 1 : 0) | 2 | 4;
                                }
                                BluetoothGattCharacteristic bluetoothGattCharacteristic = new BluetoothGattCharacteristic(n41.a.a(strOptString), i26, r96);
                                String strOptString2 = jSONObject2.optString("value");
                                byte[] bArrA = m41.b.a(Base64.decode(strOptString2, 2));
                                m2.j("MicroMsg.BLE.JsApiAddBlePeripheralService", "parseData characteristic : base64 = " + strOptString2 + ", hex = " + bArrA, null);
                                bluetoothGattCharacteristic.setValue(bArrA);
                                JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("descriptors");
                                if (jSONArrayOptJSONArray2 != null) {
                                    int length2 = jSONArrayOptJSONArray2.length();
                                    ?? r122 = new JSONObject[length2];
                                    for (int i28 = 0; i28 < length2; i28++) {
                                        Object obj2 = jSONArrayOptJSONArray2.get(i28);
                                        if (obj2 == null) {
                                            throw new NullPointerException(str);
                                        }
                                        r122[i28] = obj2;
                                    }
                                    int i29 = 0;
                                    while (i29 < length2) {
                                        ?? r132 = r122[i29];
                                        String strOptString3 = r132.optString("uuid");
                                        JSONObject jSONObjectOptJSONObject4 = r132.optJSONObject("permission");
                                        String strOptString4 = r132.optString("value");
                                        boolean zOptBoolean10 = jSONObjectOptJSONObject4.optBoolean("write");
                                        ?? OptBoolean = jSONObjectOptJSONObject4.optBoolean("read");
                                        if (zOptBoolean10) {
                                            OptBoolean = (OptBoolean == true ? 1 : 0) | 16;
                                        }
                                        BluetoothGattDescriptor bluetoothGattDescriptor = new BluetoothGattDescriptor(n41.a.a(strOptString3), OptBoolean);
                                        byte[] bArrA2 = m41.b.a(Base64.decode(strOptString4, 2));
                                        m2.j("MicroMsg.BLE.JsApiAddBlePeripheralService", "parseData descriptor: base64 = " + strOptString4 + ", hex = " + bArrA2, null);
                                        bluetoothGattDescriptor.setValue(bArrA2);
                                        bluetoothGattCharacteristic.addDescriptor(bluetoothGattDescriptor);
                                        i29++;
                                        str = str;
                                    }
                                }
                                arrayList2.add(bluetoothGattCharacteristic);
                                i18 = i27 + 1;
                                arrayList = arrayList2;
                                length = i19;
                                jSONObjectArr = jSONObjectArr2;
                                bluetoothGattService3 = bluetoothGattService4;
                                str = str;
                            }
                            BluetoothGattService bluetoothGattService5 = bluetoothGattService3;
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                BluetoothGattService bluetoothGattService6 = bluetoothGattService5;
                                bluetoothGattService6.addCharacteristic((BluetoothGattCharacteristic) it.next());
                                bluetoothGattService5 = bluetoothGattService6;
                            }
                            bluetoothGattService2 = bluetoothGattService5;
                        }
                    }
                }
                bluetoothGattService = bluetoothGattService2;
            } catch (Exception e16) {
                m2.e("MicroMsg.BLE.JsApiAddBlePeripheralService", "parseData: fail", e16);
                bluetoothGattService = null;
            }
        }
        if (bluetoothGattService == null) {
            m2.e("MicroMsg.BLE.JsApiAddBlePeripheralService", "createBLEPeripheralService data is invalid", null);
            m41.a.a(this, i16, env, 10013, "fail:invalid data", null, 16, null);
            return;
        }
        kotlin.jvm.internal.o.d(jSONObject);
        int iOptInt = jSONObject.optInt("serverId");
        a0 a0VarB = d0.f225808a.b(iOptInt);
        if (a0VarB == null) {
            m2.j("MicroMsg.BLE.JsApiAddBlePeripheralService", "invoke: retrieve a null server by #" + iOptInt, null);
            m41.a.a(this, i16, env, 10020, "fail: no server", null, 16, null);
            return;
        }
        c cVar = new c(this, i16, env);
        d dVar = new d(this, i16, env);
        if (!m41.a.d("android.permission.BLUETOOTH_CONNECT")) {
            dVar.invoke();
            return;
        }
        try {
            if (!a0VarB.a().addService(bluetoothGattService)) {
                cVar.invoke(Boolean.FALSE);
            }
            Map map = a0VarB.f225796f;
            UUID uuid = bluetoothGattService.getUuid();
            kotlin.jvm.internal.o.f(uuid, "getUuid(...)");
            Timer timer = new Timer(false);
            timer.schedule(new z(cVar), 3000L, Database.DictDefaultMatchValue);
            ((HashMap) map).put(uuid, new oh5.l(cVar, timer));
        } catch (SecurityException unused) {
            dVar.invoke();
        }
    }
}
