package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public final class bv {

    /* renamed from: a */
    public final ViewGroup f111365a;

    /* renamed from: b */
    public final k72.r0 f111366b;

    /* renamed from: c */
    public final kotlinx.coroutines.x0 f111367c;

    /* renamed from: d */
    public final di5.a f111368d;

    /* renamed from: e */
    public final RecyclerView f111369e;

    /* renamed from: f */
    public final ConstraintLayout f111370f;

    /* renamed from: g */
    public final TextView f111371g;

    /* renamed from: h */
    public final ConstraintLayout f111372h;

    /* renamed from: i */
    public boolean f111373i;

    /* renamed from: j */
    public com.tencent.mm.protobuf.g f111374j;

    /* renamed from: k */
    public int f111375k;

    /* renamed from: l */
    public di5.p f111376l;

    /* renamed from: m */
    public di5.a f111377m;

    public bv(ViewGroup root, k72.r0 controller, kotlinx.coroutines.x0 x0Var, di5.a aVar) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f111365a = root;
        this.f111366b = controller;
        this.f111367c = x0Var;
        this.f111368d = aVar;
        View viewFindViewById = root.findViewById(R.id.s71);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f111369e = recyclerView;
        ConstraintLayout constraintLayout = (ConstraintLayout) root.findViewById(R.id.rfp);
        this.f111370f = constraintLayout;
        View viewFindViewById2 = root.findViewById(R.id.qgx);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f111371g = (TextView) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.rfs);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f111372h = (ConstraintLayout) viewFindViewById3;
        this.f111377m = av.f111277d;
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new xu(this));
        }
        recyclerView.f(new cv(recyclerView, new kotlin.jvm.internal.f0(), new yu(this)));
    }

    public final void a(int i16) {
        kotlinx.coroutines.x0 x0Var;
        androidx.recyclerview.widget.c2 adapter = this.f111369e.getAdapter();
        if (adapter != null) {
            int itemCount = adapter.getItemCount();
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRequestSongRvWidget", "lastVisiblePosition " + i16 + " datalist size " + itemCount + " continue flag " + this.f111375k + " loadingMore " + this.f111373i, null);
            if (this.f111375k <= 0 || itemCount == 0 || i16 < itemCount - 1 || this.f111373i || (x0Var = this.f111367c) == null) {
                return;
            }
            kotlinx.coroutines.l.d(x0Var, null, null, new zu(this, null), 3, null);
        }
    }

    public final void b() {
        ViewGroup viewGroup = this.f111365a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewGroup, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewGroup.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewGroup, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void c(List data, String emptyTips) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(emptyTips, "emptyTips");
        ViewGroup viewGroup = this.f111365a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewGroup, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "hideLoading", "(Ljava/util/List;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewGroup.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewGroup, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "hideLoading", "(Ljava/util/List;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        RecyclerView recyclerView = this.f111369e;
        int i16 = data.isEmpty() ^ true ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "hideLoading", "(Ljava/util/List;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        recyclerView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "hideLoading", "(Ljava/util/List;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f111371g;
        int i17 = data.isEmpty() ? 0 : 8;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Integer.valueOf(i17));
        Collections.reverse(arrayList3);
        ie0.a.d(textView, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "hideLoading", "(Ljava/util/List;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(textView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "hideLoading", "(Ljava/util/List;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ConstraintLayout constraintLayout = this.f111370f;
        if (constraintLayout != null) {
            int i18 = data.isEmpty() ? 0 : 8;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Integer.valueOf(i18));
            Collections.reverse(arrayList4);
            ie0.a.d(constraintLayout, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "hideLoading", "(Ljava/util/List;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            constraintLayout.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(constraintLayout, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "hideLoading", "(Ljava/util/List;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f111371g.setText(emptyTips);
        ConstraintLayout constraintLayout2 = this.f111372h;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(constraintLayout2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "hideLoading", "(Ljava/util/List;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        constraintLayout2.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(constraintLayout2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "hideLoading", "(Ljava/util/List;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void d() {
        RecyclerView.LayoutManager layoutManager = this.f111369e.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            a(linearLayoutManager.y());
        }
    }

    public final void e() {
        ViewGroup viewGroup = this.f111365a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewGroup, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewGroup.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewGroup, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        RecyclerView recyclerView = this.f111369e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        recyclerView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f111371g;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(textView, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(textView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ConstraintLayout constraintLayout = this.f111370f;
        if (constraintLayout != null) {
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(constraintLayout, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            constraintLayout.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(constraintLayout, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ConstraintLayout constraintLayout2 = this.f111372h;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(constraintLayout2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        constraintLayout2.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(constraintLayout2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSongRvWidget", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
