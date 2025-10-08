package nd4;

import org.json.JSONException;
import org.json.JSONObject;
import yg.c1;

/* loaded from: classes11.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f310497d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f310498e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(c1 c1Var, boolean z16) {
        super(1);
        this.f310497d = c1Var;
        this.f310498e = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        JSONObject subJson = (JSONObject) obj;
        kotlin.jvm.internal.o.g(subJson, "$this$subJson");
        c1 c1Var = this.f310497d;
        xg.b bVar = c1Var.f436320l;
        subJson.put("charge", bVar != null ? Integer.valueOf(bVar.f423241e) : null);
        if (this.f310498e) {
            xg.b bVar2 = c1Var.f436320l;
            subJson.put("screenOff", bVar2 != null ? Integer.valueOf(bVar2.f423243g) : null);
        }
        return oh5.f0.f319900a;
    }
}
