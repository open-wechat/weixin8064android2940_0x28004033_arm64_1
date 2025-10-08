package xf4;

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public final class n0 extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f423097d;

    public n0(s0 s0Var) {
        this.f423097d = s0Var;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/view/WalletComplexDatePicker$listScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/view/WalletComplexDatePicker$listScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/view/WalletComplexDatePicker$listScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        s0 s0Var = this.f423097d;
        if (s0Var.f423154J != null) {
            if (s0Var.I <= 0) {
                ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/view/WalletComplexDatePicker$listScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
                return;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int iW = linearLayoutManager.w();
                List list = s0Var.E;
                j1 j1Var = (j1) ((ArrayList) list).get(iW);
                int i18 = s0Var.H;
                boolean z16 = false;
                if (i18 == 0 || i18 != j1Var.f423080d) {
                    s0Var.H = j1Var.f423080d;
                    FrameLayout frameLayout = s0Var.C;
                    if (frameLayout == null) {
                        kotlin.jvm.internal.o.o("headerLayout");
                        throw null;
                    }
                    frameLayout.setVisibility(0);
                    s0Var.m();
                }
                if (j1Var.f423077a != 1) {
                    int i19 = j1Var.f423078b;
                    if (i19 < 0) {
                        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/view/WalletComplexDatePicker$listScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
                        return;
                    }
                    j1 j1Var2 = (j1) ((ArrayList) list).get(i19);
                    int size = ((ArrayList) list).size();
                    int i26 = j1Var2.f423079c;
                    if (size <= i26 || i26 <= 0) {
                        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/view/WalletComplexDatePicker$listScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
                        return;
                    }
                    j1Var = (j1) ((ArrayList) list).get(i26);
                }
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(j1Var.f423078b);
                if (viewFindViewByPosition == null) {
                    ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/view/WalletComplexDatePicker$listScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
                    return;
                }
                int i27 = s0Var.I;
                int top = viewFindViewByPosition.getTop();
                if (1 <= top && top <= i27) {
                    z16 = true;
                }
                if (z16) {
                    FrameLayout frameLayout2 = s0Var.C;
                    if (frameLayout2 == null) {
                        kotlin.jvm.internal.o.o("headerLayout");
                        throw null;
                    }
                    frameLayout2.setY(viewFindViewByPosition.getTop() - s0Var.I);
                } else {
                    FrameLayout frameLayout3 = s0Var.C;
                    if (frameLayout3 == null) {
                        kotlin.jvm.internal.o.o("headerLayout");
                        throw null;
                    }
                    frameLayout3.setY(0.0f);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/view/WalletComplexDatePicker$listScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
