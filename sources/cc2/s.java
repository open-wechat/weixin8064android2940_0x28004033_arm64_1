package cc2;

import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22612d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f22613e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p8 f22614f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ us4.n f22615g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(boolean z16, y yVar, p8 p8Var, us4.n nVar) {
        super(2);
        this.f22612d = z16;
        this.f22613e = yVar;
        this.f22614f = p8Var;
        this.f22615g = nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            boolean z16 = this.f22612d;
            yc2.q1 q1Var = z16 ? yc2.q1.B : yc2.q1.C;
            yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
            y yVar = this.f22613e;
            qa.j5(qaVar, q1Var, h0Var.Ia(yVar.k() ? yc2.p1.f434240f : yc2.p1.f434239e), null, null, null, null, false, 124, null);
            if (this.f22614f.f22519c == 1) {
                if (z16) {
                    ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                    yc2.h0.f433913i.T.f434265r++;
                    if (yVar.k()) {
                        bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                        qa qaVar2 = (qa) mVarC2;
                        yc2.i4 i4Var = yc2.i4.f434005h;
                        yc2.b1[] b1VarArr = yc2.b1.f433758d;
                        qa.L6(qaVar2, i4Var, String.valueOf(2), null, 4, null);
                        Integer num = 1;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("element", 13);
                        if (num != null) {
                            num.intValue();
                            jSONObject.put("type", num.intValue());
                        }
                        jSONObject.put("sub_element", 1);
                        jSONObject.put("sub_type", 1);
                        bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                        qa.L6((qa) mVarC3, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
                    } else {
                        Integer num2 = 1;
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("element", 5);
                        if (num2 != null) {
                            num2.intValue();
                            jSONObject2.put("type", num2.intValue());
                        }
                        jSONObject2.put("sub_element", 1);
                        jSONObject2.put("sub_type", 1);
                        bv4.m mVarC4 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                        qa qaVar3 = (qa) mVarC4;
                        yc2.a1 a1Var = yc2.a1.f433727e;
                        qa.wf(qaVar3, 37L, jSONObject2.toString(), null, 4, null);
                    }
                } else {
                    ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                    yc2.h0.f433913i.T.f434264q++;
                    if (yVar.k()) {
                        bv4.m mVarC5 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
                        qa qaVar4 = (qa) mVarC5;
                        yc2.i4 i4Var2 = yc2.i4.f434005h;
                        yc2.b1[] b1VarArr2 = yc2.b1.f433758d;
                        qa.L6(qaVar4, i4Var2, String.valueOf(1), null, 4, null);
                        Integer num3 = 1;
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("element", 13);
                        if (num3 != null) {
                            num3.intValue();
                            jSONObject3.put("type", num3.intValue());
                        }
                        jSONObject3.put("sub_element", 1);
                        jSONObject3.put("sub_type", 2);
                        bv4.m mVarC6 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC6, "getService(...)");
                        qa.L6((qa) mVarC6, yc2.i4.f434030x1, jSONObject3.toString(), null, 4, null);
                    } else {
                        Integer num4 = 1;
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("element", 5);
                        if (num4 != null) {
                            num4.intValue();
                            jSONObject4.put("type", num4.intValue());
                        }
                        jSONObject4.put("sub_element", 1);
                        jSONObject4.put("sub_type", 2);
                        bv4.m mVarC7 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC7, "getService(...)");
                        qa qaVar5 = (qa) mVarC7;
                        yc2.a1 a1Var2 = yc2.a1.f433727e;
                        qa.wf(qaVar5, 37L, jSONObject4.toString(), null, 4, null);
                    }
                }
            }
        }
        this.f22615g.a(Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}
