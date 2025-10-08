package q92;

import android.content.res.Resources;
import bv4.n0;
import ei0.v0;
import k72.r0;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import md2.k4;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import qb2.nc;
import yc2.i4;
import yc2.p0;
import yc2.q3;

/* loaded from: classes3.dex */
public final class f implements p82.e {

    /* renamed from: a */
    public final ka2.w f333904a;

    /* renamed from: b */
    public final oh5.g f333905b;

    /* renamed from: c */
    public final oh5.g f333906c;

    /* renamed from: d */
    public final oh5.g f333907d;

    public f(ka2.w plugin) {
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f333904a = plugin;
        this.f333905b = oh5.h.a(new c(this));
        this.f333906c = oh5.h.a(new e(this));
        this.f333907d = oh5.h.a(new d(this));
    }

    @Override // p82.e
    public x0 a() {
        x0 x0VarA = this.f333904a.a();
        return x0VarA == null ? y0.b() : x0VarA;
    }

    @Override // p82.e
    public void b(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f333904a.v1().b(callback);
    }

    @Override // p82.e
    public kotlinx.coroutines.flow.j c() {
        return ((ae2.g) this.f333904a.S0().a(ae2.g.class)).f2611i;
    }

    @Override // p82.e
    public void d(boolean z16) throws JSONException {
        if (k4.f304092a.B1()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", z16 ? 2 : 1);
            jSONObject.put("pos", 1);
            bv4.m mVarC = n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, i4.Q1, jSONObject.toString(), null, 4, null);
            return;
        }
        bv4.m mVarC2 = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        p0 p0Var = (p0) mVarC2;
        q3 q3Var = q3.f434356h2;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", z16 ? 2 : 1);
        jSONObject2.put("pos", 1);
        p0.Ma(p0Var, q3Var, jSONObject2.toString(), 0L, null, null, null, null, null, 252, null);
    }

    @Override // p82.e
    public kotlinx.coroutines.flow.j e() {
        return ((ae2.g) this.f333904a.S0().a(ae2.g.class)).f2609g;
    }

    @Override // p82.e
    public b92.n0 f() {
        return (b92.n0) ((oh5.n) this.f333905b).getValue();
    }

    @Override // p82.e
    public void g() {
        this.f333904a.t1();
    }

    @Override // p82.e
    public boolean h() {
        return false;
    }

    @Override // p82.e
    public void i() throws Resources.NotFoundException {
        r0 r0Var = (r0) this.f333904a.T0(r0.class);
        if (r0Var != null) {
            r0Var.f4(5);
        }
    }

    @Override // p82.e
    public boolean j() {
        ka2.w wVar = this.f333904a;
        v0 v0VarY0 = wVar.Y0();
        if (v0VarY0 != null) {
            return v0VarY0.D.g(Long.valueOf(((zd2.x0) wVar.P0(zd2.x0.class)).f444317q.getLong(0)));
        }
        return false;
    }

    @Override // p82.e
    public kotlinx.coroutines.flow.j k() {
        return ((ae2.g) this.f333904a.S0().a(ae2.g.class)).D;
    }

    public final void l(int i16) {
        bv4.m mVarC = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p0 p0Var = (p0) mVarC;
        q3 q3Var = q3.D2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        nc ncVar = nc.f334681a;
        v0 v0Var = nc.f334685c;
        boolean z16 = false;
        if (v0Var != null && v0Var.V()) {
            z16 = true;
        }
        jSONObject.put("status", z16 ? 1 : 2);
        p0.Ma(p0Var, q3Var, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }
}
