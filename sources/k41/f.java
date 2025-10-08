package k41;

import android.os.ParcelUuid;
import android.util.Base64;
import com.tencent.mm.plugin.appbrand.jsapi.bluetooth.sdk.scan.ScanResultCompat;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import l41.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f {

    /* renamed from: a */
    public final String f286133a;

    /* renamed from: b */
    public final String f286134b;

    /* renamed from: c */
    public final int f286135c;

    /* renamed from: d */
    public final LinkedHashMap f286136d;

    /* renamed from: e */
    public final List f286137e;

    /* renamed from: f */
    public final String f286138f;

    /* renamed from: g */
    public final Map f286139g;

    /* renamed from: h */
    public final Boolean f286140h;

    public f(String str, String str2) {
        this.f286133a = str;
        this.f286134b = str2;
        this.f286140h = null;
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("deviceId", this.f286134b);
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, this.f286133a);
        jSONObject.put("RSSI", this.f286135c);
        Boolean bool = this.f286140h;
        if (bool != null) {
            jSONObject.put("connectable", bool);
        }
        byte[] bArr = new byte[0];
        StringBuilder sb6 = new StringBuilder();
        LinkedHashMap linkedHashMap = this.f286136d;
        if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                int iIntValue = ((Integer) entry.getKey()).intValue();
                byte[] bArr2 = {(byte) (iIntValue & 255), (byte) ((iIntValue >> 8) & 255)};
                byte[] bArr3 = (byte[]) entry.getValue();
                byte[] bArr4 = new byte[bArr.length + 2 + bArr3.length];
                System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
                System.arraycopy(bArr2, 0, bArr4, bArr.length, 2);
                System.arraycopy(bArr3, 0, bArr4, bArr.length + 2, bArr3.length);
                bArr = bArr4;
            }
        }
        sb6.append(new String(Base64.encode(bArr, 2)));
        jSONObject.put("advertisData", sb6);
        JSONArray jSONArray = new JSONArray();
        List list = this.f286137e;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(((ParcelUuid) it.next()).getUuid().toString().toUpperCase());
            }
        }
        jSONObject.put("advertisServiceUUIDs", jSONArray);
        jSONObject.put("localName", this.f286138f);
        JSONObject jSONObject2 = new JSONObject();
        Map map = this.f286139g;
        if (map != null && map.size() > 0) {
            for (ParcelUuid parcelUuid : map.keySet()) {
                jSONObject2.put(parcelUuid.getUuid().toString().toUpperCase(), new String(Base64.encode((byte[]) map.get(parcelUuid), 2)));
            }
        }
        jSONObject.put("serviceData", jSONObject2);
        return jSONObject;
    }

    public f(ScanResultCompat scanResultCompat) {
        String name = scanResultCompat.a().getName();
        boolean z16 = x8.f182599a;
        this.f286133a = name == null ? "" : name;
        String address = scanResultCompat.a().getAddress();
        this.f286134b = address == null ? "" : address;
        this.f286135c = scanResultCompat.f75604f;
        this.f286140h = scanResultCompat.f75606h;
        z zVar = scanResultCompat.f75603e;
        if (zVar != null) {
            this.f286136d = zVar.f295684h;
            this.f286137e = zVar.f295678b;
            String str = zVar.f295682f;
            this.f286138f = str != null ? str : "";
            this.f286139g = zVar.f295680d;
            return;
        }
        this.f286138f = "";
    }
}
