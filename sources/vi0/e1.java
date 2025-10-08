package vi0;

import android.graphics.Color;
import gl.d4;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oh5.o f381981d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(oh5.o oVar) {
        super(1);
        this.f381981d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        String str2;
        String str3;
        double dOptDouble;
        JSONArray jSONArrayOptJSONArray;
        JSONObject itemInfo = (JSONObject) obj;
        kotlin.jvm.internal.o.g(itemInfo, "itemInfo");
        String strOptString = itemInfo.optString("resourcePath");
        String strOptString2 = itemInfo.optString(d4.COL_ID);
        kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        String strOptString3 = itemInfo.optString("displayName");
        kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
        int color = Color.parseColor(itemInfo.optString("uiBackgroundColor"));
        int iOptInt = itemInfo.optInt("order");
        String strOptString4 = itemInfo.optString("badgeId");
        kotlin.jvm.internal.o.f(strOptString4, "optString(...)");
        boolean z16 = strOptString == null || strOptString.length() == 0;
        String str4 = "";
        oh5.o oVar = this.f381981d;
        if (z16) {
            str = "";
        } else {
            str = ((String) oVar.f319917f) + '/' + strOptString;
        }
        if (!(strOptString == null || strOptString.length() == 0)) {
            str4 = ((String) oVar.f319917f) + '/' + strOptString + "/filter";
        }
        JSONObject jSONObjectOptJSONObject = itemInfo.optJSONObject("attributes");
        double d16 = 100;
        String str5 = str4;
        int iOptDouble = (int) ((jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optDouble("defaultMakeupValue", 0.0d) : 0.0d) * d16);
        JSONObject jSONObjectOptJSONObject2 = itemInfo.optJSONObject("attributes");
        if (jSONObjectOptJSONObject2 != null) {
            str2 = strOptString4;
            str3 = str;
            dOptDouble = jSONObjectOptJSONObject2.optDouble("defaultFilterValue", 0.0d);
        } else {
            str2 = strOptString4;
            str3 = str;
            dOptDouble = 0.0d;
        }
        int i16 = (int) (dOptDouble * d16);
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObjectOptJSONObject3 = itemInfo.optJSONObject("attributes");
        if (jSONObjectOptJSONObject3 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("options")) != null) {
            ys4.c.d(jSONArrayOptJSONArray, new d1(arrayList, oVar, strOptString));
        }
        ((ArrayList) i1.f382034f).add(new w0(strOptString2, strOptString3, color, iOptInt, str2, str3, str5, iOptDouble, i16, arrayList));
        return oh5.f0.f319900a;
    }
}
