package cc2;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.sj;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class q1 extends dc2.g {

    /* renamed from: h */
    public final int f22568h;

    /* renamed from: i */
    public final String f22569i;

    /* renamed from: j */
    public final List f22570j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22568h = helper.F;
        this.f22569i = k() ? "anchorlive.more.commentmanage" : "startlive.more.commentmanage";
        this.f22570j = ph5.c0.k(new y(helper, i16), new x3(helper, i16), new q(helper, i16), new m0(helper, i16), new m(helper, i16));
        if (md2.k4.f304092a.r()) {
            dc2.g.v(this, 24005, 0, "live_more_comment_management", 2, null);
        }
    }

    @Override // dc2.e
    public List f() {
        return this.f22570j;
    }

    @Override // dc2.e
    public String g() {
        return this.f22569i;
    }

    @Override // dc2.e
    public boolean l() {
        return true;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        md2.k4 k4Var = md2.k4.f304092a;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "hasClickAnchorMoreCommentSettingRedDot", null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ANCHOR_HAS_SHOW_MORE_COMMENT_SETTING_BOOLEAN_SYNC, Boolean.TRUE);
        int i16 = this.f22568h;
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dwo);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        q(menu, i16, string, R.raw.icons_outlined_live_chats, p8Var.f22521d.getResources().getColor(R.color.FG_0));
        if (k()) {
            c7.a(c7.f22139a, 13, 1, null, 4, null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", 5);
        jSONObject.put("type", 1);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        qa.wf(qaVar, 37L, jSONObject.toString(), null, 4, null);
    }

    @Override // dc2.g
    public int u() {
        return this.f22568h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        MMActivity mMActivity = p8Var.f22521d;
        int i16 = (int) (mMActivity.getResources().getDisplayMetrics().heightPixels * 0.6d);
        com.tencent.mm.plugin.finder.view.w2 w2Var = new com.tencent.mm.plugin.finder.view.w2(mMActivity);
        View viewInflate = LayoutInflater.from(mMActivity).inflate(R.layout.am8, (ViewGroup) null);
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "showAnchorMoreCommentSettingPanel peekHeight:" + i16, null);
        if (p8Var.h()) {
            w2Var.g(viewInflate, new FrameLayout.LayoutParams(-1, com.tencent.mm.plugin.finder.view.q7.b(mMActivity)));
        } else {
            if (i16 <= 0) {
                i16 = -1;
            }
            w2Var.g(viewInflate, new FrameLayout.LayoutParams(-1, i16));
        }
        View view = w2Var.f125216f;
        view.findViewById(R.id.jrn).setOnClickListener(new o1(w2Var));
        TextView textView = (TextView) view.findViewById(R.id.odf);
        if (textView != null) {
            sj.a(textView);
        }
        w2Var.c(true);
        w2Var.b();
        for (dc2.e eVar : this.f22570j) {
            dc2.c cVar = eVar instanceof dc2.c ? (dc2.c) eVar : null;
            if (cVar != null) {
                dc2.c.p(cVar, w2Var, null, 2, null);
            }
        }
        if (k()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            yc2.i4 i4Var = yc2.i4.f434005h;
            yc2.b1[] b1VarArr = yc2.b1.f433758d;
            qa.L6(qaVar, i4Var, String.valueOf(3), null, 4, null);
            c7.a(c7.f22139a, 13, 2, null, 4, null);
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 5);
            jSONObject.put("type", 2);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf((qa) mVarC2, 37L, jSONObject.toString(), null, 4, null);
        }
        w2Var.f125225r = new p1(this);
        w2Var.i();
    }
}
