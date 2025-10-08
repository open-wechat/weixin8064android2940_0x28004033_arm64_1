package cc2;

import com.tencent.mm.R;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22306d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p8 f22307e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m1 f22308f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ us4.n f22309g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(boolean z16, p8 p8Var, m1 m1Var, us4.n nVar) {
        super(2);
        this.f22306d = z16;
        this.f22307e = p8Var;
        this.f22308f = m1Var;
        this.f22309g = nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        int i16;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean z16 = this.f22306d;
        String string = z16 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dxa) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dx9);
        kotlin.jvm.internal.o.d(string);
        p8 p8Var = this.f22307e;
        kotlin.jvm.internal.o.d(z16 ? p8Var.f22521d.getResources().getString(R.string.dne) : p8Var.f22521d.getResources().getString(R.string.dnc));
        if (zBooleanValue) {
            if (this.f22308f.f209954b == 1) {
                Integer num = 1;
                i16 = z16 ? 8 : 9;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("element", 6);
                if (num != null) {
                    num.intValue();
                    jSONObject.put("type", num.intValue());
                }
                jSONObject.put("sub_element", 6);
                jSONObject.put("sub_type", i16);
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa qaVar = (qa) mVarC;
                yc2.a1 a1Var = yc2.a1.f433727e;
                qa.wf(qaVar, 37L, jSONObject.toString(), null, 4, null);
            } else {
                Integer num2 = 1;
                i16 = z16 ? 8 : 9;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("element", 6);
                if (num2 != null) {
                    num2.intValue();
                    jSONObject2.put("type", num2.intValue());
                }
                jSONObject2.put("sub_element", 6);
                jSONObject2.put("sub_type", i16);
                bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                qa.L6((qa) mVarC2, yc2.i4.f434030x1, jSONObject2.toString(), null, 4, null);
                bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                qa qaVar2 = (qa) mVarC3;
                yc2.i4 i4Var = yc2.i4.f434013p1;
                JSONObject jSONObject3 = new JSONObject();
                yc2.c1[] c1VarArr = yc2.c1.f433768d;
                jSONObject3.put("type", z16 ? "0" : "1");
                qa.L6(qaVar2, i4Var, jSONObject3.toString(), null, 4, null);
            }
        } else {
            tw4.u7.b(p8Var.f22521d, string + com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.cud));
        }
        this.f22309g.a(Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}
