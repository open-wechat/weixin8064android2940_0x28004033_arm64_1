package cc2;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.hu1;
import wq4.os0;
import wq4.py1;
import y62.ta;

/* loaded from: classes.dex */
public final class g4 extends dc2.g {

    /* renamed from: h */
    public final int f22272h;

    /* renamed from: i */
    public final String f22273i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22272h = helper.f22559w;
        this.f22273i = k() ? "anchorlive.more.giftwish" : "startlive.more.giftwish";
    }

    public final boolean A(p8 p8Var) {
        b32.s1 s1VarC;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        os0 os0Var = ((zd2.v0) p8Var.f22517b.a(zd2.v0.class)).U1;
        boolean z16 = os0Var != null ? os0Var.getBoolean(0) : true;
        md2.k4 k4Var = md2.k4.f304092a;
        l8 l8Var = p8Var.f22527g;
        boolean zY = ah0.v.y((int) ((l8Var == null || (s1VarC = l8Var.c()) == null) ? 0L : s1VarC.field_liveSwitchFlag), 16384);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "isWishEnable isBlueAccount " + z16 + " isWishFlagEnable: " + zY, null);
        return zY && z16;
    }

    @Override // dc2.e
    public String g() {
        return this.f22273i;
    }

    @Override // dc2.e
    public boolean l() {
        boolean zK = k();
        p8 p8Var = this.f209953a;
        if (!zK || !((zd2.v0) p8Var.c(zd2.v0.class)).f444124b3) {
            if (k() || !A(p8Var)) {
                return false;
            }
            com.tencent.mm.plugin.finder.live.viewmodel.w4 w4Var = (com.tencent.mm.plugin.finder.live.viewmodel.w4) p8Var.e(com.tencent.mm.plugin.finder.live.viewmodel.w4.class);
            if (w4Var != null ? w4Var.P3(9) : false) {
                return false;
            }
        }
        return true;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        boolean zK = k();
        int i16 = this.f22272h;
        MMActivity mMActivity = p8Var.f22521d;
        if (zK) {
            if (((zd2.v0) p8Var.c(zd2.v0.class)).f444124b3) {
                if (z()) {
                    int i17 = this.f22272h;
                    String string = mMActivity.getString(R.string.ekt);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    String string2 = mMActivity.getString(R.string.mpo);
                    kotlin.jvm.internal.o.f(string2, "getString(...)");
                    r(menu, i17, string, R.raw.icons_outlined_wish, string2, mMActivity.getResources().getColor(R.color.ao));
                } else {
                    o(menu, i16, R.string.ekt, R.raw.icons_outlined_wish);
                }
                bv4.m mVarC = bv4.n0.c(qa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa.w4((qa) mVarC, yc2.r1.f434465v1, null, null, null, null, null, false, 126, null);
                c7.a(c7.f22139a, 3, 1, null, 4, null);
            }
        } else if (A(p8Var) && !md2.k4.f304092a.Y1((hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) p8Var.c(zd2.z0.class)).f444362f).getValue())) {
            if (z()) {
                int i18 = this.f22272h;
                String string3 = mMActivity.getString(R.string.ekt);
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                String string4 = mMActivity.getString(R.string.mpo);
                kotlin.jvm.internal.o.f(string4, "getString(...)");
                r(menu, i18, string3, R.raw.icons_outlined_wish, string4, mMActivity.getResources().getColor(R.color.ao));
            } else {
                o(menu, i16, R.string.ekt, R.raw.icons_outlined_wish);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 2);
            jSONObject.put("type", 1);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa qaVar = (qa) mVarC2;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar, 37L, jSONObject.toString(), null, 4, null);
        }
        if (z()) {
            y62.da daVar = ta.f431769x;
            p8 p8Var2 = this.f209953a;
            tb2.e eVar = p8Var2.f22517b;
            ta taVar = (ta) p8Var2.e(ta.class);
            daVar.a(eVar, 1, 7, taVar != null ? taVar.f431776s : null, 38);
        }
    }

    @Override // dc2.g
    public int u() {
        return this.f22272h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        boolean zK = k();
        MMActivity mMActivity = p8Var.f22521d;
        if (zK) {
            bv4.m mVarC = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.j5((qa) mVarC, yc2.q1.A1, null, null, null, null, null, false, 126, null);
            if (((zd2.v0) p8Var.c(zd2.v0.class)).a4()) {
                ((zd2.v6) p8Var.c(zd2.v6.class)).f444274g.postValue(new zd2.s6(true, xb5.t.f422309e));
            } else {
                tw4.u7.h(mMActivity, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dk8));
            }
            c7.a(c7.f22139a, 3, 2, null, 4, null);
        } else {
            md2.k4 k4Var = md2.k4.f304092a;
            tb2.e eVar = p8Var.f22517b;
            if (k4Var.U1(eVar)) {
                ((zd2.v6) eVar.a(zd2.v6.class)).f444274g.postValue(new zd2.s6(true, xb5.t.f422309e));
            } else {
                tw4.u7.h(mMActivity, mMActivity.getResources().getString(R.string.dk8));
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 2);
            jSONObject.put("type", 2);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa qaVar = (qa) mVarC2;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar, 37L, jSONObject.toString(), null, 4, null);
        }
        if (z()) {
            y62.da daVar = ta.f431769x;
            p8 p8Var2 = this.f209953a;
            tb2.e eVar2 = p8Var2.f22517b;
            ta taVar = (ta) p8Var2.e(ta.class);
            daVar.a(eVar2, 2, 7, taVar != null ? taVar.f431776s : null, 38);
        }
    }

    public final boolean z() {
        ta taVar = (ta) this.f209953a.e(ta.class);
        return taVar != null && taVar.R3(py1.FINDER_LIVE_QUEST_COMM_TARGET_TYPE_SET_LIVE_WISH_LIST);
    }
}
