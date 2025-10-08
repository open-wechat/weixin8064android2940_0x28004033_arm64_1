package cm2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.uniComments.g2;
import com.tencent.mm.plugin.finder.uniComments.q3;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class q0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c1 f25207d;

    /* renamed from: e */
    public final /* synthetic */ TextView f25208e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f25209f;

    public q0(c1 c1Var, TextView textView, c75.s0 s0Var) {
        this.f25207d = c1Var;
        this.f25208e = textView;
        this.f25209f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentLevel2Convert$onBindViewHolder$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g2 g2Var = this.f25207d.f25141e;
        TextView commentFailTV = this.f25208e;
        kotlin.jvm.internal.o.f(commentFailTV, "$commentFailTV");
        ((q3) g2Var).u(commentFailTV, this.f25209f.getAdapterPosition());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentLevel2Convert$onBindViewHolder$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
