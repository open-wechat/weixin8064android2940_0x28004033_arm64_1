package uc4;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.vlog.ui.widget.VLogThumbView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import tb4.c0;

/* loaded from: classes10.dex */
public final class o extends t2 {

    /* renamed from: d */
    public final /* synthetic */ VLogThumbView f372138d;

    public o(VLogThumbView vLogThumbView) {
        this.f372138d = vLogThumbView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/widget/VLogThumbView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        m2.j("MicroMsg.VLogThumbView", "onScrollStateChanged: " + i16, null);
        VLogThumbView vLogThumbView = this.f372138d;
        if (i16 == 0) {
            if (vLogThumbView.A) {
                vLogThumbView.f166082n = true;
                c0 c0Var = vLogThumbView.f166093y;
                if (c0Var != null) {
                    c0Var.resume();
                }
                vLogThumbView.A = false;
            }
            vLogThumbView.I = false;
        } else if (i16 == 1) {
            if (!vLogThumbView.I) {
                vLogThumbView.setScrollCount(vLogThumbView.getScrollCount() + 1);
            }
            vLogThumbView.I = true;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/widget/VLogThumbView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        int i18;
        c0 c0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/widget/VLogThumbView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        VLogThumbView vLogThumbView = this.f372138d;
        boolean z16 = vLogThumbView.B;
        if (z16) {
            vLogThumbView.f166084p += i16;
        }
        int i19 = vLogThumbView.f166084p;
        if (!vLogThumbView.f166082n && z16 && (i18 = vLogThumbView.f166079h) > 0 && i16 != 0 && (c0Var = vLogThumbView.f166093y) != null) {
            long j16 = vLogThumbView.f166081m;
            long j17 = vLogThumbView.f166080i;
            c0.b(c0Var, (((j16 - j17) * i19) / i18) + j17, null, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/widget/VLogThumbView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
