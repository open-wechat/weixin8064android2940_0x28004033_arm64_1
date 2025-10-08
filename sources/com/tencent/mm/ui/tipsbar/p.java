package com.tencent.mm.ui.tipsbar;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.RelativeLayout;
import bv4.n0;
import java.util.ArrayList;
import java.util.Collections;
import lq1.v;

/* loaded from: classes3.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChatTipsBarGroup f196733d;

    public p(ChatTipsBarGroup chatTipsBarGroup) {
        this.f196733d = chatTipsBarGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tipsbar/ChatTipsBarGroup$selfClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChatTipsBarGroup tipsBarList = this.f196733d;
        if (tipsBarList.f196697n || tipsBarList.f196698o) {
            ie0.a.h(this, "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup$selfClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int iOrdinal = tipsBarList.f196699p.f196710a.ordinal();
        if (iOrdinal == 0) {
            RelativeLayout relativeLayout = tipsBarList.f196691e;
            int height = relativeLayout.getHeight();
            tipsBarList.c();
            relativeLayout.setClipToOutline(true);
            View view2 = tipsBarList.f196695i;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "animToExpandMode", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "animToExpandMode", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            tipsBarList.f196698o = true;
            ViewPropertyAnimator viewPropertyAnimatorAlpha = tipsBarList.f196695i.animate().alpha(1.0f);
            viewPropertyAnimatorAlpha.setInterpolator(new AccelerateDecelerateInterpolator());
            viewPropertyAnimatorAlpha.setDuration(250L);
            viewPropertyAnimatorAlpha.start();
            viewPropertyAnimatorAlpha.setUpdateListener(new g(tipsBarList, height));
            viewPropertyAnimatorAlpha.setListener(new h(tipsBarList, viewPropertyAnimatorAlpha));
            kotlin.jvm.internal.o.g(tipsBarList, "tipsBarList");
            ((kq1.a) ((v) n0.c(v.class))).hc("group_msg_set_top_list_open", tipsBarList, null, 26356);
        } else if (iOrdinal == 1) {
            int height2 = tipsBarList.f196691e.getHeight();
            tipsBarList.d();
            View view3 = tipsBarList.f196695i;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "animToFoldMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup", "animToFoldMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = tipsBarList.f196696m;
            ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = height2;
                view4.setLayoutParams(layoutParams);
            }
            tipsBarList.f196697n = true;
            tipsBarList.f196695i.post(new l(tipsBarList, height2));
            kotlin.jvm.internal.o.g(tipsBarList, "tipsBarList");
            ((kq1.a) ((v) n0.c(v.class))).hc("group_msg_set_top_list_close", tipsBarList, null, 26356);
        }
        ie0.a.h(this, "com/tencent/mm/ui/tipsbar/ChatTipsBarGroup$selfClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
