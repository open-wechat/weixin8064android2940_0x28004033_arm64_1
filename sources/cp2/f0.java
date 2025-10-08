package cp2;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import md2.k4;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class f0 extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ k0 f205155d;

    public f0(k0 k0Var) {
        this.f205155d = k0Var;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/vote/plugin/FinderLiveVoteCardPlugin$setRestartVoteSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        k0 k0Var = this.f205155d;
        x0 x0Var = (x0) k0Var.P0(x0.class);
        m2.j("FinderLiveVoteCardPlugin", "voteInfo clear by restart", null);
        k0Var.K0(8);
        k0Var.u1(8);
        aj0.c.e(k0Var.f205169p, aj0.b.f3805r2, null, 2, null);
        v0 v0Var = (v0) k0Var.P0(v0.class);
        v0Var.O5 = null;
        v0Var.P5 = false;
        v0Var.Q5 = false;
        ap2.g0 g0Var = k0Var.f205178y;
        if (g0Var != null) {
            g0Var.f8524f.clear();
            g0Var.notifyDataSetChanged();
        }
        k4 k4Var = k4.f304092a;
        Context context = k0Var.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        k4Var.o1(context, x0Var.f444317q.getLong(0), x0Var.f444313m, x0Var.f444321u, ((v0) k0Var.P0(v0.class)).f444185n);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/vote/plugin/FinderLiveVoteCardPlugin$setRestartVoteSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f205155d.f3734d.getContext().getResources().getColor(R.color.oe));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
