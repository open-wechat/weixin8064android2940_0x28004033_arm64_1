package hr0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SelectorView;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import js0.e7;
import js0.m7;

/* loaded from: classes6.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k0 f264440d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f264441e;

    /* renamed from: f */
    public final /* synthetic */ ViewGroup f264442f;

    public f0(k0 k0Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        this.f264440d = k0Var;
        this.f264441e = viewGroup;
        this.f264442f = viewGroup2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/CountdownPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new e7(m7Var, null), 3, null);
        k0 k0Var = this.f264440d;
        View view2 = k0Var.f426200d;
        kotlin.jvm.internal.o.g(view2, "<this>");
        view2.performHapticFeedback(6);
        SelectorView selectorView = k0Var.f264460h;
        if (selectorView == null) {
            k0Var.getClass();
            Context context = k0Var.f426200d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            selectorView = new SelectorView(context, null, 0, 6, null);
            selectorView.setId(View.generateViewId());
            selectorView.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
            selectorView.b(R.string.n1m, R.string.n1l, R.string.n1k);
            selectorView.setElevation(js4.m.a(a3.f181960a).getDisplayMetrics().density * 16.0f);
            selectorView.setOnCheckedChangeListener(new i0(k0Var));
            k0Var.f264460h = selectorView;
            this.f264442f.addView(selectorView);
        }
        selectorView.c(k0Var.f426200d, this.f264441e.getWidth());
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/CountdownPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
