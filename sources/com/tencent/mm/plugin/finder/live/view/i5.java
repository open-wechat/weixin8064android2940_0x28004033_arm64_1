package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class i5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m5 f110016d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vi0.w0 f110017e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCameraOptMakeupView f110018f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f110019g;

    public i5(m5 m5Var, vi0.w0 w0Var, FinderLiveCameraOptMakeupView finderLiveCameraOptMakeupView, int i16) {
        this.f110016d = m5Var;
        this.f110017e = w0Var;
        this.f110018f = finderLiveCameraOptMakeupView;
        this.f110019g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        di5.l onMakeupSuitChanged;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupView$MakeupAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f110016d.f110123m;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupView$MakeupAdapter$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupView$MakeupAdapter$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        vi0.d.f381963a.d(vi0.b.f381951f, this.f110017e.f382105e);
        FinderLiveCameraOptMakeupView finderLiveCameraOptMakeupView = this.f110018f;
        finderLiveCameraOptMakeupView.setSelectedMakeup((vi0.w0) ph5.n0.Y(finderLiveCameraOptMakeupView.getEffectItems(), this.f110019g));
        vi0.w0 w0Var = finderLiveCameraOptMakeupView.selectedMakeup;
        if (w0Var != null && (onMakeupSuitChanged = finderLiveCameraOptMakeupView.getOnMakeupSuitChanged()) != null) {
            onMakeupSuitChanged.invoke(w0Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupView$MakeupAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
