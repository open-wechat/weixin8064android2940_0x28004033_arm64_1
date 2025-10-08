package sf2;

import android.os.SystemClock;
import android.util.SparseArray;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.viewmodel.component.kv;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import wq4.fh2;
import wq4.hh2;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class m4 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final int f355470d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f355471e;

    public m4(int i16, WeakReference rPopupUIC) {
        kotlin.jvm.internal.o.g(rPopupUIC, "rPopupUIC");
        this.f355470d = i16;
        this.f355471e = rPopupUIC;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        kv kvVar;
        kr2 kr2Var;
        y1 y1Var;
        p4 p4Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/model/FinderPopupLogic$PopupRvScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            int iX = linearLayoutManager != null ? linearLayoutManager.x() : -1;
            if (iX != -1 && (kvVar = (kv) this.f355471e.get()) != null) {
                StringBuilder sb6 = new StringBuilder("onScrollIdle updateFinderPopupScroll tabType:");
                int i17 = this.f355470d;
                sb6.append(i17);
                sb6.append(" scroll update, ");
                StringBuilder sb7 = new StringBuilder(sb6.toString());
                SparseArray sparseArray = kvVar.f126933d;
                l4 l4Var = sparseArray != null ? (l4) sparseArray.get(i17) : null;
                if (((l4Var == null || (y1Var = l4Var.f355449a) == null || (p4Var = y1Var.f355683h) == null) ? null : p4Var.f355515a) == o4.f355504d) {
                    sb7.append("finder popup tips is show!");
                    com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderPopupUIC", sb7.toString(), null);
                } else {
                    if (l4Var != null) {
                        if (l4Var.f355453e != iX) {
                            kvVar.f126934e++;
                            l4Var.f355454f = SystemClock.elapsedRealtime();
                            l4Var.f355453e = iX;
                        }
                        sb7.append("swipeCnt=" + kvVar.f126934e);
                    } else {
                        sb7.append("tabPopupCache is empty;");
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopupUIC", sb7.toString(), null);
                    com.tencent.mm.plugin.finder.extension.reddot.a aVar = kvVar.f126935f;
                    if (aVar != null && (kr2Var = aVar.f99558b) != null) {
                        hh2 hh2Var = kr2Var.E;
                        fh2 fh2Var = hh2Var != null ? hh2Var.f400795g : null;
                        int i18 = fh2Var != null ? fh2Var.f399081d : 0;
                        if (1 <= i18 && i18 <= kvVar.f126934e) {
                            kvVar.C3("onScrollIdle", i17);
                        }
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/model/FinderPopupLogic$PopupRvScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/model/FinderPopupLogic$PopupRvScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/model/FinderPopupLogic$PopupRvScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
