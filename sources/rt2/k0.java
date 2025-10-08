package rt2;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes10.dex */
public final class k0 extends t2 {

    /* renamed from: d */
    public final /* synthetic */ m0 f349475d;

    public k0(m0 m0Var) {
        this.f349475d = m0Var;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/uic/AlbumScrollPerformanceUIC$improveScrollGallery$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        String str = this.f349475d.f349482f;
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/uic/AlbumScrollPerformanceUIC$improveScrollGallery$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        Set set;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/uic/AlbumScrollPerformanceUIC$improveScrollGallery$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i17 == 0) {
            ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/uic/AlbumScrollPerformanceUIC$improveScrollGallery$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
            return;
        }
        m0 m0Var = this.f349475d;
        h0 h0Var = (h0) ((oh5.n) m0Var.f349484h).getValue();
        if (h0Var != null && h0Var.f349443g) {
            ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/uic/AlbumScrollPerformanceUIC$improveScrollGallery$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
            return;
        }
        st2.u uVar = m0Var.f349483g;
        if ((uVar != null && uVar.f358939i) && uVar != null && !uVar.f358938h) {
            if (uVar.f358940m == null || uVar.f358941n == null) {
                uVar.f358939i = false;
            } else {
                LinearLayoutManager linearLayoutManager = uVar.f358934d;
                int iW = linearLayoutManager.w();
                int iY = linearLayoutManager.y();
                ji5.k kVar = uVar.f358940m;
                ji5.k kVar2 = null;
                String str = uVar.f358937g;
                if (kVar != null && iW < kVar.f280342d) {
                    m2.j(str, "checkInvalidRecheckUnBindRange: up range null, vis:[" + iW + ',' + iY + ']', null);
                    uVar.f358940m = null;
                }
                ji5.k kVar3 = uVar.f358941n;
                if (kVar3 != null && iY > kVar3.f280343e) {
                    m2.j(str, "checkInvalidRecheckUnBindRange: down range null, vis:[" + iW + ',' + iY + ']', null);
                    uVar.f358941n = null;
                }
                ji5.k kVar4 = uVar.f358941n;
                if (kVar4 != null || uVar.f358940m != null) {
                    ji5.k kVar5 = uVar.f358940m;
                    if (kVar5 != null && iW >= kVar5.f280342d && iW <= kVar5.f280343e) {
                        kVar2 = kVar5;
                    } else if (kVar4 != null && iY >= kVar4.f280342d && iY <= kVar4.f280343e) {
                        kVar2 = kVar4;
                    }
                }
                if (kVar2 != null) {
                    ji5.k kVar6 = new ji5.k(iW, iY);
                    ArrayList arrayList2 = new ArrayList();
                    ph5.x0 it = kVar6.iterator();
                    while (true) {
                        boolean z16 = ((ji5.j) it).f280347f;
                        set = uVar.f358942o;
                        if (!z16) {
                            break;
                        }
                        Object next = it.next();
                        int iIntValue = ((Number) next).intValue();
                        if (!set.contains(Integer.valueOf(iIntValue)) && kVar2.k(iIntValue)) {
                            arrayList2.add(next);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ((Number) ph5.n0.V(arrayList2)).intValue();
                        ((Number) ph5.n0.g0(arrayList2)).intValue();
                        Iterator it5 = arrayList2.iterator();
                        while (it5.hasNext()) {
                            int iIntValue2 = ((Number) it5.next()).intValue();
                            RecyclerView recyclerView2 = uVar.f358935e;
                            h3 h3VarO0 = recyclerView2.o0(iIntValue2);
                            if (h3VarO0 != null) {
                                c2 adapter = recyclerView2.getAdapter();
                                if (adapter != null) {
                                    adapter.onBindViewHolder(h3VarO0, iIntValue2);
                                }
                                set.add(Integer.valueOf(iIntValue2));
                            }
                        }
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/uic/AlbumScrollPerformanceUIC$improveScrollGallery$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
