package cc2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.cz3;

/* loaded from: classes.dex */
public final class f1 extends dc2.g {

    /* renamed from: h */
    public final int f22232h;

    /* renamed from: i */
    public final String f22233i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22232h = helper.f22528g0;
        this.f22233i = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22233i;
    }

    @Override // dc2.e
    public boolean l() {
        boolean z16 = ((zd2.v0) this.f209953a.c(zd2.v0.class)).L5;
        com.tencent.mm.sdk.platformtools.m2.j("AnchorLiveReplaySettingOption", "isEnabled: " + z16, null);
        return z16;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.nhf);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        p(menu, this.f22232h, string, R.raw.live_replay_regular);
        if (this.f209954b != 1) {
            c7.a(c7.f22139a, 15, 1, null, 4, null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", 11);
        jSONObject.put("type", 1);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        qa.wf(qaVar, 37L, jSONObject.toString(), null, 4, null);
    }

    @Override // dc2.g
    public int u() {
        return this.f22232h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "onItemClicked", null);
        int i16 = this.f209954b;
        if (i16 == 1) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 11);
            jSONObject.put("type", 2);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar, 37L, jSONObject.toString(), null, 4, null);
        } else {
            c7.a(c7.f22139a, 15, 2, null, 4, null);
        }
        y62.y1 y1Var = (y62.y1) p8Var.e(y62.y1.class);
        if (y1Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorLiveReplaySettingController", "openPanel, scene: " + i16, null);
            MMActivity mMActivityA3 = y1Var.A3();
            if (mMActivityA3 != null) {
                cz3 cz3Var = ((zd2.v0) y1Var.business(zd2.v0.class)).M5;
                if (cz3Var != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorLiveReplaySettingController", "Current replay setting:[" + cz3Var.getBoolean(0) + ',' + cz3Var.getBoolean(1) + ',' + cz3Var.getBoolean(2) + ',' + cz3Var.getBoolean(3) + ']', null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorLiveReplaySettingController", "Current replay setting is null", null);
                }
                new com.tencent.mm.plugin.finder.live.widget.a5(mMActivityA3, i16, cz3Var, new y62.x1(y1Var, i16)).u();
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s("FinderLiveAnchorLiveReplaySettingController", "Activity is null, cannot open panel", null);
            }
        }
    }
}
