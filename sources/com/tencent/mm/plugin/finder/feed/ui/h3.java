package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderFriendFoldedTimelineUI f104349d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(FinderFriendFoldedTimelineUI finderFriendFoldedTimelineUI) {
        super(1);
        this.f104349d = finderFriendFoldedTimelineUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View viewFindViewById;
        View viewFindViewById2;
        TextView textView;
        TextView textView2;
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderFriendFoldedTimelineUI finderFriendFoldedTimelineUI = this.f104349d;
        com.tencent.mm.plugin.finder.feed.db dbVar = finderFriendFoldedTimelineUI.f103424v;
        if (dbVar == null) {
            kotlin.jvm.internal.o.o("mViewCallback");
            throw null;
        }
        View f200111x = dbVar.l().getF200111x();
        if (f200111x != null && (textView2 = (TextView) f200111x.findViewById(R.id.ili)) != null) {
            textView2.setText(R.string.el3);
        }
        com.tencent.mm.plugin.finder.feed.db dbVar2 = finderFriendFoldedTimelineUI.f103424v;
        if (dbVar2 == null) {
            kotlin.jvm.internal.o.o("mViewCallback");
            throw null;
        }
        View f200111x2 = dbVar2.l().getF200111x();
        if (f200111x2 != null && (textView = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
            textView.setTextColor(finderFriendFoldedTimelineUI.getResources().getColor(R.color.FG_2));
        }
        com.tencent.mm.plugin.finder.feed.db dbVar3 = finderFriendFoldedTimelineUI.f103424v;
        if (dbVar3 == null) {
            kotlin.jvm.internal.o.o("mViewCallback");
            throw null;
        }
        View f200111x3 = dbVar3.l().getF200111x();
        TextView textView3 = f200111x3 != null ? (TextView) f200111x3.findViewById(R.id.ili) : null;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        com.tencent.mm.plugin.finder.feed.db dbVar4 = finderFriendFoldedTimelineUI.f103424v;
        if (dbVar4 == null) {
            kotlin.jvm.internal.o.o("mViewCallback");
            throw null;
        }
        View f200111x4 = dbVar4.l().getF200111x();
        View viewFindViewById3 = f200111x4 != null ? f200111x4.findViewById(R.id.ilg) : null;
        if (viewFindViewById3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderFriendFoldedTimelineUI$initOnCreate$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/feed/ui/FinderFriendFoldedTimelineUI$initOnCreate$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        com.tencent.mm.plugin.finder.feed.db dbVar5 = finderFriendFoldedTimelineUI.f103424v;
        if (dbVar5 == null) {
            kotlin.jvm.internal.o.o("mViewCallback");
            throw null;
        }
        View f200111x5 = dbVar5.l().getF200111x();
        View viewFindViewById4 = f200111x5 != null ? f200111x5.findViewById(R.id.bdv) : null;
        if (viewFindViewById4 != null) {
            viewFindViewById4.setBackground(finderFriendFoldedTimelineUI.getDrawable(R.drawable.yq));
        }
        com.tencent.mm.plugin.finder.feed.db dbVar6 = finderFriendFoldedTimelineUI.f103424v;
        if (dbVar6 == null) {
            kotlin.jvm.internal.o.o("mViewCallback");
            throw null;
        }
        View f200111x6 = dbVar6.l().getF200111x();
        if (f200111x6 != null && (viewFindViewById2 = f200111x6.findViewById(R.id.i0a)) != null) {
            viewFindViewById2.setBackgroundColor(finderFriendFoldedTimelineUI.getContext().getResources().getColor(R.color.u0));
        }
        com.tencent.mm.plugin.finder.feed.db dbVar7 = finderFriendFoldedTimelineUI.f103424v;
        if (dbVar7 == null) {
            kotlin.jvm.internal.o.o("mViewCallback");
            throw null;
        }
        View f200111x7 = dbVar7.l().getF200111x();
        if (f200111x7 != null && (viewFindViewById = f200111x7.findViewById(R.id.m3v)) != null) {
            viewFindViewById.setBackgroundColor(finderFriendFoldedTimelineUI.getContext().getResources().getColor(R.color.u0));
        }
        return oh5.f0.f319900a;
    }
}
