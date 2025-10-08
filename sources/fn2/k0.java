package fn2;

import dh.t0;
import org.json.JSONException;
import org.json.JSONObject;
import yg.o2;

/* loaded from: classes11.dex */
public final class k0 implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONObject f232130a;

    public k0(JSONObject jSONObject) {
        this.f232130a = jSONObject;
    }

    @Override // dh.t0
    public void accept(Object obj) throws JSONException {
        o2 o2Var = (o2) obj;
        Integer num = (Integer) ((vg.b) o2Var.f436476c).f381475d.f436542a;
        kotlin.jvm.internal.o.d(num);
        int iIntValue = num.intValue();
        JSONObject jSONObject = this.f232130a;
        jSONObject.put("battLevelDetal", iIntValue);
        jSONObject.put("startPower", ((vg.b) o2Var.f436474a).f381475d.f436542a.intValue());
        jSONObject.put("endPower", ((vg.b) o2Var.f436475b).f381475d.f436542a.intValue());
    }
}
