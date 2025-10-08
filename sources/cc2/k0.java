package cc2;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.fe;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.oj1;
import wq4.py1;
import y62.ta;

/* loaded from: classes.dex */
public final class k0 extends dc2.g {

    /* renamed from: h */
    public final String f22374h;

    /* renamed from: i */
    public final int f22375i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22374h = k() ? "anchorlive.more.fansgroup" : "startlive.more.fansgroup";
        this.f22375i = helper.f22557v;
    }

    @Override // dc2.e
    public String g() {
        return this.f22374h;
    }

    @Override // dc2.e
    public boolean l() {
        p8 p8Var = this.f209953a;
        oj1 oj1Var = ((zd2.f2) p8Var.c(zd2.f2.class)).f443767g;
        boolean z16 = oj1Var != null && oj1Var.getBoolean(4);
        if (this.f209954b != 1) {
            return z16;
        }
        com.tencent.mm.plugin.finder.live.viewmodel.w4 w4Var = (com.tencent.mm.plugin.finder.live.viewmodel.w4) p8Var.e(com.tencent.mm.plugin.finder.live.viewmodel.w4.class);
        return ((w4Var != null ? w4Var.P3(8) : false) ^ true) && z16;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        p8 p8Var2 = this.f209953a;
        ta taVar = (ta) p8Var2.e(ta.class);
        if (taVar != null && taVar.R3(py1.FINDER_LIVE_QUEST_COMM_TARGET_TYPE_OPEN_FANS_CLUB)) {
            y62.da daVar = ta.f431769x;
            tb2.e eVar = p8Var2.f22517b;
            ta taVar2 = (ta) p8Var2.e(ta.class);
            daVar.a(eVar, 1, 7, taVar2 != null ? taVar2.f431776s : null, 40);
            int i16 = this.f22375i;
            MMActivity mMActivity = p8Var.f22521d;
            String string = mMActivity.getString(R.string.dxb);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = mMActivity.getString(R.string.mpo);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            r(menu, i16, string, R.raw.icons_outlined_fans, string2, mMActivity.getResources().getColor(R.color.ao));
        } else {
            o(menu, this.f22375i, R.string.dxb, R.raw.icons_outlined_fans);
        }
        if (k()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, yc2.i4.Q, "1", null, 4, null);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa.w4((qa) mVarC2, yc2.r1.N, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
            return;
        }
        bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
        qa qaVar = (qa) mVarC3;
        yc2.a1 a1Var = yc2.a1.f433727e;
        qa.wf(qaVar, 27L, "1", null, 4, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", 1);
        jSONObject.put("type", 1);
        bv4.m mVarC4 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
        qa.wf((qa) mVarC4, 37L, jSONObject.toString(), null, 4, null);
        bv4.m mVarC5 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
        qa.w4((qa) mVarC5, yc2.r1.N, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434239e), null, null, null, null, false, 124, null);
    }

    @Override // dc2.g
    public int u() {
        return this.f22375i;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException, Resources.NotFoundException {
        fe feVar;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        boolean z16 = false;
        if (k()) {
            aj0.b bVar = aj0.b.f3849z4;
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_SHOW_FANS_MODIFY", true);
            p8Var.j(bVar, bundle);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.j5((qa) mVarC, yc2.q1.M, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 1);
            jSONObject.put("type", 2);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa qaVar = (qa) mVarC2;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar, 37L, jSONObject.toString(), null, 4, null);
            bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            qa.j5((qa) mVarC3, yc2.q1.M, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434239e), null, null, null, null, false, 124, null);
            l8 l8Var = p8Var.f22527g;
            if (l8Var != null) {
                if (l8Var.f22422b == null) {
                    MMActivity mMActivity = p8Var.f22521d;
                    View viewFindViewById = mMActivity.findViewById(android.R.id.content);
                    kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                    com.tencent.mm.plugin.finder.live.widget.w3 w3Var = new com.tencent.mm.plugin.finder.live.widget.w3(mMActivity, (ViewGroup) viewFindViewById, null);
                    l8Var.f22422b = w3Var;
                    kotlinx.coroutines.x0 scope = l8Var.f22421a;
                    kotlin.jvm.internal.o.g(scope, "scope");
                    w3Var.f113501b.setScope(scope);
                }
                oj1 oj1Var = ((zd2.f2) p8Var.f22517b.a(zd2.f2.class)).f443767g;
                if (oj1Var != null && oj1Var.getBoolean(1)) {
                    com.tencent.mm.plugin.finder.live.widget.w3 w3Var2 = l8Var.f22422b;
                    if (w3Var2 != null) {
                        w3Var2.c(true);
                    }
                } else {
                    com.tencent.mm.plugin.finder.live.widget.w3 w3Var3 = l8Var.f22422b;
                    if (w3Var3 != null && (feVar = w3Var3.f113502c) != null) {
                        feVar.R();
                    }
                }
            }
        }
        p8 p8Var2 = this.f209953a;
        ta taVar = (ta) p8Var2.e(ta.class);
        if (taVar != null && taVar.R3(py1.FINDER_LIVE_QUEST_COMM_TARGET_TYPE_OPEN_FANS_CLUB)) {
            z16 = true;
        }
        if (z16) {
            y62.da daVar = ta.f431769x;
            tb2.e eVar = p8Var2.f22517b;
            ta taVar2 = (ta) p8Var2.e(ta.class);
            daVar.a(eVar, 2, 7, taVar2 != null ? taVar2.f431776s : null, 40);
        }
    }
}
