package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class r20 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x20 f112984d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r20(x20 x20Var) {
        super(0);
        this.f112984d = x20Var;
    }

    @Override // di5.a
    public Object invoke() {
        x20 x20Var = this.f112984d;
        LiveBottomSheetPanel liveBottomSheetPanel = x20Var.f113599h;
        if (liveBottomSheetPanel == null) {
            kotlin.jvm.internal.o.o("container");
            throw null;
        }
        if (!liveBottomSheetPanel.isShowing) {
            View view = x20Var.f113598g;
            if (view == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTogetherWidget$hideLoading$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTogetherWidget$hideLoading$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            LiveBottomSheetPanel liveBottomSheetPanel2 = x20Var.f113599h;
            if (liveBottomSheetPanel2 == null) {
                kotlin.jvm.internal.o.o("container");
                throw null;
            }
            liveBottomSheetPanel2.f();
        }
        x20Var.d();
        TextView textView = x20Var.f113602k;
        if (textView != null) {
            textView.setVisibility(8);
        }
        FrameLayout frameLayout = x20Var.f113596e;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}
