package vi0;

import gl.d4;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f382078d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(List list) {
        super(1);
        this.f382078d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject optionJson = (JSONObject) obj;
        kotlin.jvm.internal.o.g(optionJson, "optionJson");
        String strOptString = optionJson.optString(d4.COL_ID);
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        String strOptString2 = optionJson.optString("displayName");
        kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        this.f382078d.add(new j(strOptString, strOptString2, optionJson.optInt("order")));
        return oh5.f0.f319900a;
    }
}
