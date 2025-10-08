package me1;

import android.view.View;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f304412d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f304413e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f304414f;

    public b(g gVar, h3 h3Var, int i16) {
        this.f304414f = gVar;
        this.f304412d = h3Var;
        this.f304413e = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/recyclerview/FixedRecyclerViewAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p pVar = this.f304414f.f304430i;
        if (pVar != null) {
            h3 h3Var = this.f304412d;
            pVar.a(h3Var.itemView, this.f304413e, h3Var.getItemId());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/recyclerview/FixedRecyclerViewAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
