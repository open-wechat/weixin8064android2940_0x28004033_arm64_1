package hr0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SelectorView;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import js0.g7;
import js0.m7;

/* loaded from: classes6.dex */
public final class l0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f264465d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f264466e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f264467f;

    public l0(s0 s0Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        this.f264465d = s0Var;
        this.f264466e = viewGroup;
        this.f264467f = viewGroup2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/FlashControlPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new g7(m7Var, null), 3, null);
        s0 s0Var = this.f264465d;
        View view2 = s0Var.f426200d;
        kotlin.jvm.internal.o.g(view2, "<this>");
        view2.performHapticFeedback(6);
        SelectorView selectorView = s0Var.f264498n;
        if (selectorView == null) {
            s0Var.getClass();
            Context context = s0Var.f426200d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            selectorView = new SelectorView(context, null, 0, 6, null);
            selectorView.setId(View.generateViewId());
            selectorView.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
            selectorView.b(R.string.o8g, R.string.mco, R.string.mch);
            selectorView.setElevation(js4.m.a(a3.f181960a).getDisplayMetrics().density * 16.0f);
            selectorView.setOnCheckedChangeListener(new r0(s0Var));
            s0Var.f264498n = selectorView;
            this.f264467f.addView(selectorView);
        }
        selectorView.c(s0Var.f426200d, this.f264466e.getWidth());
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/FlashControlPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
