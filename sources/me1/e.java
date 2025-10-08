package me1;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class e implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f304421d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f304422e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f304423f;

    public e(g gVar, h3 h3Var, int i16) {
        this.f304423f = gVar;
        this.f304421d = h3Var;
        this.f304422e = i16;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/recyclerview/FixedRecyclerViewAdapter$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        q qVar = this.f304423f.f304431m;
        if (qVar == null) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/appbrand/widget/recyclerview/FixedRecyclerViewAdapter$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        h3 h3Var = this.f304421d;
        View view2 = h3Var.itemView;
        long itemId = h3Var.getItemId();
        int i16 = this.f304422e;
        MRecyclerView mRecyclerView = ((m) qVar).f304440a;
        o oVar = mRecyclerView.W1;
        boolean zA = oVar != null ? oVar.a(mRecyclerView, view2, i16, itemId) : false;
        ie0.a.i(zA, this, "com/tencent/mm/plugin/appbrand/widget/recyclerview/FixedRecyclerViewAdapter$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return zA;
    }
}
