package h42;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class h extends t2 {

    /* renamed from: d */
    public final /* synthetic */ n f258927d;

    public h(n nVar) {
        this.f258927d = nVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/event/base/FinderFeedFlowEventSubscriber$getBehavior$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        n nVar = this.f258927d;
        Rect rect = nVar.f258939c;
        if (rect.isEmpty()) {
            recyclerView.getGlobalVisibleRect(rect);
        }
        if (nVar.f258944h != i16) {
            nVar.f258944h = i16;
        }
        nVar.g(recyclerView, i16);
        if (nVar.f258944h == 0) {
            nVar.f258947k = new int[5];
            nVar.f258946j = 0;
            nVar.f258948l = 0;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/event/base/FinderFeedFlowEventSubscriber$getBehavior$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        RecyclerView.LayoutManager layoutManager;
        int i18;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/event/base/FinderFeedFlowEventSubscriber$getBehavior$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        n nVar = this.f258927d;
        if (nVar.f258943g && (layoutManager = recyclerView.getLayoutManager()) != null) {
            int i19 = layoutManager.getF92972n() ? i16 : i17;
            int iAbs = Math.abs(i19);
            nVar.f258945i += iAbs;
            int[] iArr = nVar.f258947k;
            int i26 = nVar.f258946j;
            iArr[i26] = iAbs;
            nVar.f258946j = (i26 + 1) % iArr.length;
            int i27 = nVar.f258944h;
            if (i27 == 1) {
                int i28 = nVar.f258948l + i19;
                nVar.f258948l = i28;
                int iAbs2 = Math.abs(i28);
                int i29 = nVar.f258938b;
                if (iAbs2 > i29 / 2) {
                    m2.j("Finder.FinderFeedFlowEventSubscriber", "pushEvent handleOnScrolled draggingDistance:" + nVar.f258948l + " offset:" + i19 + " heightPixels:" + i29, null);
                    nVar.g(recyclerView, 3);
                    nVar.f258948l = 0;
                }
            } else if (i27 == 2) {
                int i36 = 0;
                double d16 = 0.0d;
                for (int i37 : iArr) {
                    d16 += i37;
                    i36++;
                }
                double d17 = i36 == 0 ? Double.NaN : d16 / i36;
                int i38 = 0;
                double dPow = 0.0d;
                for (int length = nVar.f258947k.length; i38 < length; length = length) {
                    dPow += Math.pow(r4[i38] - d17, 2);
                    i38++;
                }
                double length2 = dPow / r4.length;
                if (d17 >= 50.0d || length2 >= 50.0d || nVar.f258945i <= nVar.f258942f * 5) {
                    i18 = 0;
                } else {
                    m2.j("Finder.FinderFeedFlowEventSubscriber", "publish LOW_SPEED_FLING", null);
                    nVar.g(recyclerView, 8);
                    i18 = 0;
                    nVar.f258945i = 0;
                }
                nVar.f258948l = i18;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/event/base/FinderFeedFlowEventSubscriber$getBehavior$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
