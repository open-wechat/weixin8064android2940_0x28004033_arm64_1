package c75;

import android.view.View;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class l0 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f20397d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3 f20398e;

    public l0(n0 n0Var, h3 h3Var) {
        this.f20397d = n0Var;
        this.f20398e = h3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/recyclerview/RecyclerViewAdapterEx$onCreateViewHolder$6", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        n0 n0Var = this.f20397d;
        h3 h3VarL0 = n0Var.Y().l0(view);
        int adapterPosition = h3VarL0 != null ? h3VarL0.getAdapterPosition() : -1;
        y yVar = n0Var.f20415n;
        boolean zE = yVar != null ? yVar.e(n0Var, view, adapterPosition, this.f20398e) : false;
        ie0.a.i(zE, this, "com/tencent/mm/view/recyclerview/RecyclerViewAdapterEx$onCreateViewHolder$6", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return zE;
    }
}
