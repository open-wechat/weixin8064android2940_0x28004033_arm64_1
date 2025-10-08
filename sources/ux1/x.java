package ux1;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes10.dex */
public final class x implements ie0.d {
    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        if (kotlin.jvm.internal.o.b("onScrollStateChanged", str2) && kotlin.jvm.internal.o.b("(Landroidx/recyclerview/widget/RecyclerView;I)V", str3)) {
            if (objArr == null || objArr.length < 2) {
                return;
            }
            Object obj2 = objArr[0];
            if (obj2 instanceof RecyclerView) {
                Object obj3 = objArr[1];
                kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.Int");
                y.f376797a.e((RecyclerView) obj2, ((Integer) obj3).intValue());
                return;
            }
            return;
        }
        if (!kotlin.jvm.internal.o.b("onScrolled", str2) || !kotlin.jvm.internal.o.b("(Landroidx/recyclerview/widget/RecyclerView;II)V", str3) || objArr == null || objArr.length < 3) {
            return;
        }
        Object obj4 = objArr[0];
        if (obj4 instanceof RecyclerView) {
            Object obj5 = objArr[1];
            kotlin.jvm.internal.o.e(obj5, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj5).intValue();
            Object obj6 = objArr[2];
            kotlin.jvm.internal.o.e(obj6, "null cannot be cast to non-null type kotlin.Int");
            y.f376797a.f((RecyclerView) obj4, iIntValue, ((Integer) obj6).intValue());
        }
    }
}
