package md2;

import android.content.Context;
import android.content.Intent;
import dz0.qa;
import dz0.w6;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import qb2.nc;
import wq4.cu2;
import wq4.cw2;
import wq4.mn2;
import wq4.qn1;

/* loaded from: classes3.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q2 f304029d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f304030e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f304031f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ cu2 f304032g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f304033h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ tb2.e f304034i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f304035m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f304036n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Context f304037o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(kotlinx.coroutines.q2 q2Var, kotlin.jvm.internal.h0 h0Var, String str, cu2 cu2Var, int i16, tb2.e eVar, long j16, String str2, Context context) {
        super(2);
        this.f304029d = q2Var;
        this.f304030e = h0Var;
        this.f304031f = str;
        this.f304032g = cu2Var;
        this.f304033h = i16;
        this.f304034i = eVar;
        this.f304035m = j16;
        this.f304036n = str2;
        this.f304037o = context;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        qn1 qn1Var = (qn1) obj2;
        kotlinx.coroutines.o2.a(this.f304029d, null, 1, null);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = (com.tencent.mm.ui.widget.dialog.r3) this.f304030e.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (zBooleanValue) {
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            cu2 cu2Var = this.f304032g;
            long j16 = cu2Var.getLong(0);
            boolean zB = uk2.i3.f373753a.B(cu2Var);
            cw2 cw2VarG = qd2.a.f335566a.g(cu2Var);
            int integer = cw2VarG != null ? cw2VarG.getInteger(1) : 0;
            p0Var.getClass();
            String sessionId = this.f304031f;
            kotlin.jvm.internal.o.g(sessionId, "sessionId");
            JSONObject jSONObject = new JSONObject();
            yc2.u3 u3Var = yc2.u3.f434607e;
            jSONObject.put("type", 1007);
            jSONObject.put("session", sessionId);
            jSONObject.put("productid", j16);
            jSONObject.put("seckill", zB ? 1 : 0);
            if (integer > 0) {
                jSONObject.put("buyer", integer);
            }
            JSONObject jSONObject2 = new JSONObject();
            int i16 = this.f304033h;
            jSONObject2.put("entrance", i16);
            yc2.p0.Ma(p0Var, yc2.q3.f434379s, jSONObject.toString(), 0L, jSONObject2.toString(), null, null, null, null, 244, null);
            mn2 mn2Var = new mn2();
            tb2.e eVar = this.f304034i;
            mn2Var.set(0, ((zd2.v0) eVar.a(zd2.v0.class)).f444180m);
            mn2Var.set(4, cu2Var);
            mn2Var.set(1, 1);
            mn2Var.set(2, qn1Var != null ? qn1Var.getString(2) : null);
            mn2Var.set(3, Long.valueOf(this.f304035m));
            mn2Var.set(7, sessionId);
            mn2Var.set(6, String.valueOf(i16));
            mn2Var.set(8, this.f304036n.toString());
            Intent intent = new Intent();
            ((zd2.v0) eVar.a(zd2.v0.class)).E1 = false;
            nc ncVar = nc.f334681a;
            ei0.v0 v0Var = nc.f334685c;
            if (v0Var != null) {
                v0Var.X();
            }
            qb2.d4 d4Var = qb2.d4.f334257a;
            Context context = this.f304037o;
            d4Var.c(context, eVar, 2);
            ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
            v52.p3.f378610a.b(intent, "shop", 0);
            intent.putExtra("KEY_PARAMS_KEY_VALUE", mn2Var.toByteArray());
            intent.putExtra("KEY_PARAMS_SOURCE_TYPE", 3);
            intent.putExtra("KEY_PARAMS_NEED_CLOSE_LIVE", false);
            ((f12.a1) ((qa) bv4.n0.c(qa.class))).Na(context, intent, true);
            ni0.s sVarQ0 = ncVar.q0();
            if (sVarQ0 != null) {
                sVarQ0.a1(true);
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "fxxkshopreport requestId goReplay, " + cu2Var.getString(17), null);
        }
        return oh5.f0.f319900a;
    }
}
