package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public abstract class ha0 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f126539d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126539d = oh5.h.a(new ca0(this));
    }

    public abstract View B3(c75.s0 s0Var);

    public abstract sf2.c C3();

    public abstract void D3(c75.s0 s0Var);

    public final void E3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        t42.j7 j7Var = (t42.j7) zVar.a((AppCompatActivity) context).e(t42.j7.class);
        if (j7Var != null) {
            j7Var.G3(holder, new da0(holder));
        }
    }

    public void F3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewB3 = B3(holder);
        if (viewB3 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(viewB3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/IFinderDescPanelItem", "hideWithAnimation", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewB3.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(viewB3, "com/tencent/mm/plugin/finder/viewmodel/component/IFinderDescPanelItem", "hideWithAnimation", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewB3.animate().alpha(0.0f).setDuration(250L).setListener(new ea0(viewB3, this, holder)).start();
    }

    public void G3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewB3 = B3(holder);
        if (viewB3 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewB3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/IFinderDescPanelItem", "hideWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewB3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewB3, "com/tencent/mm/plugin/finder/viewmodel/component/IFinderDescPanelItem", "hideWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public abstract boolean I3(c75.s0 s0Var, boolean z16);

    public void J3(c75.s0 holder, boolean z16, long j16, long j17) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public boolean K3(sf2.c type) {
        kotlin.jvm.internal.o.g(type, "type");
        return true;
    }

    public abstract void L3(c75.s0 s0Var);

    public void M3(boolean z16, c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        long j16 = z16 ? 150L : 0L;
        View viewB3 = B3(holder);
        if (viewB3 == null) {
            return;
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        ga0 ga0Var = new ga0(this, holder, viewB3);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(ga0Var, j16, false);
    }

    public void N3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewB3 = B3(holder);
        if (viewB3 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewB3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/IFinderDescPanelItem", "showWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewB3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewB3, "com/tencent/mm/plugin/finder/viewmodel/component/IFinderDescPanelItem", "showWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
