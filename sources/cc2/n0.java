package cc2;

import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.R;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class n0 extends dc2.g {

    /* renamed from: h */
    public final int f22449h;

    /* renamed from: i */
    public final String f22450i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22449h = helper.C;
        this.f22450i = k() ? "anchorlive.more.help" : "startlive.more.help";
    }

    @Override // dc2.e
    public String g() {
        return this.f22450i;
    }

    @Override // dc2.e
    public boolean l() {
        boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_HELP_AND_FEEDBACK_ENTRY_ENABLED_BOOLEAN_SYNC, false);
        String strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_HELP_AND_FEEDBACK_ENTRY_URL_STRING_SYNC, "");
        if (!zO) {
            return false;
        }
        kotlin.jvm.internal.o.d(strV);
        return wk5.n0.K(strV) ^ true;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dxg);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        p(menu, this.f22449h, string, R.raw.icons_outlined_help);
        if (k()) {
            c7.a(c7.f22139a, 8, 1, null, 4, null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", 7);
        jSONObject.put("type", 1);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        qa.wf(qaVar, 37L, jSONObject.toString(), null, 4, null);
    }

    @Override // dc2.g
    public int u() {
        return this.f22449h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_HELP_AND_FEEDBACK_ENTRY_URL_STRING_SYNC, ""));
        intent.putExtra("convertActivityFromTranslucent", true);
        oq4.l.j(p8Var.f22521d, "webview", ".ui.tools.WebViewUI", intent, null);
        if (k()) {
            c7.a(c7.f22139a, 8, 2, null, 4, null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", 7);
        jSONObject.put("type", 2);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        qa.wf(qaVar, 37L, jSONObject.toString(), null, 4, null);
    }
}
