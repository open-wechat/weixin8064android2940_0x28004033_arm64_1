package vi0;

import gl.d4;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f382094d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(List list) {
        super(1);
        this.f382094d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject exclusive = (JSONObject) obj;
        kotlin.jvm.internal.o.g(exclusive, "exclusive");
        String strOptString = exclusive.optString(d4.COL_ID);
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = exclusive.optJSONArray("items");
        if (jSONArrayOptJSONArray != null) {
            ys4.c.d(jSONArrayOptJSONArray, new t(arrayList));
        }
        kotlin.jvm.internal.o.d(strOptString);
        if ((strOptString.length() > 0) && (!arrayList.isEmpty())) {
            this.f382094d.add(new m(strOptString, arrayList));
        }
        return oh5.f0.f319900a;
    }
}
