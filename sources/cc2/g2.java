package cc2;

import android.content.res.Resources;
import com.tencent.mm.R;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.k21;

/* loaded from: classes.dex */
public final class g2 extends dc2.g {

    /* renamed from: l */
    public static final d2 f22260l = new d2(null);

    /* renamed from: m */
    public static String f22261m = "";

    /* renamed from: h */
    public k21 f22262h;

    /* renamed from: i */
    public kotlinx.coroutines.q2 f22263i;

    /* renamed from: j */
    public final int f22264j;

    /* renamed from: k */
    public final String f22265k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22264j = helper.W;
        this.f22265k = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22265k;
    }

    @Override // dc2.e
    public boolean l() {
        if (!k()) {
            com.tencent.mm.plugin.finder.live.viewmodel.w4 w4Var = (com.tencent.mm.plugin.finder.live.viewmodel.w4) this.f209953a.e(com.tencent.mm.plugin.finder.live.viewmodel.w4.class);
            if (w4Var != null ? w4Var.P3(5) : false) {
                return false;
            }
        }
        return true;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws JSONException, Resources.NotFoundException {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        int i16 = this.f22264j;
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e8o);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        q(menu, i16, string, R.raw.icons_finder_live_notice, p8Var.f22521d.getResources().getColor(R.color.FG_0));
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        yc2.h4 h4Var = yc2.h0.f433913i;
        yc2.i1 i1Var = k() ? yc2.i1.f433979i : yc2.i1.f433978h;
        h4Var.getClass();
        h4Var.f433948e0 = i1Var;
        if (k()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 14);
            jSONObject.put("type", 1);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
        } else {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("element", 10);
            jSONObject2.put("type", 1);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa qaVar = (qa) mVarC2;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar, 37L, jSONObject2.toString(), null, 4, null);
        }
        kotlinx.coroutines.x0 x0VarH = h();
        if (x0VarH != null) {
            this.f22263i = kotlinx.coroutines.l.d(x0VarH, null, null, new e2(this, p8Var, null), 3, null);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(p8Var.f22515a, "addItem: scope is null, scene=" + this.f209954b, null);
        }
    }

    @Override // dc2.g
    public int u() {
        return this.f22264j;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        if (k()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 14);
            jSONObject.put("type", 2);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
        } else {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("element", 10);
            jSONObject2.put("type", 2);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf((qa) mVarC2, 37L, jSONObject2.toString(), null, 4, null);
        }
        kotlinx.coroutines.x0 x0VarH = h();
        if (x0VarH != null) {
            kotlinx.coroutines.l.d(x0VarH, null, null, new f2(this, p8Var, null), 3, null);
        }
    }
}
