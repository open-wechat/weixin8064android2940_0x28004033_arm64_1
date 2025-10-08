package com.tencent.mm.plugin.finder.feed.ui;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderPostPagePreviewStruct;
import com.tencent.mm.plugin.finder.loader.FinderAtFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import wq4.c40;
import wq4.d40;
import wq4.q04;
import wq4.t95;

/* loaded from: classes2.dex */
public final class qg implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a */
    public final /* synthetic */ FinderAtFeedLoader f104663a;

    /* renamed from: b */
    public final /* synthetic */ FinderPostPreviewUI f104664b;

    public qg(FinderAtFeedLoader finderAtFeedLoader, FinderPostPreviewUI finderPostPreviewUI) {
        this.f104663a = finderAtFeedLoader;
        this.f104664b = finderPostPreviewUI;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        FinderAtFeedLoader finderAtFeedLoader = this.f104663a;
        Object objX = ph5.n0.X(finderAtFeedLoader.getDataList());
        sf2.r1 r1Var = objX instanceof sf2.r1 ? (sf2.r1) objX : null;
        FinderPostPreviewUI finderPostPreviewUI = this.f104664b;
        if (r1Var != null) {
            r1Var.getFeedObject().setPostFinish();
            q04 q04Var = (q04) ph5.n0.X(r1Var.getFeedObject().getMediaList());
            if (q04Var != null && r1Var.getIsPreview() && ((c40) q04Var.getCustom(21)) != null) {
                c40 c40Var = (c40) q04Var.getCustom(21);
                kotlin.jvm.internal.o.d(c40Var);
                d40 d40Var = c40Var.f396131i;
                kotlin.jvm.internal.o.d(d40Var);
                if (d40Var.f397073z != null) {
                    if (finderPostPreviewUI.L) {
                        Rect rect = new Rect();
                        jb0.v vVar = (jb0.v) bv4.n0.c(jb0.v.class);
                        t95 t95Var = d40Var.f397073z.f400228d;
                        ((f12.o2) vVar).getClass();
                        com.tencent.mm.plugin.vlog.model.x.f(t95Var, rect);
                        q04Var.set(4, Float.valueOf(rect.width()));
                        q04Var.set(5, Float.valueOf(rect.height()));
                    } else {
                        Rect rect2 = new Rect();
                        jb0.v vVar2 = (jb0.v) bv4.n0.c(jb0.v.class);
                        t95 t95Var2 = d40Var.A.f400228d;
                        ((f12.o2) vVar2).getClass();
                        com.tencent.mm.plugin.vlog.model.x.f(t95Var2, rect2);
                        q04Var.set(4, Float.valueOf(rect2.width()));
                        q04Var.set(5, Float.valueOf(rect2.height()));
                    }
                } else if (finderPostPreviewUI.L) {
                    q04Var.set(4, Float.valueOf(d40Var.f397055e));
                    q04Var.set(5, Float.valueOf(d40Var.f397056f));
                } else {
                    Rect rect3 = new Rect();
                    jb0.v vVar3 = (jb0.v) bv4.n0.c(jb0.v.class);
                    t95 t95Var3 = d40Var.f397057g;
                    ((f12.o2) vVar3).getClass();
                    com.tencent.mm.plugin.vlog.model.x.f(t95Var3, rect3);
                    q04Var.set(4, Float.valueOf(rect3.width()));
                    q04Var.set(5, Float.valueOf(rect3.height()));
                }
            }
        }
        Object objX2 = ph5.n0.X(finderAtFeedLoader.getDataList());
        sf2.c1 c1Var = objX2 instanceof sf2.c1 ? (sf2.c1) objX2 : null;
        if (c1Var != null && c1Var.getIsPreview()) {
            c1Var.getFeedObject().setPostFinish();
        }
        com.tencent.mm.plugin.finder.feed.in inVar = finderPostPreviewUI.f103723w;
        if (inVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = inVar.l().getRecyclerView().getLayoutManager();
        FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
        if (finderLinearLayoutManager != null) {
            int initPos = finderAtFeedLoader.getInitPos();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(initPos));
            Collections.reverse(arrayList);
            ie0.a.d(finderLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderPostPreviewUI$initOnCreate$4$3", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            finderLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/feed/ui/FinderPostPreviewUI$initOnCreate$4$3", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            finderLinearLayoutManager.C = false;
        }
        Object objX3 = ph5.n0.X(finderAtFeedLoader.getDataList());
        BaseFinderFeed baseFinderFeed = objX3 instanceof BaseFinderFeed ? (BaseFinderFeed) objX3 : null;
        if (baseFinderFeed != null && baseFinderFeed.getIsPreview()) {
            jb0.a0 a0Var = (jb0.a0) bv4.n0.c(jb0.a0.class);
            int i17 = finderPostPreviewUI.L ? 1 : 2;
            ((f12.t2) a0Var).getClass();
            FinderPostPagePreviewStruct finderPostPagePreviewStruct = pb4.b.f326500a;
            finderPostPagePreviewStruct.f54709i = i17;
            finderPostPagePreviewStruct.f54710j = 2;
            finderPostPagePreviewStruct.k();
        }
        if (i16 > 0) {
            View viewFindViewById = finderPostPreviewUI.findViewById(R.id.imf);
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderPostPreviewUI$initOnCreate$4$3", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderPostPreviewUI$initOnCreate$4$3", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewFindViewById2 = finderPostPreviewUI.findViewById(R.id.imf);
        if (viewFindViewById2 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderPostPreviewUI$initOnCreate$4$3", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/ui/FinderPostPreviewUI$initOnCreate$4$3", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById3 = finderPostPreviewUI.findViewById(R.id.oai);
        if (viewFindViewById3 == null) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderPostPreviewUI$initOnCreate$4$3", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/feed/ui/FinderPostPreviewUI$initOnCreate$4$3", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
