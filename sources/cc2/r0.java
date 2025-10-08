package cc2;

import com.tencent.mm.R;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22593d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f22594e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f22595f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ us4.n f22596g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(p8 p8Var, t0 t0Var, boolean z16, us4.n nVar) {
        super(2);
        this.f22593d = p8Var;
        this.f22594e = t0Var;
        this.f22595f = z16;
        this.f22596g = nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean z16 = this.f22595f;
        p8 p8Var = this.f22593d;
        if (!zBooleanValue) {
            String string = z16 ? p8Var.f22521d.getResources().getString(R.string.dwl) : p8Var.f22521d.getResources().getString(R.string.dwu);
            kotlin.jvm.internal.o.d(string);
            tw4.u7.b(p8Var.f22521d, string + com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.cud));
        } else if (p8Var.f22519c == 1) {
            if (this.f22594e.k()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("element", 6);
                jSONObject.put("type", 1);
                jSONObject.put("sub_element", 6);
                jSONObject.put("sub_type", z16 ? 2 : 3);
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa.L6((qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
            } else {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("element", 6);
                jSONObject2.put("type", 1);
                jSONObject2.put("sub_element", 5);
                jSONObject2.put("sub_type", z16 ? 6 : 7);
                bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                qa qaVar = (qa) mVarC2;
                yc2.a1 a1Var = yc2.a1.f433727e;
                qa.wf(qaVar, 37L, jSONObject2.toString(), null, 4, null);
            }
        }
        this.f22596g.a(Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}
