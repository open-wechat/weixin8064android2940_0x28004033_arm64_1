package cp2;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.ArrayList;
import wq4.n62;

/* loaded from: classes.dex */
public final class i0 extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ k0 f205163d;

    /* renamed from: e */
    public final /* synthetic */ n62 f205164e;

    public i0(k0 k0Var, n62 n62Var) {
        this.f205163d = k0Var;
        this.f205164e = n62Var;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/vote/plugin/FinderLiveVoteCardPlugin$setStopVoteSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        k0 k0Var = this.f205163d;
        r1 r1Var = new r1(k0Var.f3734d.getContext());
        r1Var.g(k0Var.f3734d.getContext().getResources().getString(R.string.ejy));
        r1Var.a(true);
        r1Var.n(k0Var.f3734d.getContext().getResources().getString(R.string.ejz));
        r1Var.b(new h0(k0Var, this.f205164e));
        r1Var.p(true);
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/vote/plugin/FinderLiveVoteCardPlugin$setStopVoteSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f205163d.f3734d.getContext().getResources().getColor(R.color.oe));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
