package gm1;

import android.text.TextUtils;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.g33;
import wq4.h33;

/* loaded from: classes9.dex */
public class i0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f254430d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f254431e;

    /* renamed from: f */
    public String f254432f;

    /* renamed from: g */
    public int f254433g;

    /* renamed from: h */
    public String f254434h;

    /* renamed from: i */
    public int f254435i;

    /* renamed from: m */
    public String f254436m;

    public i0(LinkedList linkedList, int i16, String str, String str2, String str3, String str4, String str5, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new g33();
        lVar.f66575b = new h33();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getcardlistfromapp";
        lVar.f66577d = 1079;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254430d = oVarA;
        g33 g33Var = (g33) oVarA.f66620a.f66594a;
        g33Var.f399583d = linkedList;
        g33Var.f399584e = i16;
        g33Var.f399586g = str;
        g33Var.f399587h = str2;
        g33Var.f399589m = str3;
        g33Var.f399588i = str4;
        g33Var.f399590n = str5;
        g33Var.f399591o = i17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254431e = u0Var;
        return dispatch(sVar, this.f254430d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1079;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetCardListFromApp", "onGYNetEnd, errType = " + i17 + " errCode = " + i18 + " netType = 1079", null);
        if (i17 == 0 && i18 == 0) {
            String str2 = ((h33) this.f254430d.f66621b.f66604a).f400494d;
            this.f254432f = str2;
            if (TextUtils.isEmpty(str2)) {
                m2.e("MicroMsg.NetSceneGetCardListFromApp", "parseRespData json_ret is empty!", null);
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(this.f254432f);
                    this.f254433g = jSONObject.optInt("accept_button_status", 0);
                    this.f254434h = jSONObject.optString("accept_button_wording");
                    this.f254435i = jSONObject.optInt("private_status", 0);
                    this.f254436m = jSONObject.optString("private_wording");
                } catch (JSONException e16) {
                    m2.n("MicroMsg.NetSceneGetCardListFromApp", e16, "", new Object[0]);
                    m2.e("MicroMsg.NetSceneGetCardListFromApp", "parseRespData:" + e16.getMessage(), null);
                }
            }
        }
        this.f254431e.onSceneEnd(i17, i18, str, this);
    }
}
