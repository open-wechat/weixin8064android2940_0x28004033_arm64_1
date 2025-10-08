package jq3;

import android.bluetooth.BluetoothAdapter;
import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.q0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collection;
import java.util.Iterator;
import nt0.na;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import vn.w0;
import wq4.co3;
import wq4.yn3;
import wq4.zn3;

/* loaded from: classes8.dex */
public class i extends n1 implements l0 {

    /* renamed from: d */
    public u0 f282259d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f282260e;

    /* renamed from: f */
    public final int f282261f;

    /* renamed from: g */
    public long f282262g = 0;

    public i(String str, Collection collection, int i16, float f16, float f17, int i17) {
        this.f282261f = 1;
        this.f282261f = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new yn3();
        lVar.f66575b = new zn3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/ibeaconboardcast";
        lVar.f66577d = q0.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f282260e = oVarA;
        na naVarA = na.a();
        String str2 = naVarA.f314356i;
        str2 = str2 == null ? "" : str2;
        String str3 = naVarA.f314355h;
        str3 = str3 == null ? "" : str3;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        yn3 yn3Var = (yn3) oVarA.f66620a.f66594a;
        yn3Var.f415363d = str == null ? "" : str;
        StringBuilder sb6 = new StringBuilder("{\"Beacons\":[");
        if (collection != null) {
            collection.size();
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                s.e.a(it.next());
                throw null;
            }
        }
        sb6.append("],\"Action\":" + i16 + ",\"LBS\":{\"Latitude\":" + f16 + ",\"Longitude\":" + f17 + ",\"Province\":\"" + str2 + "\",\"City\":\"" + str3 + "\"},\"MachineID\":\"" + w0.k() + "\",\"ZBBeaconState\":\"" + ((defaultAdapter != null && defaultAdapter.getState() == 12 && a3.f181960a.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) ? 0 : 1) + "\"}");
        yn3Var.f415364e = sb6.toString();
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(collection != null ? collection.size() : 0);
        objArr[1] = yn3Var.f415364e;
        m2.j("MicroMsg.NetSceneShakeIbeacon", "[oneliang]beaconCollection.size:%d,json:%s", objArr);
        if (i16 == 1) {
            ((i50.u) ((j50.x) n0.c(j50.x.class))).aa(2008, f17, f16, i17);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f282262g = System.currentTimeMillis();
        this.f282259d = u0Var;
        return dispatch(sVar, this.f282260e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return q0.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) throws JSONException {
        m2.j("MicroMsg.NetSceneShakeIbeacon", "[oneliang][NetSceneShakeIbeacon]:netId:%s,errType:%s,errCode:%s,errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f282259d.onSceneEnd(i17, i18, str, this);
        this.f282262g = System.currentTimeMillis() - this.f282262g;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(11497, String.valueOf((int) ((r3 / 1000) + 0.5d)), 1, Integer.valueOf((int) this.f282262g));
        com.tencent.mm.modelbase.o oVar = this.f282260e;
        if (i17 != 0 || i18 != 0) {
            try {
                JSONObject jSONObject = new JSONObject(((yn3) oVar.f66620a.f66594a).f415364e);
                JSONArray jSONArray = jSONObject.getJSONArray("Beacons");
                int length = jSONArray.length();
                JSONObject jSONObject2 = jSONObject.getJSONObject("LBS");
                String string = jSONObject2.getString("Latitude");
                String string2 = jSONObject2.getString("Longitude");
                if (length > 0) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(0);
                    String string3 = jSONObject3.getString("UUID");
                    JSONObject jSONObject4 = jSONObject3.getJSONObject("Location");
                    g0Var.c(12659, 1, Integer.valueOf(length), string3, Integer.valueOf(jSONObject4.getInt("Major")), Integer.valueOf(jSONObject4.getInt("Minor")), string, string2, 1, Integer.valueOf(i18));
                } else {
                    g0Var.c(12659, 1, Integer.valueOf(length), "", 0, 0, string, string2, 1, Integer.valueOf(i18));
                }
                return;
            } catch (JSONException unused) {
                m2.e("MicroMsg.NetSceneShakeIbeacon", "parse IBeaconBoardcastRequest json error!", null);
                return;
            }
        }
        zn3 zn3Var = (zn3) oVar.f66621b.f66604a;
        try {
            JSONObject jSONObject5 = new JSONObject(((yn3) oVar.f66620a.f66594a).f415364e);
            JSONArray jSONArray2 = jSONObject5.getJSONArray("Beacons");
            int length2 = jSONArray2.length();
            JSONObject jSONObject6 = jSONObject5.getJSONObject("LBS");
            int i19 = jSONObject5.getInt("Action");
            String string4 = jSONObject6.getString("Latitude");
            String string5 = jSONObject6.getString("Longitude");
            if (length2 > 0) {
                JSONObject jSONObject7 = jSONArray2.getJSONObject(0);
                String string6 = jSONObject7.getString("UUID");
                JSONObject jSONObject8 = jSONObject7.getJSONObject("Location");
                int i26 = jSONObject8.getInt("Major");
                int i27 = jSONObject8.getInt("Minor");
                co3 co3Var = zn3Var.f416243d;
                if (co3Var == null || co3Var.f396608d != 0) {
                    g0Var.c(12659, 1, Integer.valueOf(length2), string6, Integer.valueOf(i26), Integer.valueOf(i27), string4, string5, 2, Integer.valueOf(zn3Var.f416243d.f396608d));
                } else {
                    String str2 = co3Var.f396610f;
                    if (i19 == 1 && str2 != null && !str2.equals("") && new JSONObject(str2).getJSONArray("msgs").length() == 0) {
                        g0Var.c(12659, 1, Integer.valueOf(length2), string6, Integer.valueOf(i26), Integer.valueOf(i27), string4, string5, 2, Integer.valueOf(zn3Var.f416243d.f396608d));
                    }
                }
            } else {
                g0Var.c(12659, 1, Integer.valueOf(length2), "", 0, 0, string4, string5, 2, Integer.valueOf(zn3Var.f416243d.f396608d));
            }
        } catch (JSONException unused2) {
            m2.e("MicroMsg.NetSceneShakeIbeacon", "parse IBeaconBoardcastRequest json error!", null);
        }
    }
}
