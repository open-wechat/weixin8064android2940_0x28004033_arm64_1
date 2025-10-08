package l51;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import l41.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class b implements BluetoothAdapter.LeScanCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f295834d;

    public b(d dVar) {
        this.f295834d = dVar;
    }

    @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
    public void onLeScan(BluetoothDevice bluetoothDevice, int i16, byte[] bArr) throws JSONException {
        boolean z16;
        String str;
        double dPow;
        Object[] objArr = null;
        String str2 = "MicroMsg.BeaconManager";
        if (x8.M0(bArr)) {
            m2.e("MicroMsg.BeaconManager", "valueByte is null or nil", null);
            return;
        }
        Map map = e.f295843a;
        m2.j("MicroMsg.BeaconManager", "handleScanDataV2, device: " + bluetoothDevice, null);
        z zVarA = z.a(bArr);
        if (zVarA == null) {
            m2.s("MicroMsg.BeaconManager", "handleScanDataV2, scanRecordCompat is null", null);
        } else {
            LinkedHashMap linkedHashMap = zVarA.f295679c;
            if (linkedHashMap == null) {
                m2.s("MicroMsg.BeaconManager", "handleScanDataV2, id2ManufacturerData is null", null);
            } else {
                Iterator it = linkedHashMap.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    byte[] bArr2 = (byte[]) it.next();
                    if (bArr2 == null) {
                        m2.s(str2, "handleScanDataV2, manufacturerData is null", objArr);
                        break;
                    }
                    if (22 >= bArr2.length) {
                        m2.j(str2, "handleManufacturerData, manufacturerData is too short", objArr);
                    } else {
                        int i17 = 0;
                        if ((bArr2[0] & 255) == 2 && (bArr2[1] & 255) == 21) {
                            byte[] bArr3 = new byte[16];
                            System.arraycopy(bArr2, 2, bArr3, 0, 16);
                            StringBuilder sb6 = new StringBuilder();
                            for (int i18 = 0; i18 < 16; i18++) {
                                int i19 = bArr3[i18] & 255;
                                if (i19 < 16) {
                                    sb6.append("0");
                                }
                                sb6.append(Integer.toHexString(i19));
                            }
                            String upperCase = sb6.toString().toUpperCase(Locale.US);
                            if (x8.K0(upperCase)) {
                                m2.e(str2, "handleManufacturerData, hexString is null, err", objArr);
                            } else {
                                String str3 = upperCase.substring(0, 8) + "-" + upperCase.substring(8, 12) + "-" + upperCase.substring(12, 16) + "-" + upperCase.substring(16, 20) + "-" + upperCase.substring(20, 32);
                                m2.j(str2, "handleManufacturerData, strUuid %s", str3);
                                UUID uuidFromString = UUID.fromString(str3);
                                d dVar = this.f295834d;
                                UUID[] uuidArr = dVar.f295837c;
                                Map map2 = dVar.f295841g;
                                int length = uuidArr.length;
                                while (true) {
                                    if (i17 >= length) {
                                        z16 = false;
                                        break;
                                    } else {
                                        if (uuidArr[i17].equals(uuidFromString)) {
                                            z16 = true;
                                            break;
                                        }
                                        i17++;
                                    }
                                }
                                if (z16) {
                                    int i26 = ((bArr2[18] & 255) * 256) + (bArr2[19] & 255);
                                    int i27 = ((bArr2[20] & 255) * 256) + (bArr2[21] & 255);
                                    byte b16 = bArr2[22];
                                    double d16 = i16;
                                    if (d16 == 0.0d) {
                                        dPow = -1.0d;
                                        str = str2;
                                    } else {
                                        str = str2;
                                        double d17 = (d16 * 1.0d) / b16;
                                        dPow = d17 < 1.0d ? Math.pow(d17, 10.0d) : 0.54992d + (Math.pow(d17, 9.9476d) * 0.92093d);
                                    }
                                    String address = bluetoothDevice.getAddress();
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("uuid", uuidFromString);
                                        jSONObject.put("major", i26);
                                        jSONObject.put("minor", i27);
                                        jSONObject.put("proximity", 0);
                                        jSONObject.put("accuracy", dPow);
                                        jSONObject.put("rssi", i16);
                                        ((ConcurrentHashMap) dVar.f295836b).put(address, jSONObject);
                                        ((ConcurrentHashMap) map2).put(address, jSONObject);
                                        str2 = str;
                                    } catch (JSONException e16) {
                                        str2 = str;
                                        m2.e(str2, "handleManufacturerData, put JSON data error : %s", e16);
                                    }
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    if (jCurrentTimeMillis - dVar.f295840f > 500) {
                                        c cVar = dVar.f295838d;
                                        if (cVar != null) {
                                            h hVar = (h) cVar;
                                            JSONArray jSONArray = new JSONArray();
                                            for (JSONObject jSONObject2 : ((ConcurrentHashMap) map2).values()) {
                                                if (jSONObject2 != null) {
                                                    jSONArray.put(jSONObject2);
                                                }
                                            }
                                            JSONObject jSONObject3 = new JSONObject();
                                            try {
                                                jSONObject3.put("beacons", jSONArray);
                                            } catch (JSONException e17) {
                                                m2.e("MicroMsg.JsApiStartBeaconDiscovery", "put res JSON data error : %s", e17);
                                            }
                                            com.tencent.mm.plugin.appbrand.jsapi.l lVar = hVar.f295854c;
                                            int componentId = lVar.getComponentId();
                                            k kVar = hVar.f295852a;
                                            kVar.p(lVar);
                                            kVar.f76781h = componentId;
                                            kVar.f76779f = jSONObject3.toString();
                                            kVar.m();
                                        }
                                        dVar.f295840f = jCurrentTimeMillis;
                                        ((ConcurrentHashMap) map2).clear();
                                    }
                                    objArr = null;
                                } else {
                                    m2.j(str2, "handleManufacturerData, not found beacon!", objArr);
                                }
                            }
                        }
                    }
                    objArr = null;
                }
            }
        }
    }
}
