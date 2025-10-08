package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderFriendLikeLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderFriendLikeLoader f104388d;

    /* renamed from: e */
    public final /* synthetic */ FinderFriendLikeFeedUI f104389e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(FinderFriendLikeLoader finderFriendLikeLoader, FinderFriendLikeFeedUI finderFriendLikeFeedUI) {
        super(1);
        this.f104388d = finderFriendLikeLoader;
        this.f104389e = finderFriendLikeFeedUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TextView textView;
        TextView textView2;
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (!((com.tencent.mm.plugin.finder.feed.model.k2) it).getHasMore() && this.f104388d.getDataListJustForAdapter().size() != 0) {
            FinderFriendLikeFeedUI finderFriendLikeFeedUI = this.f104389e;
            com.tencent.mm.plugin.finder.feed.fb fbVar = finderFriendLikeFeedUI.f103431s;
            if (fbVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x = fbVar.f101166n.getF200111x();
            if (f200111x != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(f200111x, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderFriendLikeFeedUI$initOnCreate$1$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                f200111x.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(f200111x, "com/tencent/mm/plugin/finder/feed/ui/FinderFriendLikeFeedUI$initOnCreate$1$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            com.tencent.mm.plugin.finder.feed.fb fbVar2 = finderFriendLikeFeedUI.f103431s;
            if (fbVar2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x2 = fbVar2.f101166n.getF200111x();
            if (f200111x2 != null && (textView2 = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
                textView2.setText(R.string.el3);
            }
            com.tencent.mm.plugin.finder.feed.fb fbVar3 = finderFriendLikeFeedUI.f103431s;
            if (fbVar3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x3 = fbVar3.f101166n.getF200111x();
            if (f200111x3 != null && (textView = (TextView) f200111x3.findViewById(R.id.ili)) != null) {
                textView.setTextColor(finderFriendLikeFeedUI.getResources().getColor(R.color.FG_2));
            }
            com.tencent.mm.plugin.finder.feed.fb fbVar4 = finderFriendLikeFeedUI.f103431s;
            if (fbVar4 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x4 = fbVar4.f101166n.getF200111x();
            TextView textView3 = f200111x4 != null ? (TextView) f200111x4.findViewById(R.id.ili) : null;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            com.tencent.mm.plugin.finder.feed.fb fbVar5 = finderFriendLikeFeedUI.f103431s;
            if (fbVar5 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x5 = fbVar5.f101166n.getF200111x();
            View viewFindViewById = f200111x5 != null ? f200111x5.findViewById(R.id.ilg) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                View view = viewFindViewById;
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderFriendLikeFeedUI$initOnCreate$1$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderFriendLikeFeedUI$initOnCreate$1$1", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
