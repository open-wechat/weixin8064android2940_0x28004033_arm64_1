package nf3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import j61.i2;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.db0;
import wq4.yb3;
import wq4.zb3;

/* loaded from: classes4.dex */
public class p extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f310931d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f310932e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f310933f;

    /* renamed from: g, reason: collision with root package name */
    public final String f310934g;

    public p(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new yb3();
        lVar.f66575b = new zb3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getproductdiscount";
        lVar.f66577d = i2.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f310932e = oVarA;
        yb3 yb3Var = (yb3) oVarA.f66620a.f66594a;
        yb3Var.f415082d = str;
        this.f310934g = str2;
        yb3Var.f415083e = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f310931d = u0Var;
        return dispatch(sVar, this.f310932e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return i2.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) throws JSONException {
        int i19;
        zb3 zb3Var = (zb3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 == 0 && i18 == 0 && zb3Var.f415920e == 0) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(zb3Var.f415919d).optJSONArray("discount_list");
                if (jSONArrayOptJSONArray != null) {
                    this.f310933f = new LinkedList();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i26 = 0; i26 < length; i26++) {
                        JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i26);
                        db0 db0Var = new db0();
                        db0Var.f397265d = jSONObject.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                        db0Var.f397266e = jSONObject.getInt("fee");
                        this.f310933f.add(db0Var);
                    }
                }
            } catch (Exception unused) {
            }
        }
        if (i18 == 0 && (i19 = zb3Var.f415920e) != 0) {
            str = zb3Var.f415921f;
            i18 = i19;
        }
        this.f310931d.onSceneEnd(i17, i18, str, this);
    }
}
