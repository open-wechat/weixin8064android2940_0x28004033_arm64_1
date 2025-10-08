package ub4;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import wq4.vp;

/* loaded from: classes7.dex */
public final class h0 extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final int f371926d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1 f371927e;

    public h0(g1 g1Var, int i16) {
        this.f371927e = g1Var;
        this.f371926d = i16;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$CaptionScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        g1 g1Var = this.f371927e;
        if (i16 != 0) {
            if (i16 == 1) {
                g1Var.I = true;
                di5.a videoPauseListener = g1Var.getVideoPauseListener();
                if (videoPauseListener != null) {
                    videoPauseListener.invoke();
                }
            }
        } else if (g1Var.I) {
            List list = g1Var.A;
            int i17 = this.f371926d;
            long j16 = ((vp) ((k0) list.get(i17)).f371944f.get(((Number) g1Var.H.get(i17)).intValue())).f412713e;
            di5.l videoSeekListener = g1Var.getVideoSeekListener();
            if (videoSeekListener != null) {
                if (j16 >= 2147483637) {
                    j16 = 0;
                }
                videoSeekListener.invoke(Long.valueOf(j16));
            }
            g1Var.I = false;
            g1.g(g1Var, i17);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$CaptionScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$CaptionScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        g1 g1Var = this.f371927e;
        if (!g1Var.I) {
            ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$CaptionScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
            return;
        }
        List list = g1Var.H;
        int i18 = this.f371926d;
        int iIntValue = ((Number) list.get(i18)).intValue();
        RecyclerView.LayoutManager layoutManager = ((RecyclerView) g1Var.getCaptionViews().get(i18)).getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int iW = (linearLayoutManager.w() + linearLayoutManager.y()) / 2;
        List list2 = g1Var.A;
        if (iW == ((k0) list2.get(i18)).f371945g) {
            ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$CaptionScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
            return;
        }
        int i19 = iW - 1;
        int i26 = iW + 1;
        if (i19 <= i26) {
            while (true) {
                if (!g1.f(g1Var, i18, linearLayoutManager.findViewByPosition(i19))) {
                    if (i19 == i26) {
                        break;
                    } else {
                        i19++;
                    }
                } else {
                    list.set(i18, Integer.valueOf(i19));
                    ((k0) list2.get(i18)).f371945g = ((Number) list.get(i18)).intValue();
                    ((k0) list2.get(i18)).w(linearLayoutManager.findViewByPosition(iIntValue));
                    ((k0) list2.get(i18)).v(linearLayoutManager.findViewByPosition(((Number) list.get(i18)).intValue()), null);
                    Objects.toString(list);
                    break;
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$CaptionScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
