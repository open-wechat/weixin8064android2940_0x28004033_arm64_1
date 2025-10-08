package cc2;

import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22146d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f22147e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f22148f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ us4.n f22149g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(p8 p8Var, f0 f0Var, boolean z16, us4.n nVar) {
        super(2);
        this.f22146d = p8Var;
        this.f22147e = f0Var;
        this.f22148f = z16;
        this.f22149g = nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = this.f22146d.f22515a;
        StringBuilder sb6 = new StringBuilder("modifyAnchorStatusFlag: succ=");
        sb6.append(zBooleanValue);
        sb6.append(", isAnchorLiving=");
        f0 f0Var = this.f22147e;
        sb6.append(f0Var.k());
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (zBooleanValue) {
            boolean zK = f0Var.k();
            boolean z16 = this.f22148f;
            if (zK) {
                y62.l9 l9Var = (y62.l9) f0Var.f209953a.e(y62.l9.class);
                if (l9Var != null) {
                    l9Var.P3();
                }
                Integer num = 1;
                int i16 = z16 ? 2 : 3;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("element", 6);
                if (num != null) {
                    num.intValue();
                    jSONObject.put("type", num.intValue());
                }
                jSONObject.put("sub_element", 8);
                jSONObject.put("sub_type", i16);
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa.L6((qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
            } else {
                Integer num2 = 2;
                int i17 = z16 ? 10 : 11;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("element", 6);
                if (num2 != null) {
                    num2.intValue();
                    jSONObject2.put("type", num2.intValue());
                }
                jSONObject2.put("sub_element", 7);
                jSONObject2.put("sub_type", i17);
                bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                qa qaVar = (qa) mVarC2;
                yc2.a1 a1Var = yc2.a1.f433727e;
                qa.wf(qaVar, 37L, jSONObject2.toString(), null, 4, null);
            }
        }
        this.f22149g.a(Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}
