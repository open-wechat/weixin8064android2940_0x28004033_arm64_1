package v41;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.y0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.x0;

/* loaded from: classes.dex */
public class n extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1452;
    private static final String NAME = "notifyGroupMembers";

    /* renamed from: g, reason: collision with root package name */
    public final int f378251g = je.a.a(this);

    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object C(v41.n r17, android.content.Context r18, java.lang.String r19, java.lang.String r20, java.util.LinkedList r21, java.lang.String r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v41.n.C(v41.n, android.content.Context, java.lang.String, java.lang.String, java.util.LinkedList, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        t8 t8Var = (t8) lVar;
        m2.j("Luggage.JsApiNotifyGroupMembers", "notifyGroupMembers data: " + jSONObject, null);
        if (t8Var == null) {
            m2.s("Luggage.JsApiNotifyGroupMembers", "notifyGroupMembers fail, env is null", null);
            return;
        }
        if (jSONObject == null) {
            m2.s("Luggage.JsApiNotifyGroupMembers", "notifyGroupMembers fail, data is null", null);
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str3 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, u(str2, jSONObject2));
            return;
        }
        Context context = t8Var.getContext();
        if (context == null) {
            m2.s("Luggage.JsApiNotifyGroupMembers", "notifyGroupMembers fail, context is null", null);
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str4 = z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            t8Var.a(i16, u(str2, jSONObject3));
            return;
        }
        h0 h0Var = new h0();
        String strOptString = jSONObject.optString("content", "");
        h0Var.f292782d = strOptString;
        if (strOptString == null || strOptString.length() == 0) {
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str5 = z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 101);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            t8Var.a(i16, u(str2, jSONObject4));
            return;
        }
        LinkedList linkedList = new LinkedList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("atUserList");
        if (jSONArrayOptJSONArray != null) {
            Iterator it = ji5.p.l(0, jSONArrayOptJSONArray.length()).iterator();
            while (((ji5.j) it).hasNext()) {
                linkedList.add(jSONArrayOptJSONArray.optString(((x0) it).b(), ""));
            }
        }
        wg0.a aVarI1 = t8Var.getRuntime().i1(g21.c.class);
        kotlin.jvm.internal.o.d(aVarI1);
        String strD = ((g) ((g21.c) aVarI1)).d();
        wg0.a aVarI12 = t8Var.getRuntime().i1(g21.c.class);
        kotlin.jvm.internal.o.d(aVarI12);
        kotlinx.coroutines.l.d(y0.b(), null, null, new k(jSONObject.optString("userNameType", ShareConstants.DEXMODE_RAW), linkedList, t8Var, h0Var, this, context, strD, ((g) ((g21.c) aVarI12)).c(), i16, null), 3, null);
    }
}
