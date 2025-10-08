package f72;

import org.json.JSONException;
import org.json.JSONObject;
import pp2.xa;
import wq4.k92;
import wq4.ns0;

/* loaded from: classes.dex */
public final class f0 implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f226251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f226252e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f226253f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ us4.n f226254g;

    public f0(h0 h0Var, long j16, int i16, us4.n nVar) {
        this.f226251d = h0Var;
        this.f226252e = j16;
        this.f226253f = i16;
        this.f226254g = nVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) throws JSONException {
        k92 req = (k92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        int i16 = this.f226253f;
        long j16 = this.f226252e;
        h0 h0Var = this.f226251d;
        if (integer == 0) {
            h0Var.b(j16, i16);
        } else {
            Integer numValueOf = Integer.valueOf(ret.getInteger(1));
            Integer num = 4;
            h0Var.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errType", numValueOf != null ? numValueOf.intValue() : -999);
            jSONObject.put("errCode", num != null ? num.intValue() : -999);
            jSONObject.put("errMsg", "");
            h0Var.f226339b.c(j16, i16, jSONObject.toString());
        }
        this.f226254g.a(oh5.f0.f319900a);
    }
}
