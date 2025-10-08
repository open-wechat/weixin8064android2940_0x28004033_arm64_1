package nd3;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.d1;
import com.tenpay.android.wechat.TenpayUtil;
import eo.r0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.nh5;
import wq4.x76;
import wq4.y76;
import yy0.j1;

/* loaded from: classes10.dex */
public abstract class h extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f310296d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f310297e;

    public void K(int i16, String str, String str2) {
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f310296d = u0Var;
        return dispatch(sVar, this.f310297e, this);
    }

    public abstract int getFuncId();

    public abstract int getTenpayCgicmd();

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 385;
    }

    public abstract String getUri();

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) throws JSONException {
        String string;
        int i19;
        int i26;
        int i27 = i17;
        int i28 = i18;
        String str2 = str;
        m2.j("MicroMsg.NetSceneTenpayOfflineBase", "Cmd : " + getTenpayCgicmd() + ", errType = " + i27 + ", errCode = " + i28 + ", errMsg = " + str2, null);
        y76 y76Var = (y76) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i27 == 0 && i28 == 0) {
            if (y76Var.f414983e == 0) {
                String strF = j1.f(y76Var.f414982d);
                try {
                    JSONObject jSONObject = new JSONObject(strF);
                    i19 = jSONObject.getInt("retcode");
                    String strOptString = y76Var.f414987i;
                    if (x8.K0(strOptString)) {
                        strOptString = jSONObject.optString("retmsg");
                    }
                    int i29 = y76Var.f414986h;
                    if (i19 == 0 && i29 == 0) {
                        onGYNetEnd(i19, strOptString, jSONObject);
                        i19 = i28;
                        strOptString = str2;
                    } else {
                        m2.j("MicroMsg.NetSceneTenpayOfflineBase", "ErrCode tenpayErrType : " + i29, null);
                        if (i29 != 0) {
                            i19 = i29;
                        }
                        if (i19 == 0) {
                            i19 = -1000;
                        }
                        i27 = 1000;
                    }
                    K(y76Var.f414986h, y76Var.f414987i, strF);
                    String str3 = strOptString;
                    i26 = i27;
                    string = str3;
                } catch (Exception e16) {
                    m2.n("MicroMsg.NetSceneTenpayOfflineBase", e16, "", new Object[0]);
                    string = a3.f181960a.getString(R.string.kkk);
                }
                str2 = string;
                i28 = i19;
                i27 = i26;
            } else {
                string = y76Var.f414984f;
            }
            i19 = 2;
            i26 = 1000;
            str2 = string;
            i28 = i19;
            i27 = i26;
        } else {
            Map mapC = da.c(str2, "e", null);
            if (mapC != null) {
                str2 = (String) mapC.get(".e.Content");
            }
        }
        if (i27 != 0) {
            m2.e("MicroMsg.NetSceneTenpayOfflineBase", "Cmd : " + getTenpayCgicmd() + ", errType = " + i27 + ", errCode = " + i28 + ", errMsg = " + str2, null);
        }
        this.f310296d.onSceneEnd(i27, i28, str2, this);
        getTenpayCgicmd();
    }

    public abstract void onGYNetEnd(int i16, String str, JSONObject jSONObject);

    public void setRequestData(Map map) {
        if (map == null) {
            map = new HashMap();
        }
        if (!mq4.x.c()) {
            map.put("jsapi_reqkey", mq4.x.f306284a);
        }
        if (this.f310297e == null) {
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = new x76();
            lVar.f66575b = new y76();
            String uri = getUri();
            int funcId = getFuncId();
            lVar.f66576c = uri;
            lVar.f66577d = funcId;
            lVar.f66578e = 185;
            lVar.f66579f = 1000000185;
            this.f310297e = lVar.a();
        }
        x76 x76Var = (x76) this.f310297e.f66620a.f66594a;
        x76Var.f414076d = getTenpayCgicmd();
        x76Var.f414077e = 1;
        Object[] array = map.keySet().toArray();
        Arrays.sort(array);
        StringBuilder sb6 = new StringBuilder();
        int i16 = 0;
        boolean z16 = false;
        while (true) {
            if (i16 >= array.length) {
                break;
            }
            Object obj = array[i16];
            String str = (String) map.get(obj);
            if (!x8.K0(str)) {
                if (z16) {
                    sb6.append("&");
                }
                sb6.append(obj);
                sb6.append("=");
                sb6.append(str);
                z16 = true;
            }
            i16++;
        }
        String strSignWith3Des = TenpayUtil.signWith3Des(sb6.toString());
        StringBuilder sb7 = new StringBuilder();
        boolean z17 = false;
        for (Object obj2 : array) {
            String str2 = (String) map.get(obj2);
            if (!x8.K0(str2)) {
                if (z17) {
                    sb7.append("&");
                }
                sb7.append(obj2);
                sb7.append("=");
                sb7.append(r0.a(str2));
                z17 = true;
            }
        }
        sb7.append(z17 ? "&" : "");
        sb7.append("WCPaySign=");
        sb7.append(strSignWith3Des);
        byte[] bytes = sb7.toString().getBytes();
        nh5 nh5Var = new nh5();
        nh5Var.d(bytes);
        x76Var.f414078f = nh5Var;
    }
}
