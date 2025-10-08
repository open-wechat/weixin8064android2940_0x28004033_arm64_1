package w31;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.address.AddressSelectorContract$AddressNode;
import com.tencent.mm.plugin.appbrand.jsapi.address.AddressSelectorContract$SelectResponse;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.Iterator;
import oh5.f0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c0;

/* loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ y f388773d;

    /* renamed from: e */
    public final /* synthetic */ int f388774e;

    /* renamed from: f */
    public final /* synthetic */ x f388775f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(y yVar, int i16, x xVar) {
        super(1);
        this.f388773d = yVar;
        this.f388774e = i16;
        this.f388775f = xVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        AddressSelectorContract$SelectResponse response = (AddressSelectorContract$SelectResponse) obj;
        kotlin.jvm.internal.o.g(response, "response");
        JSONObject jSONObject = new JSONObject();
        x xVar = this.f388775f;
        xVar.getClass();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("postcode", String.valueOf(response.f74300e));
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        jSONObject2.put("code", jSONArray);
        jSONObject2.put("value", jSONArray2);
        Iterator it = response.f74299d.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                JSONObject jSONObjectPut = jSONObject.put("value", jSONObject2);
                String str = TextUtils.isEmpty(null) ? "ok" : null;
                if (str == null) {
                    str = "";
                }
                String str2 = z.f182616a;
                if (jSONObjectPut == null) {
                    jSONObjectPut = new JSONObject();
                }
                try {
                    jSONObjectPut.put("errno", 0);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                this.f388773d.a(this.f388774e, xVar.u(str, jSONObjectPut));
                return f0.f319900a;
            }
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            AddressSelectorContract$AddressNode addressSelectorContract$AddressNode = (AddressSelectorContract$AddressNode) next;
            jSONArray2.put(i16, addressSelectorContract$AddressNode.f74294d);
            jSONArray.put(i16, String.valueOf(addressSelectorContract$AddressNode.f74295e));
            i16 = i17;
        }
    }
}
