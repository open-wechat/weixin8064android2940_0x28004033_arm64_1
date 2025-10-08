package nd4;

import org.json.JSONException;
import org.json.JSONObject;
import yg.c1;

/* loaded from: classes11.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f310499d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(c1 c1Var) {
        super(1);
        this.f310499d = c1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        JSONObject subJson = (JSONObject) obj;
        kotlin.jvm.internal.o.g(subJson, "$this$subJson");
        xg.b bVar = this.f310499d.f436320l;
        subJson.put("fg", bVar != null ? Integer.valueOf(bVar.f423237a) : null);
        return oh5.f0.f319900a;
    }
}
