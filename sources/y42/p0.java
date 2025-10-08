package y42;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import fk2.f3;
import wq4.al2;

/* loaded from: classes2.dex */
public final class p0 extends o {
    @Override // y42.k, y42.u2
    public void e(boolean z16, c75.s0 holder, View jumpView, l0 infoEx) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.e(z16, holder, jumpView, infoEx);
        w(infoEx, holder, "view_exp");
    }

    @Override // y42.o, y42.k
    public void s(c75.s0 holder, View jumpView, l0 infoEx) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.s(holder, jumpView, infoEx);
        w(infoEx, holder, "view_clk");
    }

    public final void w(l0 l0Var, c75.s0 s0Var, String str) {
        BaseFinderFeed baseFinderFeed = l0Var.f429616f;
        if (baseFinderFeed != null) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            if (al2VarJ3 != null) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc("watch_point_button", str, ph5.c1.j(new oh5.l("feed_id", ah0.v.t(baseFinderFeed.getItemId())), new oh5.l("finder_context_id", al2VarJ3.getString(1)), new oh5.l("finder_tab_context_id", al2VarJ3.getString(2)), new oh5.l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5))), new oh5.l("session_buffer", ((f3) bv4.n0.c(f3.class)).Md(baseFinderFeed.getItemId(), al2VarJ3.getInteger(5))), new oh5.l("extra_info", al2VarJ3.getString(11))), 1, false);
            }
        }
    }
}
