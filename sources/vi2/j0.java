package vi2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f382283d;

    public j0(u0 u0Var) {
        this.f382283d = u0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/post/PostEditUIC$initShortTitle$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u0 u0Var = this.f382283d;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(u0Var.getActivity());
        View viewInflate = LayoutInflater.from(u0Var.getActivity()).inflate(R.layout.f45128b62, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        TextView textView = (TextView) viewInflate.findViewById(R.id.fwh);
        if (textView != null) {
            oj.o0(textView.getPaint(), 0.8f);
        }
        View viewFindViewById = viewInflate.findViewById(R.id.fwg);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new s0(v1Var));
        }
        v1Var.k(viewInflate);
        v1Var.q();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/post/PostEditUIC$initShortTitle$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
