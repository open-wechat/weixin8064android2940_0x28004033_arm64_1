package gm1;

import android.text.TextUtils;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.vr;
import wq4.wr;
import wq4.xr;

/* loaded from: classes4.dex */
public class d0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f254393d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f254394e;

    /* renamed from: f */
    public final String f254395f;

    /* renamed from: g */
    public ArrayList f254396g;

    public d0(String str, float f16, float f17, String str2) {
        this.f254395f = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wr();
        lVar.f66575b = new xr();
        lVar.f66576c = "/cgi-bin/micromsg-bin/cardshoplbs";
        lVar.f66577d = 1058;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254393d = oVarA;
        wr wrVar = (wr) oVarA.f66620a.f66594a;
        wrVar.f413653d = str;
        wrVar.f413654e = f16;
        wrVar.f413655f = f17;
        wrVar.f413656g = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        com.tencent.mm.modelbase.o oVar = this.f254393d;
        if (x8.K0(((wr) oVar.f66620a.f66594a).f413653d)) {
            m2.e("MicroMsg.NetSceneCardShopLBS", "doScene fail, cardId is null", null);
            return -1;
        }
        this.f254394e = u0Var;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1058;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) throws JSONException {
        m2.j("MicroMsg.NetSceneCardShopLBS", "onGYNetEnd, errType = %d, errCode = %d", Integer.valueOf(i17), Integer.valueOf(i18));
        if (i17 == 0 && i18 == 0) {
            String str2 = ((xr) this.f254393d.f66621b.f66604a).f414578d;
            ArrayList arrayList = null;
            if (TextUtils.isEmpty(str2)) {
                m2.e("MicroMsg.NetSceneCardShopLBS", "onGYNetEnd fail, json_ret is empty", null);
            }
            if (!TextUtils.isEmpty(str2)) {
                try {
                    JSONArray jSONArray = new JSONObject(str2).getJSONArray("used_store_list");
                    if (jSONArray != null && jSONArray.length() != 0) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i19 = 0; i19 < jSONArray.length(); i19++) {
                            vr vrVarA = um1.j0.a(jSONArray.getJSONObject(i19));
                            if (vrVarA != null) {
                                arrayList2.add(vrVarA);
                            }
                        }
                        arrayList = arrayList2;
                    }
                } catch (JSONException e16) {
                    m2.n("MicroMsg.ShopInfoItemParser", e16, "", new Object[0]);
                }
            }
            this.f254396g = arrayList;
            if (arrayList != null) {
                arrayList.size();
            }
        }
        this.f254394e.onSceneEnd(i17, i18, str, this);
    }
}
