package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.g10;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class sl extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTopicTimelineUI f104730d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl(FinderTopicTimelineUI finderTopicTimelineUI) {
        super(0);
        this.f104730d = finderTopicTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView;
        TextView textView2;
        FinderTopicTimelineUI finderTopicTimelineUI = this.f104730d;
        g10 g10Var = finderTopicTimelineUI.B;
        if (g10Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x = g10Var.l().getF200111x();
        if (f200111x != null && (textView2 = (TextView) f200111x.findViewById(R.id.ili)) != null) {
            textView2.setText(R.string.f47781el3);
        }
        g10 g10Var2 = finderTopicTimelineUI.B;
        if (g10Var2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x2 = g10Var2.l().getF200111x();
        if (f200111x2 != null && (textView = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
            textView.setTextColor(finderTopicTimelineUI.getResources().getColor(R.color.FG_2));
        }
        g10 g10Var3 = finderTopicTimelineUI.B;
        if (g10Var3 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x3 = g10Var3.l().getF200111x();
        TextView textView3 = f200111x3 != null ? (TextView) f200111x3.findViewById(R.id.ili) : null;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        g10 g10Var4 = finderTopicTimelineUI.B;
        if (g10Var4 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RefreshLoadMoreLayout.I(g10Var4.l(), null, 1, null);
        g10 g10Var5 = finderTopicTimelineUI.B;
        if (g10Var5 != null) {
            RefreshLoadMoreLayout.r(g10Var5.l(), false, null, rl.f104700d, 3, null);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }
}
