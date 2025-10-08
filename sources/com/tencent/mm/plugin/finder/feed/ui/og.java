package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class og extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderPostPreviewUI f104597d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og(FinderPostPreviewUI finderPostPreviewUI) {
        super(0);
        this.f104597d = finderPostPreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView;
        TextView textView2;
        FinderPostPreviewUI finderPostPreviewUI = this.f104597d;
        com.tencent.mm.plugin.finder.feed.in inVar = finderPostPreviewUI.f103723w;
        if (inVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x = inVar.l().getF200111x();
        if (f200111x != null && (textView2 = (TextView) f200111x.findViewById(R.id.ili)) != null) {
            textView2.setText(R.string.el3);
        }
        com.tencent.mm.plugin.finder.feed.in inVar2 = finderPostPreviewUI.f103723w;
        if (inVar2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x2 = inVar2.l().getF200111x();
        if (f200111x2 != null && (textView = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
            textView.setTextColor(finderPostPreviewUI.getResources().getColor(R.color.FG_2));
        }
        com.tencent.mm.plugin.finder.feed.in inVar3 = finderPostPreviewUI.f103723w;
        if (inVar3 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x3 = inVar3.l().getF200111x();
        TextView textView3 = f200111x3 != null ? (TextView) f200111x3.findViewById(R.id.ili) : null;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        com.tencent.mm.plugin.finder.feed.in inVar4 = finderPostPreviewUI.f103723w;
        if (inVar4 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x4 = inVar4.l().getF200111x();
        View viewFindViewById = f200111x4 != null ? f200111x4.findViewById(R.id.ilg) : null;
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            View view = viewFindViewById;
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderPostPreviewUI$initOnCreate$4$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderPostPreviewUI$initOnCreate$4$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
