package y60;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.pluginsdk.ui.otherway.j0;
import com.tencent.mm.pluginsdk.ui.otherway.u;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ph5.n0;
import tw4.d5;

/* loaded from: classes6.dex */
public final class d extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f430147d;

    public d(g gVar) {
        this.f430147d = gVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/openway/report/OpenWayListReporter$attach$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        o.g(recyclerView, "recyclerView");
        ie0.a.h(this, "com/tencent/mm/feature/openway/report/OpenWayListReporter$attach$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        h hVar;
        d5 d5Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/openway/report/OpenWayListReporter$attach$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        o.g(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        int iW = linearLayoutManager != null ? linearLayoutManager.w() : 0;
        int iY = linearLayoutManager != null ? linearLayoutManager.y() : 0;
        g gVar = this.f430147d;
        if (iW <= iY) {
            while (true) {
                u uVar = (u) n0.Y(gVar.f430152c, iW);
                if (uVar != null) {
                    gVar.f430158i.add(uVar);
                }
                if (iW == iY) {
                    break;
                } else {
                    iW++;
                }
            }
        }
        WeakReference weakReference = gVar.f430160k;
        if (weakReference != null && (hVar = (h) weakReference.get()) != null && (d5Var = ((j0) hVar).f180538a.f180542g) != null) {
            d5Var.dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/feature/openway/report/OpenWayListReporter$attach$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
