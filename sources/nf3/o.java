package nf3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.wb3;
import wq4.xb3;

/* loaded from: classes13.dex */
public class o extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f310926d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f310927e;

    /* renamed from: f, reason: collision with root package name */
    public final String f310928f;

    /* renamed from: g, reason: collision with root package name */
    public t f310929g;

    /* renamed from: h, reason: collision with root package name */
    public List f310930h;

    public o(t tVar, String str, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wb3();
        lVar.f66575b = new xb3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getproductdetail";
        lVar.f66577d = 553;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f310927e = oVarA;
        wb3 wb3Var = (wb3) oVarA.f66620a.f66594a;
        this.f310928f = str;
        wb3Var.f413269d = str;
        wb3Var.f413270e = i16;
        this.f310929g = tVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f310926d = u0Var;
        return dispatch(sVar, this.f310927e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 553;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) throws JSONException {
        int i19;
        xb3 xb3Var = (xb3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (!x8.K0(xb3Var.f414186d)) {
            this.f310929g = t.b(this.f310929g, xb3Var.f414186d);
        }
        if (i18 == 0 && (i19 = xb3Var.f414187e) != 0) {
            str = xb3Var.f414188f;
            i18 = i19;
        }
        if (!x8.K0(xb3Var.f414189g)) {
            String str2 = xb3Var.f414189g;
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONObject(str2).getJSONArray("group_list");
                int length = jSONArray.length();
                for (int i26 = 0; i26 < length; i26++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i26);
                    v vVar = new v();
                    vVar.f310961a = jSONObject.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                    JSONArray jSONArray2 = jSONObject.getJSONArray(oa.b.ITEM_LIST);
                    int length2 = jSONArray2.length();
                    for (int i27 = 0; i27 < length2; i27++) {
                        JSONObject jSONObject2 = jSONArray2.getJSONObject(i27);
                        u uVar = new u();
                        uVar.f310956a = jSONObject2.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                        uVar.f310958c = jSONObject2.getInt("jump_type");
                        uVar.f310960e = jSONObject2.getString("native_url_args");
                        uVar.f310957b = jSONObject2.getString("icon_url");
                        uVar.f310959d = jSONObject2.getString("h5_url");
                        ((ArrayList) vVar.f310962b).add(uVar);
                    }
                    arrayList.add(vVar);
                }
            } catch (Exception unused) {
                arrayList = null;
            }
            this.f310930h = arrayList;
        }
        this.f310926d.onSceneEnd(i17, i18, str, this);
    }
}
