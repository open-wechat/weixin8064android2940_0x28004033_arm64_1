package u95;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.d1;
import ep1.t1;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.mn3;
import wq4.nh5;
import wq4.nn3;
import yy0.j1;

/* loaded from: classes10.dex */
public abstract class a extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f371618d;

    /* renamed from: e, reason: collision with root package name */
    public o f371619e;

    public abstract String K();

    public abstract int L();

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f371618d = u0Var;
        return dispatch(sVar, this.f371619e, this);
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) throws JSONException {
        String string;
        String string2;
        int i19;
        int i26;
        int i27 = i17;
        int i28 = i18;
        m2.j("MiroMsg.NetSceneTenpayH5TransferBase", "Cmd : " + L() + ", errType = " + i27 + ", errCode = " + i28 + ", errMsg = " + str + " " + getType(), null);
        nn3 nn3Var = (nn3) ((o) v0Var).f66621b.f66604a;
        if (i27 == 0 && i28 == 0) {
            int i29 = nn3Var.f405825e;
            String strF = j1.f(nn3Var.f405824d);
            if (i29 != 0 || x8.K0(strF)) {
                string2 = nn3Var.f405826f;
            } else {
                int i36 = nn3Var.f405828h;
                try {
                    JSONObject jSONObject = new JSONObject(strF);
                    int i37 = jSONObject.getInt("retcode");
                    String strOptString = jSONObject.optString("retmsg");
                    if (x8.K0(strOptString)) {
                        strOptString = nn3Var.f405829i;
                    }
                    if ((i37 == 0 && i36 == 0) || (this instanceof t1)) {
                        onGYNetEnd(i37, strOptString, jSONObject);
                        i36 = i28;
                        strOptString = str;
                    } else {
                        if (i36 == 0) {
                            i36 = -1000;
                        }
                        i27 = 1000;
                    }
                    i19 = i36;
                    String str2 = strOptString;
                    i26 = i27;
                    string2 = str2;
                } catch (Exception e16) {
                    m2.n("MiroMsg.NetSceneTenpayH5TransferBase", e16, "", new Object[0]);
                    string2 = a3.f181960a.getString(R.string.kkk);
                }
                string = string2;
                i28 = i19;
                i27 = i26;
            }
            i19 = 2;
            i26 = 1000;
            string = string2;
            i28 = i19;
            i27 = i26;
        } else {
            Map mapC = da.c(str, "e", null);
            string = mapC != null ? (String) mapC.get(".e.Content") : a3.f181960a.getString(R.string.kkk);
        }
        if (i27 != 0) {
            m2.e("MiroMsg.NetSceneTenpayH5TransferBase", "Cmd : " + L() + ", errType = " + i27 + ", errCode = " + i28 + ", errMsg = " + string, null);
        }
        this.f371618d.onSceneEnd(i27, i28, string, this);
    }

    public abstract void onGYNetEnd(int i16, String str, JSONObject jSONObject);

    public void setRequestData(Map map) {
        if (map == null) {
            map = new HashMap();
        }
        if (this.f371619e == null) {
            l lVar = new l();
            lVar.f66574a = new mn3();
            lVar.f66575b = new nn3();
            lVar.f66576c = K();
            lVar.f66577d = getType();
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            o oVarA = lVar.a();
            this.f371619e = oVarA;
            oVarA.setIsUserCmd(true);
        }
        mn3 mn3Var = (mn3) this.f371619e.f66620a.f66594a;
        mn3Var.f405045d = L();
        mn3Var.f405046e = 1;
        Object[] array = map.keySet().toArray();
        Arrays.sort(array);
        StringBuilder sb6 = new StringBuilder();
        boolean z16 = false;
        for (Object obj : array) {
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
        }
        m2.j("MiroMsg.NetSceneTenpayH5TransferBase", "Cmd : " + mn3Var.f405045d + ", req = " + sb6.toString(), null);
        byte[] bytes = sb6.toString().getBytes();
        nh5 nh5Var = new nh5();
        nh5Var.d(bytes);
        mn3Var.f405047f = nh5Var;
    }
}
