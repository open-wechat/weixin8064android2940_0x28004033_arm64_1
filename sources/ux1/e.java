package ux1;

import android.view.View;
import androidx.recyclerview.widget.c2;
import c75.n0;

/* loaded from: classes10.dex */
public final class e implements ie0.d {

    /* renamed from: a */
    public final /* synthetic */ f f376710a;

    public e(f fVar) {
        this.f376710a = fVar;
    }

    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        c2 c2Var;
        int iIntValue;
        if (str == null || !wk5.i0.w(str, "com/tencent/mm/plugin/finder/feed/FinderTopicFeedUIContract$TopicFeedViewCallback", false) || !kotlin.jvm.internal.o.b(str2, "onGridItemClick") || !kotlin.jvm.internal.o.b(str3, "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;I)V") || objArr == null || objArr.length < 3) {
            return;
        }
        Object obj2 = objArr[0];
        View view = null;
        if (obj2 instanceof c2) {
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.Adapter<*>");
            c2Var = (c2) obj2;
        } else {
            c2Var = null;
        }
        Object obj3 = objArr[1];
        if (obj3 instanceof View) {
            kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type android.view.View");
            view = (View) obj3;
        }
        Object obj4 = objArr[2];
        if (obj4 instanceof Integer) {
            kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type kotlin.Int");
            iIntValue = ((Integer) obj4).intValue();
            if (c2Var instanceof n0) {
                iIntValue -= ((n0) c2Var).X();
            }
        } else {
            iIntValue = -1;
        }
        this.f376710a.b(view, iIntValue);
    }
}
