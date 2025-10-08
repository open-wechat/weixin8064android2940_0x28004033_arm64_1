package vi0;

import gl.d4;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final y f382120d = new y();

    public y() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject itemInfo = (JSONObject) obj;
        kotlin.jvm.internal.o.g(itemInfo, "itemInfo");
        List list = d0.f381975k;
        String strOptString = itemInfo.optString(d4.COL_ID);
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        ((ArrayList) list).add(new a(strOptString, itemInfo.optInt("baselineVersion"), itemInfo.optInt("currentVersion")));
        return oh5.f0.f319900a;
    }
}
