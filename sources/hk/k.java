package hk;

import android.app.Activity;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import dl.d4;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.w1;
import oh5.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import rg0.j1;
import vz1.d2;
import vz1.i4;
import wq4.bm0;
import wq4.gl0;
import wq4.hl0;
import wq4.tl0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lhk/k;", "Lcom/tencent/mm/plugin/lite/api/p;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-fav_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class k extends p implements u0 {
    public final LinkedList A(JSONArray jSONArray) throws JSONException {
        LinkedList linkedList = new LinkedList();
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i16);
                    gl0 gl0Var = new gl0();
                    gl0Var.f400016d = jSONObject.optString("excerptKey", "");
                    gl0Var.f400017e = jSONObject.optString(MimeTypes.BASE_TYPE_TEXT, "");
                    gl0Var.f400018f = jSONObject.optString("url", "");
                    if (!x8.K0(gl0Var.f400016d) && !x8.K0(gl0Var.f400017e) && !x8.K0(gl0Var.f400018f)) {
                        linkedList.add(gl0Var);
                    }
                } catch (Exception e16) {
                    m2.e("MicroMsg.LiteAppJsApiFavoriteAction", "parse excerptList item error: " + e16.getMessage(), null);
                }
            }
        }
        return linkedList;
    }

    public final g B(String str, JSONObject data) {
        String string;
        String string2;
        o.g(data, "data");
        HashMap map = new HashMap();
        Iterator<String> itKeys = data.keys();
        o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            o.d(next);
            map.put(next, data.opt(next));
        }
        try {
            Object obj = map.get("jumpInfo");
            l lVarC = C(obj instanceof JSONObject ? (JSONObject) obj : null);
            String str2 = (String) lVarC.f319907d;
            String str3 = (String) lVarC.f319908e;
            Object obj2 = map.get("excerptList");
            LinkedList linkedListA = A(obj2 instanceof JSONArray ? (JSONArray) obj2 : null);
            String strY = y(str);
            Object obj3 = map.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            String strY2 = y(obj3 instanceof String ? (String) obj3 : null);
            Object obj4 = map.get("desc");
            String strY3 = y(obj4 instanceof String ? (String) obj4 : null);
            Object obj5 = map.get(TXLivePluginDef.ParamKey.CALL_MANAGER_ID_KEY);
            String strY4 = y(obj5 instanceof String ? (String) obj5 : null);
            Object obj6 = map.get("bizId");
            Integer num = obj6 instanceof Integer ? (Integer) obj6 : null;
            int iIntValue = num != null ? num.intValue() : 0;
            Object obj7 = map.get("mediaType");
            Integer num2 = obj7 instanceof Integer ? (Integer) obj7 : null;
            int iIntValue2 = num2 != null ? num2.intValue() : 0;
            Object obj8 = map.get("url");
            String strY5 = y(obj8 instanceof String ? (String) obj8 : null);
            Object obj9 = map.get("nickName");
            String strY6 = y(obj9 instanceof String ? (String) obj9 : null);
            Object obj10 = map.get("jumpType");
            Integer num3 = obj10 instanceof Integer ? (Integer) obj10 : null;
            int iIntValue3 = num3 != null ? num3.intValue() : 0;
            Object obj11 = map.get("thumbUrl");
            if (obj11 == null || (string = obj11.toString()) == null) {
                string = "";
            }
            Object obj12 = map.get("transferCtx");
            String str4 = (obj12 == null || (string2 = obj12.toString()) == null) ? "" : string2;
            Object obj13 = map.get("isTransparent");
            Boolean bool = obj13 instanceof Boolean ? (Boolean) obj13 : null;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            Object obj14 = map.get("srcId");
            String str5 = obj14 instanceof String ? (String) obj14 : null;
            String str6 = str5 == null ? "" : str5;
            Object obj15 = map.get("actionType");
            Integer num4 = obj15 instanceof Integer ? (Integer) obj15 : null;
            return new g(strY, strY2, strY3, strY4, iIntValue, iIntValue2, strY5, strY6, iIntValue3, str2, str3, string, str4, zBooleanValue, str6, linkedListA, num4 != null ? num4.intValue() : 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.LiteAppJsApiFavoriteAction", "parseFavoriteAction error: " + e16.getMessage(), null);
            return null;
        }
    }

    public final l C(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            o.f(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                o.d(next);
                map.put(next, jSONObject.opt(next));
            }
        }
        Object obj = map.get(WxaLiteAppInfo.KEY_PAGE);
        String strY = y(obj instanceof String ? (String) obj : null);
        Object obj2 = map.get("query");
        return new l(strY, y(obj2 != null ? obj2.toString() : null));
    }

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        g gVarB;
        if (jSONObject == null || (gVarB = B(str, jSONObject)) == null) {
            return;
        }
        int i16 = gVarB.f262319q;
        if (i16 == 1 || i16 == 3) {
            ((t0) t0.f344539d).B(new i(this, gVarB));
        }
        if (gVarB.f262319q == 2) {
            ((t0) t0.f344539d).B(new j(this, gVarB));
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        d2 d2Var;
        if ((n1Var instanceof i4) && (d2Var = ((i4) n1Var).f387352f) != null && d2Var.field_targetID == hashCode()) {
            j1.d().s(401, this);
            JSONObject jSONObject = new JSONObject();
            if (i16 == 0 && i17 == 0) {
                jSONObject.put("result", true);
                jSONObject.put("errMsg", str);
                jSONObject.put(TXLivePluginDef.ParamKey.CALL_MANAGER_ID_KEY, d2Var.field_sourceId);
            } else {
                jSONObject.put("result", false);
                jSONObject.put("errMsg", str);
                jSONObject.put(TXLivePluginDef.ParamKey.CALL_MANAGER_ID_KEY, d2Var.field_sourceId);
            }
            m2.j("MicroMsg.LiteAppJsApiFavoriteAction", "[onSceneEnd] errType = " + i16 + ", errCode = " + i17 + ", errMsg = " + str + ", favId = " + d2Var.field_id + ", return json = " + jSONObject, null);
            this.f134947f.d(jSONObject, false);
        }
    }

    public final String y(String str) {
        if (str != null) {
            if (x8.K0(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    public final DoFavoriteEvent z(g action, Activity activity, DoFavoriteEvent doFavEvent, tl0 favProtoItem, bm0 sourceItem, hl0 liteAppItem) {
        o.g(action, "action");
        o.g(doFavEvent, "doFavEvent");
        o.g(favProtoItem, "favProtoItem");
        o.g(sourceItem, "sourceItem");
        o.g(liteAppItem, "liteAppItem");
        d4 d4Var = doFavEvent.f51437g;
        String str = action.f262305c;
        d4Var.f212561e = str;
        String str2 = action.f262304b;
        d4Var.f212560d = str2;
        d4Var.f212559c = 24;
        d4Var.f212557a = favProtoItem;
        favProtoItem.o(sourceItem);
        d4Var.f212574r = action.f262315m;
        if (activity != null) {
            d4Var.f212565i = activity;
        }
        d4Var.f212575s = hashCode();
        int i16 = action.f262307e;
        int i17 = 1;
        if (i16 != 1) {
            i17 = 2;
            if (i16 != 2) {
                i17 = 0;
            }
        }
        d4Var.f212576t = i17;
        sourceItem.e(w1.s());
        sourceItem.j(w1.s());
        sourceItem.b(action.f262317o);
        sourceItem.g(37);
        sourceItem.i(action.f262306d);
        sourceItem.c(System.currentTimeMillis());
        liteAppItem.f400871n = action.f262311i;
        liteAppItem.f400872o = action.f262312j;
        liteAppItem.f400866f = action.f262314l;
        liteAppItem.f400873p = action.f262313k;
        liteAppItem.f400864d = action.f262309g;
        liteAppItem.f400870m = str;
        liteAppItem.f400869i = str2;
        liteAppItem.f400867g = action.f262310h;
        liteAppItem.f400868h = action.f262308f;
        liteAppItem.f400865e = i16;
        liteAppItem.f400874q = action.f262303a;
        liteAppItem.f400876s = action.f262316n;
        liteAppItem.f400878u = action.f262318p;
        d4Var.f212557a.P = liteAppItem;
        return doFavEvent;
    }
}
