package ix4;

import android.view.View;
import android.widget.AbsListView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import bv4.n0;
import c70.x2;
import com.tencent.mm.feature.performance.q1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes11.dex */
public final class i0 extends t2 implements AbsListView.OnScrollListener {

    /* renamed from: d */
    public final AbsListView.OnScrollListener f275010d;

    /* renamed from: e */
    public final g0 f275011e;

    /* renamed from: f */
    public h0 f275012f;

    public i0(String tag, AbsListView.OnScrollListener onScrollListener, g0 listener, int i16, kotlin.jvm.internal.i iVar) {
        onScrollListener = (i16 & 2) != 0 ? null : onScrollListener;
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f275010d = onScrollListener;
        this.f275011e = listener;
        this.f275012f = h0.f275001d;
    }

    public final void a(View view, int i16) {
        if (m2.k()) {
            Objects.toString(this.f275012f);
        }
        g0 g0Var = this.f275011e;
        if (i16 != 0 && this.f275012f == h0.f275001d) {
            this.f275012f = h0.f275002e;
            g0Var.getClass();
            ((q1) ((x2) n0.c(x2.class))).aa(g0Var);
        } else if (i16 == 0 && this.f275012f == h0.f275002e) {
            this.f275012f = h0.f275001d;
            g0Var.f();
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/report/FPSDetectOnScrollListener", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        AbsListView.OnScrollListener onScrollListener = this.f275010d;
        if (onScrollListener != null) {
            onScrollListener.onScroll(absListView, i16, i17, i18);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/report/FPSDetectOnScrollListener", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/report/FPSDetectOnScrollListener", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        AbsListView.OnScrollListener onScrollListener = this.f275010d;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(absListView, i16);
        }
        a(absListView, i16);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/report/FPSDetectOnScrollListener", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/report/FPSDetectOnScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/report/FPSDetectOnScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/report/FPSDetectOnScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        a(recyclerView, i16);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/report/FPSDetectOnScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }
}
