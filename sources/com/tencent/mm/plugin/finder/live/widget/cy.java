package com.tencent.mm.plugin.finder.live.widget;

import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.ry1;

/* loaded from: classes.dex */
public final class cy extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public final /* synthetic */ qy f111494d;

    public cy(qy qyVar) {
        this.f111494d = qyVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        String string;
        ry1 ry1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskPanel$initContentView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        qy qyVar = this.f111494d;
        com.tencent.mm.sdk.platformtools.m2.j(qyVar.I, "[onScrollStateChanged] newState:" + i16, null);
        qyVar.Y = true;
        if (i16 == 0 || i16 == 2) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iW = ((LinearLayoutManager) layoutManager).w();
            com.tencent.mm.sdk.platformtools.m2.j(qyVar.I, "[onCardSelected] pos = " + iW + ", oldSelectedPos = " + qyVar.R().f237763e, null);
            if (qyVar.R().f237763e != iW) {
                ge2.o oVarR = qyVar.R();
                if (oVarR.f237763e != iW) {
                    oVarR.f237763e = iW;
                    oVarR.notifyDataSetChanged();
                }
                TextView textView = qyVar.L;
                if (textView == null) {
                    kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                    throw null;
                }
                LinkedList linkedList = qyVar.S;
                if (linkedList == null || (ry1Var = (ry1) ph5.n0.Y(linkedList, iW)) == null || (string = ry1Var.getString(10)) == null) {
                    string = "";
                }
                textView.setText(string);
                RecyclerView recyclerView2 = qyVar.N;
                if (recyclerView2 == null) {
                    kotlin.jvm.internal.o.o("timeRv");
                    throw null;
                }
                RecyclerView.LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
                if (linearLayoutManager != null) {
                    int iT = linearLayoutManager.t();
                    int iT2 = linearLayoutManager.t();
                    if (iW <= iT) {
                        RecyclerView recyclerView3 = qyVar.N;
                        if (recyclerView3 == null) {
                            kotlin.jvm.internal.o.o("timeRv");
                            throw null;
                        }
                        recyclerView3.postDelayed(new iy(qyVar, iW), 100L);
                    }
                    if (iW >= iT2) {
                        RecyclerView recyclerView4 = qyVar.N;
                        if (recyclerView4 == null) {
                            kotlin.jvm.internal.o.o("timeRv");
                            throw null;
                        }
                        recyclerView4.postDelayed(new jy(qyVar, iW, iT2, iT), 100L);
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskPanel$initContentView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskPanel$initContentView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskPanel$initContentView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
