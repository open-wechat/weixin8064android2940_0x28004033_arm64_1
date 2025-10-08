package vi0;

import android.graphics.Color;
import gl.d4;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oh5.o f382111d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(oh5.o oVar) {
        super(1);
        this.f382111d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONArray jSONArrayOptJSONArray3;
        JSONObject itemInfo = (JSONObject) obj;
        kotlin.jvm.internal.o.g(itemInfo, "itemInfo");
        JSONObject jSONObjectOptJSONObject = itemInfo.optJSONObject("attributes");
        ArrayList arrayList = new ArrayList();
        if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("optionGroups")) != null) {
            ys4.c.d(jSONArrayOptJSONArray3, new r(arrayList));
        }
        if (arrayList.size() > 1) {
            ph5.g0.t(arrayList, new v());
        }
        ArrayList arrayList2 = new ArrayList();
        if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("options")) != null) {
            ys4.c.d(jSONArrayOptJSONArray2, new s(arrayList2, this.f382111d));
        }
        if (arrayList2.size() > 1) {
            ph5.g0.t(arrayList2, new w());
        }
        ArrayList arrayList3 = new ArrayList();
        if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("exclusiveGroups")) != null) {
            ys4.c.d(jSONArrayOptJSONArray, new u(arrayList3));
        }
        String strOptString = itemInfo.optString(d4.COL_ID);
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        String strOptString2 = itemInfo.optString("displayName");
        kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        int color = Color.parseColor(itemInfo.optString("uiBackgroundColor"));
        int iOptInt = itemInfo.optInt("order");
        String strOptString3 = itemInfo.optString("resourcePath");
        kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
        ((ArrayList) d0.f381970f).add(new h(strOptString, strOptString2, color, iOptInt, strOptString3, arrayList, arrayList2, arrayList3));
        return oh5.f0.f319900a;
    }
}
