package cm2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.uniComments.g2;
import com.tencent.mm.plugin.finder.uniComments.q3;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n0 f25238d;

    /* renamed from: e */
    public final /* synthetic */ TextView f25239e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f25240f;

    public x(n0 n0Var, TextView textView, c75.s0 s0Var) {
        this.f25238d = n0Var;
        this.f25239e = textView;
        this.f25240f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentConvert$onBindViewHolder$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g2 g2Var = this.f25238d.f25192e;
        TextView commentFailTV = this.f25239e;
        kotlin.jvm.internal.o.f(commentFailTV, "$commentFailTV");
        ((q3) g2Var).u(commentFailTV, this.f25240f.getAdapterPosition());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentConvert$onBindViewHolder$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
