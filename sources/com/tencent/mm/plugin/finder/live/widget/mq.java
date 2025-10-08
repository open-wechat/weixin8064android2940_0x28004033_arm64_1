package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.o60;

/* loaded from: classes3.dex */
public final class mq extends d0 {
    public final tb2.e H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public View f112529J;
    public View K;
    public View L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq(Context context, tb2.e buContext) {
        super(context, false, null, 0.0f, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        this.H = buContext;
    }

    public static final void Q(mq mqVar, o60 o60Var) {
        tb2.e eVar = mqVar.H;
        if (((kotlinx.coroutines.flow.g3) ((zd2.x0) eVar.a(zd2.x0.class)).D).getValue() == o60Var) {
            d0.h(mqVar, false, 1, null);
            return;
        }
        ((kotlinx.coroutines.flow.g3) ((zd2.x0) eVar.a(zd2.x0.class)).D).i(o60Var);
        mqVar.R();
        ah0.v.T(300L, new lq(mqVar));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        M(this.f111497e.getDrawable(R.drawable.clh));
        P();
        View viewFindViewById = rootView.findViewById(R.id.t1u);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.I = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.t1q);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f112529J = viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.t1o);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.K = viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.t1s);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.L = viewFindViewById4;
        View view = this.K;
        if (view == null) {
            kotlin.jvm.internal.o.o("fullModeItemView");
            throw null;
        }
        view.setOnClickListener(new jq(this));
        View view2 = this.L;
        if (view2 != null) {
            view2.setOnClickListener(new kq(this));
        } else {
            kotlin.jvm.internal.o.o("simpleModeItemView");
            throw null;
        }
    }

    public final void R() {
        if (((kotlinx.coroutines.flow.g3) ((zd2.x0) this.H.a(zd2.x0.class)).D).getValue() == o60.CREATELIVEPAGEMODE_SIMPLE_MODE) {
            View view = this.I;
            if (view == null) {
                kotlin.jvm.internal.o.o("simpleModeChosen");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostPageModePanel", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostPageModePanel", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f112529J;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("fullModeChosen");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostPageModePanel", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostPageModePanel", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.I;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("simpleModeChosen");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostPageModePanel", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostPageModePanel", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f112529J;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("fullModeChosen");
            throw null;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostPageModePanel", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostPageModePanel", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.e5c;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public String y() {
        String string = this.f111497e.getString(R.string.f47648nm1);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
