package hr0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SelectorView;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import js0.h7;
import js0.m7;

/* loaded from: classes6.dex */
public final class t0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v0 f264503d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f264504e;

    /* renamed from: f */
    public final /* synthetic */ ViewGroup f264505f;

    public t0(v0 v0Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        this.f264503d = v0Var;
        this.f264504e = viewGroup;
        this.f264505f = viewGroup2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/GenderSwitchPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new h7(m7Var, null), 3, null);
        v0 v0Var = this.f264503d;
        View view2 = v0Var.f426200d;
        kotlin.jvm.internal.o.g(view2, "<this>");
        view2.performHapticFeedback(6);
        SelectorView selectorView = v0Var.f264512h;
        if (selectorView == null) {
            v0Var.getClass();
            Context context = v0Var.f426200d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            selectorView = new SelectorView(context, null, 0, 6, null);
            selectorView.setId(View.generateViewId());
            selectorView.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
            selectorView.b(R.string.n1p, R.string.n1q, R.string.n1r);
            selectorView.setElevation(js4.m.a(a3.f181960a).getDisplayMetrics().density * 16.0f);
            selectorView.setOnCheckedChangeListener(new u0(v0Var));
            v0Var.f264512h = selectorView;
            this.f264505f.addView(selectorView);
        }
        selectorView.c(v0Var.f426200d, this.f264504e.getWidth());
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/GenderSwitchPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
