package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class kc0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ uc0 f107161d;

    /* renamed from: e */
    public final /* synthetic */ View f107162e;

    public kc0(uc0 uc0Var, View view) {
        this.f107161d = uc0Var;
        this.f107162e = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorAfterPlugin$showSidebarMask$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        uc0 uc0Var = this.f107161d;
        Context context = uc0Var.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        bd2.q qVar = ((bd2.v) zVar.a((AppCompatActivity) context).a(bd2.v.class)).f14522f;
        if (qVar != null) {
            bd2.q.e(qVar, 0L, null, 3, null);
        }
        Context context2 = uc0Var.f3734d.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((bd2.v) zVar2.a((AppCompatActivity) context2).a(bd2.v.class)).f14525i.f14517h = 3;
        View view2 = this.f107162e;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorAfterPlugin$showSidebarMask$1$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorAfterPlugin$showSidebarMask$1$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorAfterPlugin$showSidebarMask$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
