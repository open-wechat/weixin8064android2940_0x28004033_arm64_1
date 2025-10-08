package cc2;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.py1;
import y62.ta;

/* loaded from: classes.dex */
public final class b0 extends dc2.g {

    /* renamed from: h */
    public final int f22078h;

    /* renamed from: i */
    public final String f22079i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22078h = helper.V;
        this.f22079i = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22079i;
    }

    @Override // dc2.e
    public boolean l() {
        return ((zd2.x0) this.f209953a.c(zd2.x0.class)).P3();
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        if (z()) {
            int i16 = this.f22078h;
            MMActivity mMActivity = p8Var.f22521d;
            String string = mMActivity.getString(R.string.dw8);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = mMActivity.getString(R.string.mpo);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            r(menu, i16, string, R.raw.finder_icons_request_link_mic, string2, mMActivity.getResources().getColor(R.color.ao));
        } else {
            int i17 = this.f22078h;
            String string3 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dw8);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            q(menu, i17, string3, R.raw.finder_icons_request_link_mic, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.FG_0));
        }
        if (k()) {
            c7.a(c7.f22139a, 12, 1, null, 4, null);
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 9);
            jSONObject.put("type", 1);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar, 37L, jSONObject.toString(), null, 4, null);
        }
        if (z()) {
            y62.da daVar = ta.f431769x;
            p8 p8Var2 = this.f209953a;
            tb2.e eVar = p8Var2.f22517b;
            ta taVar = (ta) p8Var2.e(ta.class);
            daVar.a(eVar, 1, 7, taVar != null ? taVar.f431776s : null, 18);
        }
    }

    @Override // dc2.g
    public int u() {
        return this.f22078h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        boolean z16 = z();
        p8 p8Var2 = this.f209953a;
        if (z16) {
            y62.da daVar = ta.f431769x;
            tb2.e eVar = p8Var2.f22517b;
            ta taVar = (ta) p8Var2.e(ta.class);
            daVar.a(eVar, 2, 7, taVar != null ? taVar.f431776s : null, 18);
        }
        if (k()) {
            c7.a(c7.f22139a, 12, 2, null, 4, null);
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 9);
            jSONObject.put("type", 2);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar, 37L, jSONObject.toString(), null, 4, null);
        }
        if (((zd2.v0) p8Var2.c(zd2.v0.class)).E4()) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            tw4.u7.makeText(context, context.getResources().getString(R.string.mk_), 0).show();
        } else {
            y62.q2 q2Var = (y62.q2) p8Var.e(y62.q2.class);
            if (q2Var != null) {
                q2Var.N3(this.f209954b, ((zd2.v0) p8Var.c(zd2.v0.class)).f444195p, ((zd2.d4) p8Var.c(zd2.d4.class)).T.f405538g, a0.f22045d);
            }
        }
    }

    public final boolean z() {
        ta taVar = (ta) this.f209953a.e(ta.class);
        return taVar != null && taVar.R3(py1.FINDER_LIVE_QUEST_COMM_TARGET_TYPE_MIC_COUNT);
    }
}
