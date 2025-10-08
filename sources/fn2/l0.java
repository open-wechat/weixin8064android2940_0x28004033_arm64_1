package fn2;

import dh.t0;
import org.json.JSONException;
import org.json.JSONObject;
import yg.o2;

/* loaded from: classes11.dex */
public final class l0 implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f232138a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f232139b;

    public l0(m0 m0Var, JSONObject jSONObject) {
        this.f232138a = m0Var;
        this.f232139b = jSONObject;
    }

    @Override // dh.t0
    public void accept(Object obj) throws JSONException {
        o2 o2Var = (o2) obj;
        double d16 = ((bh.g) o2Var.f436476c).d();
        m0 m0Var = this.f232138a;
        float fE = m0.e(m0Var, d16);
        bh.g gVar = (bh.g) o2Var.f436476c;
        Number number = gVar.f15824g.f436542a;
        kotlin.jvm.internal.o.f(number, "get(...)");
        float fE2 = m0.e(m0Var, number.doubleValue());
        Number number2 = gVar.f15828i.f436542a;
        kotlin.jvm.internal.o.f(number2, "get(...)");
        float fE3 = m0.e(m0Var, number2.doubleValue());
        Number number3 = gVar.f15830j.f436542a;
        kotlin.jvm.internal.o.f(number3, "get(...)");
        float fE4 = m0.e(m0Var, number3.doubleValue());
        Number number4 = gVar.f15842p.f436542a;
        kotlin.jvm.internal.o.f(number4, "get(...)");
        float fE5 = m0.e(m0Var, number4.doubleValue());
        Number number5 = gVar.f15844q.f436542a;
        kotlin.jvm.internal.o.f(number5, "get(...)");
        float fE6 = m0.e(m0Var, number5.doubleValue());
        Float fValueOf = Float.valueOf(fE);
        JSONObject jSONObject = this.f232139b;
        jSONObject.put("totalMah", fValueOf);
        jSONObject.put("cpuMah", Float.valueOf(fE2));
        jSONObject.put("mobileMah", Float.valueOf(fE3));
        jSONObject.put("wifiMah", Float.valueOf(fE4));
        jSONObject.put("audioMah", Float.valueOf(fE5));
        jSONObject.put("videoMah", Float.valueOf(fE6));
    }
}
