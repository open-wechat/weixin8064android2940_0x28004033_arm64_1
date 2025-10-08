package cc2;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.yw3;

/* loaded from: classes.dex */
public final class z extends dc2.g {

    /* renamed from: h */
    public final int f22806h;

    /* renamed from: i */
    public final String f22807i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22806h = helper.N;
        this.f22807i = "anchorlive.more.creatorcenter";
    }

    @Override // dc2.e
    public String g() {
        return this.f22807i;
    }

    @Override // dc2.e
    public boolean l() {
        p8 p8Var = this.f209953a;
        if (((zd2.v0) p8Var.c(zd2.v0.class)).P4) {
            if (((zd2.g2) p8Var.c(zd2.g2.class)).f443794p != null) {
                return true;
            }
        } else if (((zd2.v0) p8Var.c(zd2.v0.class)).Y != null) {
            return true;
        }
        return false;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        int i16 = this.f22806h;
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dwp);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        q(menu, i16, string, R.raw.icons_outlined_creator_center, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.FG_0));
        if (k()) {
            c7.a(c7.f22139a, 10, 1, null, 4, null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", 9);
        jSONObject.put("type", 1);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        qa.wf(qaVar, 37L, jSONObject.toString(), null, 4, null);
    }

    @Override // dc2.g
    public int u() {
        return this.f22806h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException {
        String string;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        p8 p8Var2 = this.f209953a;
        FinderJumpInfo finderJumpInfo = ((zd2.v0) p8Var2.c(zd2.v0.class)).P4 ? ((zd2.g2) p8Var2.c(zd2.g2.class)).f443794p : ((zd2.v0) p8Var2.c(zd2.v0.class)).Y;
        if (finderJumpInfo != null) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            MMActivity context = p8Var2.f22521d;
            yw3 lite_app_info = finderJumpInfo.getLite_app_info();
            if (lite_app_info == null || (string = lite_app_info.getString(2)) == null) {
                string = "";
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject = new JSONObject(string);
            } catch (Throwable unused) {
            }
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            jSONObject.put("rpt_finder_username", np2.c.e(context2));
            jSONObject.put("rpt_liveid", k() ? ah0.v.t(((zd2.x0) p8Var.c(zd2.x0.class)).f444317q.getLong(0)) : "");
            StringBuilder sb6 = new StringBuilder("AnchorCreatorCenterOption onClick, query:");
            sb6.append(jSONObject);
            sb6.append(", origin:");
            yw3 lite_app_info2 = finderJumpInfo.getLite_app_info();
            sb6.append(lite_app_info2 != null ? lite_app_info2.getString(2) : null);
            com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, sb6.toString(), null);
            yw3 lite_app_info3 = finderJumpInfo.getLite_app_info();
            if (lite_app_info3 != null) {
                lite_app_info3.set(2, jSONObject.toString());
            }
            kotlin.jvm.internal.o.g(context, "context");
            y42.t2 t2Var = y42.t2.f429717a;
            y42.l0 l0Var = new y42.l0(finderJumpInfo);
            l0Var.f429624n = 0;
            y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
        }
        if (k()) {
            c7.a(c7.f22139a, 10, 2, null, 4, null);
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("element", 9);
        jSONObject2.put("type", 2);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        qa.wf(qaVar, 37L, jSONObject2.toString(), null, 4, null);
    }
}
