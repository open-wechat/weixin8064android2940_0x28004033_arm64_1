package c75;

import android.view.View;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class k0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f20391d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3 f20392e;

    public k0(n0 n0Var, h3 h3Var) {
        this.f20391d = n0Var;
        this.f20392e = h3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/recyclerview/RecyclerViewAdapterEx$onCreateViewHolder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n0 n0Var = this.f20391d;
        h3 h3VarL0 = n0Var.Y().l0(view);
        int adapterPosition = h3VarL0 != null ? h3VarL0.getAdapterPosition() : -1;
        x xVar = n0Var.f20416o;
        if (xVar != null) {
            xVar.y1(n0Var, view, adapterPosition, this.f20392e);
        }
        ie0.a.h(this, "com/tencent/mm/view/recyclerview/RecyclerViewAdapterEx$onCreateViewHolder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
