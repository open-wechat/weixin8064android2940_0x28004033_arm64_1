package hf2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a0 f261243d;

    public y(a0 a0Var) {
        this.f261243d = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaTabUIC$onError$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a0 a0Var = this.f261243d;
        a0Var.v4();
        ViewGroup viewGroup = a0Var.A;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("emptyView");
            throw null;
        }
        viewGroup.setVisibility(0);
        TextView textView = a0Var.B;
        if (textView == null) {
            kotlin.jvm.internal.o.o("retryView");
            throw null;
        }
        textView.setVisibility(8);
        ProgressBar progressBar = a0Var.C;
        if (progressBar == null) {
            kotlin.jvm.internal.o.o("progressView");
            throw null;
        }
        progressBar.setVisibility(0);
        ViewGroup viewGroup2 = a0Var.A;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.o.o("emptyView");
            throw null;
        }
        viewGroup2.setOnClickListener(null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaTabUIC$onError$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
