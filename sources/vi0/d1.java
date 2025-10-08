package vi0;

import android.graphics.Color;
import gl.d4;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f381977d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oh5.o f381978e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f381979f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(List list, oh5.o oVar, String str) {
        super(1);
        this.f381977d = list;
        this.f381978e = oVar;
        this.f381979f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject subJson = (JSONObject) obj;
        kotlin.jvm.internal.o.g(subJson, "subJson");
        String strOptString = subJson.optString(d4.COL_ID);
        String strOptString2 = subJson.optString("displayName");
        int color = Color.parseColor(subJson.optString("uiBackgroundColor"));
        int iOptInt = subJson.optInt("order");
        String strOptString3 = subJson.optString("resourcePath");
        JSONObject jSONObjectOptJSONObject = subJson.optJSONObject("attributes");
        int iOptInt2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("objectType") : 0;
        JSONObject jSONObjectOptJSONObject2 = subJson.optJSONObject("attributes");
        int iOptDouble = (int) ((jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optDouble("defaultValue", 0.0d) : 0.0d) * 100);
        kotlin.jvm.internal.o.d(strOptString);
        if (strOptString.length() > 0) {
            kotlin.jvm.internal.o.d(strOptString2);
            kotlin.jvm.internal.o.d(strOptString3);
            this.f381977d.add(new x0(strOptString, strOptString2, color, iOptInt, strOptString3, iOptInt2, iOptDouble, ((String) this.f381978e.f319917f) + '/' + this.f381979f + '/' + strOptString3 + "/icon.png"));
        }
        return oh5.f0.f319900a;
    }
}
