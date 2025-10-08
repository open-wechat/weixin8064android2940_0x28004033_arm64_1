package rs2;

import android.view.View;
import java.util.ArrayList;
import wq4.gk0;
import wq4.x46;

/* loaded from: classes9.dex */
public final class v0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ns2.g f349165d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gk0 f349166e;

    public v0(ns2.g gVar, gk0 gk0Var) {
        this.f349165d = gVar;
        this.f349166e = gk0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        x46 x46Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/item/FTSRelevantSearchDataItem$FTSRelevantSearchViewItem$switchArrowUp$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        gk0 gk0Var = this.f349166e;
        this.f349165d.V3(String.valueOf((gk0Var == null || (x46Var = gk0Var.f399997d) == null) ? null : x46Var.f414009d));
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/item/FTSRelevantSearchDataItem$FTSRelevantSearchViewItem$switchArrowUp$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
