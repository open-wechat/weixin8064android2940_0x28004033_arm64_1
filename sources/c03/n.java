package c03;

import bv4.n0;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import rv2.o0;
import rv2.r0;
import rv2.v0;
import vt2.o1;
import vt2.p1;

/* loaded from: classes12.dex */
public class n extends p {

    /* renamed from: g */
    public String f18967g = "";

    /* renamed from: h */
    public int f18968h = 0;

    /* renamed from: i */
    public final o1 f18969i = new m(this);

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("fail: invalid_data");
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("localIds");
        this.f18967g = jSONObject.optString(TXLivePluginDef.ParamKey.CALL_MANAGER_ID_KEY);
        int iOptInt = jSONObject.optInt("postType");
        this.f18968h = iOptInt;
        m2.j("LiteAppJsApiUploadGameMediaFile", "LiteAppJsApiUploadGameMediaFile identifier:%s postType:%d", this.f18967g, Integer.valueOf(iOptInt));
        if (this.f18968h == 0 || jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            this.f134947f.a("fail: postType or localIds params error");
            return;
        }
        p1 p1Var = (p1) n0.c(p1.class);
        int i16 = this.f18968h;
        o1 o1Var = this.f18969i;
        ((o0) p1Var).getClass();
        v0 v0Var = new v0();
        LinkedList linkedListB = aw2.f.b(jSONArrayOptJSONArray);
        boolean z17 = false;
        if (x8.L0(linkedListB)) {
            m2.e("MicroMsg.Haowan.GameHaowanUploadTask", "localIds is null or empty", null);
        } else if (i16 == 2 || i16 == 1) {
            v0Var.f349988e = o1Var;
            if (i16 == 2) {
                v0Var.f349984a.add((String) linkedListB.get(0));
                if (linkedListB.size() > 1) {
                    v0Var.f349992i = (String) linkedListB.get(1);
                } else {
                    m2.s("MicroMsg.Haowan.GameHaowanUploadTask", "postType == 2 but no thumbnail localId!", null);
                }
            } else {
                v0Var.f349984a.addAll(linkedListB);
            }
            ((t0) t0.f344539d).g(new r0(v0Var, i16));
            z17 = true;
        } else {
            m2.e("MicroMsg.Haowan.GameHaowanUploadTask", "unrecognized posttype:%d", Integer.valueOf(i16));
        }
        if (z17) {
            return;
        }
        this.f134947f.a("fail: upload fail before real upload");
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
