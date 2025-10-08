package vi0;

import android.graphics.Color;
import gl.d4;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oh5.o f382073d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(oh5.o oVar) {
        super(1);
        this.f382073d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        JSONObject itemInfo = (JSONObject) obj;
        kotlin.jvm.internal.o.g(itemInfo, "itemInfo");
        String strOptString = itemInfo.optString("resourcePath");
        String strOptString2 = itemInfo.optString(d4.COL_ID);
        kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        if (strOptString == null || strOptString.length() == 0) {
            str = "";
        } else {
            str = ((String) this.f382073d.f319917f) + '/' + strOptString;
        }
        String str2 = str;
        String strOptString3 = itemInfo.optString("displayName");
        kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
        JSONObject jSONObjectOptJSONObject = itemInfo.optJSONObject("attributes");
        double d16 = 100;
        int iOptDouble = (int) ((jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optDouble("defaultValue", 0.0d) : 0.0d) * d16);
        int color = Color.parseColor(itemInfo.optString("uiBackgroundColor"));
        int iOptInt = itemInfo.optInt("order");
        String strOptString4 = itemInfo.optString("badgeId");
        kotlin.jvm.internal.o.f(strOptString4, "optString(...)");
        JSONObject jSONObjectOptJSONObject2 = itemInfo.optJSONObject("attributes");
        ((ArrayList) t0.f382090g).add(new i0(strOptString2, str2, strOptString3, iOptDouble, color, iOptInt, strOptString4, (int) ((jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optDouble("defaultValue", 0.0d) : 0.0d) * d16)));
        return oh5.f0.f319900a;
    }
}
