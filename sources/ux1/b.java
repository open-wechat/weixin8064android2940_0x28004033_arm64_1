package ux1;

import android.view.View;
import androidx.recyclerview.widget.c2;

/* loaded from: classes10.dex */
public final class b implements ie0.d {

    /* renamed from: a */
    public final /* synthetic */ f f376697a;

    public b(f fVar) {
        this.f376697a = fVar;
    }

    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        View view;
        int iIntValue;
        if (str != null && wk5.i0.w(str, "com/tencent/mm/plugin/finder/feed/FinderTimelineLbsViewCallback$initView$", false) && kotlin.jvm.internal.o.b(str2, "onItemClick")) {
            if ((kotlin.jvm.internal.o.b(str3, "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$ViewHolder;)V") || kotlin.jvm.internal.o.b(str3, "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;ILcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V")) && objArr != null && objArr.length >= 3) {
                Object obj2 = objArr[0];
                if (obj2 instanceof c2) {
                    kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.Adapter<*>");
                }
                Object obj3 = objArr[1];
                if (obj3 instanceof View) {
                    kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type android.view.View");
                    view = (View) obj3;
                } else {
                    view = null;
                }
                Object obj4 = objArr[2];
                if (obj4 instanceof Integer) {
                    kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type kotlin.Int");
                    iIntValue = ((Integer) obj4).intValue();
                } else {
                    iIntValue = -1;
                }
                this.f376697a.b(view, iIntValue);
            }
        }
    }
}
