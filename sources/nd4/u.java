package nd4;

import org.json.JSONException;
import org.json.JSONObject;
import yg.c1;

/* loaded from: classes11.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f310500d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(c1 c1Var) {
        super(1);
        this.f310500d = c1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        JSONObject subJson = (JSONObject) obj;
        kotlin.jvm.internal.o.g(subJson, "$this$subJson");
        c1 c1Var = this.f310500d;
        xg.b bVar = c1Var.f436320l;
        subJson.put("top1", bVar != null ? bVar.f423245i : null);
        xg.b bVar2 = c1Var.f436320l;
        subJson.put("ratio1", bVar2 != null ? Integer.valueOf(bVar2.f423246j) : null);
        xg.b bVar3 = c1Var.f436320l;
        subJson.put("top2", bVar3 != null ? bVar3.f423247k : null);
        xg.b bVar4 = c1Var.f436320l;
        subJson.put("ratio2", bVar4 != null ? Integer.valueOf(bVar4.f423248l) : null);
        return oh5.f0.f319900a;
    }
}
