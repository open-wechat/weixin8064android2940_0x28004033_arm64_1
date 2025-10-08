package cc2;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class n5 extends dc2.g {

    /* renamed from: h, reason: collision with root package name */
    public final int f22458h;

    /* renamed from: i, reason: collision with root package name */
    public final String f22459i;

    /* renamed from: j, reason: collision with root package name */
    public final List f22460j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22458h = helper.K;
        this.f22459i = "assistant.more.commentmanage";
        this.f22460j = ph5.c0.k(new t4(helper, i16), new c5(helper, i16), new l4(helper, i16));
        if (md2.k4.f304092a.r()) {
            dc2.g.v(this, 24071, 0, null, 6, null);
        }
    }

    @Override // dc2.e
    public List f() {
        return this.f22460j;
    }

    @Override // dc2.e
    public String g() {
        return this.f22459i;
    }

    @Override // dc2.e
    public boolean l() {
        return true;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        md2.k4 k4Var = md2.k4.f304092a;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "hasClickAnchorMoreCommentSettingRedDot", null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ANCHOR_HAS_SHOW_MORE_COMMENT_SETTING_BOOLEAN_SYNC, Boolean.TRUE);
        int i16 = this.f22458h;
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dwo);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        q(menu, i16, string, R.raw.icons_outlined_live_chats, p8Var.f22521d.getResources().getColor(R.color.FG_0));
    }

    @Override // dc2.g
    public int u() {
        return this.f22458h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException {
        d7 d7Var;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        MMActivity mMActivity = p8Var.f22521d;
        int i16 = mMActivity.getResources().getDisplayMetrics().heightPixels;
        int i17 = (int) (i16 * 0.6d);
        com.tencent.mm.plugin.finder.view.w2 w2Var = new com.tencent.mm.plugin.finder.view.w2(mMActivity);
        View viewInflate = LayoutInflater.from(mMActivity).inflate(R.layout.ant, (ViewGroup) null);
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "showAnchorMoreCommentSettingPanel peekHeight:" + i17, null);
        if (p8Var.h()) {
            w2Var.g(viewInflate, new FrameLayout.LayoutParams(i16, i16));
        } else {
            if (i17 <= 0) {
                i17 = -2;
            }
            w2Var.g(viewInflate, new FrameLayout.LayoutParams(-1, i17));
        }
        w2Var.f125216f.findViewById(R.id.jrn).setOnClickListener(new l5(w2Var));
        w2Var.c(true);
        w2Var.b();
        e8 e8Var = p8Var.f22525f;
        if (e8Var != null && (d7Var = e8Var.f22200a) != null) {
            ((m8) d7Var).c();
        }
        for (dc2.e eVar : this.f22460j) {
            dc2.c cVar = eVar instanceof dc2.c ? (dc2.c) eVar : null;
            if (cVar != null) {
                dc2.c.p(cVar, w2Var, null, 2, null);
            }
        }
        w2Var.f125225r = new m5(this);
        w2Var.i();
    }
}
