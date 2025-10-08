package vi0;

import gl.d4;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f381983d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(List list) {
        super(1);
        this.f381983d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject itemInfo = (JSONObject) obj;
        kotlin.jvm.internal.o.g(itemInfo, "itemInfo");
        String strOptString = itemInfo.optString(d4.COL_ID);
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        this.f381983d.add(new a(strOptString, itemInfo.optInt("baselineVersion"), itemInfo.optInt("currentVersion")));
        return oh5.f0.f319900a;
    }
}
