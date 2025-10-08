package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderAllPostFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderAllPostFeedUI f104311d;

    /* renamed from: e */
    public final /* synthetic */ FinderAllPostFeedLoader f104312e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(FinderAllPostFeedUI finderAllPostFeedUI, FinderAllPostFeedLoader finderAllPostFeedLoader) {
        super(1);
        this.f104311d = finderAllPostFeedUI;
        this.f104312e = finderAllPostFeedLoader;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList arrayList;
        TextView textView;
        TextView textView2;
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.plugin.finder.feed.model.p pVar = (com.tencent.mm.plugin.finder.feed.model.p) it;
        if (!pVar.getHasMore()) {
            FinderAllPostFeedUI finderAllPostFeedUI = this.f104311d;
            com.tencent.mm.plugin.finder.feed.i iVar = finderAllPostFeedUI.f103352s;
            if (iVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x = iVar.f101166n.getF200111x();
            if (f200111x != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(f200111x, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderAllPostFeedUI$initOnCreate$2$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                f200111x.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(f200111x, "com/tencent/mm/plugin/finder/feed/ui/FinderAllPostFeedUI$initOnCreate$2$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            com.tencent.mm.plugin.finder.feed.i iVar2 = finderAllPostFeedUI.f103352s;
            if (iVar2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x2 = iVar2.f101166n.getF200111x();
            if (f200111x2 != null && (textView2 = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
                textView2.setText(R.string.el3);
            }
            com.tencent.mm.plugin.finder.feed.i iVar3 = finderAllPostFeedUI.f103352s;
            if (iVar3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x3 = iVar3.f101166n.getF200111x();
            if (f200111x3 != null && (textView = (TextView) f200111x3.findViewById(R.id.ili)) != null) {
                textView.setTextColor(finderAllPostFeedUI.getResources().getColor(R.color.FG_2));
            }
            com.tencent.mm.plugin.finder.feed.i iVar4 = finderAllPostFeedUI.f103352s;
            if (iVar4 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x4 = iVar4.f101166n.getF200111x();
            TextView textView3 = f200111x4 != null ? (TextView) f200111x4.findViewById(R.id.ili) : null;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            com.tencent.mm.plugin.finder.feed.i iVar5 = finderAllPostFeedUI.f103352s;
            if (iVar5 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x5 = iVar5.f101166n.getF200111x();
            View viewFindViewById = f200111x5 != null ? f200111x5.findViewById(R.id.ilg) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderAllPostFeedUI$initOnCreate$2$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderAllPostFeedUI$initOnCreate$2$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        FinderAllPostFeedLoader finderAllPostFeedLoader = this.f104312e;
        String f116508d = finderAllPostFeedLoader.getF116508d();
        StringBuilder sb6 = new StringBuilder("[fetchEndCallback] pullType:");
        sb6.append(it.getPullType());
        sb6.append(" fromPreload:");
        boolean z16 = pVar.f102380a;
        sb6.append(z16);
        sb6.append("] incrementList.size:");
        List incrementList = it.getIncrementList();
        sb6.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(f116508d, sb6.toString(), null);
        if (z16) {
            List<sf2.j5> incrementList2 = it.getIncrementList();
            if (incrementList2 != null) {
                arrayList = new ArrayList(ph5.d0.q(incrementList2, 10));
                for (sf2.j5 j5Var : incrementList2) {
                    kotlin.jvm.internal.o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
                    arrayList.add(((BaseFinderFeed) j5Var).getFeedObject().getFeedObject());
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                dl2.t.f214868a.j(arrayList, 458752, finderAllPostFeedLoader.getContextObj());
            }
        } else if (it.getPullType() == 0) {
            com.tencent.mm.plugin.finder.feed.model.internal.z0 z0Var = new com.tencent.mm.plugin.finder.feed.model.internal.z0(0L, 1, null);
            com.tencent.mm.plugin.finder.assist.y5.f97202a = z0Var;
            z0Var.d(pVar);
        }
        return oh5.f0.f319900a;
    }
}
