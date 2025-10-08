package hr0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SelectorView;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import js0.j7;
import js0.m7;

/* loaded from: classes6.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f264516d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f264517e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f264518f;

    public w0(z0 z0Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        this.f264516d = z0Var;
        this.f264517e = viewGroup;
        this.f264518f = viewGroup2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/MaxRecordDurationPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new j7(m7Var, null), 3, null);
        z0 z0Var = this.f264516d;
        View view2 = z0Var.f426200d;
        kotlin.jvm.internal.o.g(view2, "<this>");
        view2.performHapticFeedback(6);
        SelectorView selectorView = z0Var.f264532h;
        if (selectorView == null) {
            z0Var.getClass();
            Context context = z0Var.f426200d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            selectorView = new SelectorView(context, null, 0, 6, null);
            selectorView.setId(View.generateViewId());
            selectorView.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
            selectorView.b(R.string.jv9, R.string.jxf, R.string.jx9);
            selectorView.setElevation(js4.m.a(a3.f181960a).getDisplayMetrics().density * 16.0f);
            selectorView.setCheckedBtn(R.id.s46);
            selectorView.setOnCheckedChangeListener(new y0(z0Var));
            z0Var.f264532h = selectorView;
            this.f264518f.addView(selectorView);
        }
        selectorView.c(z0Var.f426200d, this.f264517e.getWidth());
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/MaxRecordDurationPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
