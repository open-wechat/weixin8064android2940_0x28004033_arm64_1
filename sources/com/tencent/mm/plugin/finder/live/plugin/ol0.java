package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ol0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f107742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ul0 f107743e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f107744f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f107745g;

    public ol0(View view, ul0 ul0Var, View view2, i iVar) {
        this.f107742d = view;
        this.f107743e = ul0Var;
        this.f107744f = view2;
        this.f107745g = iVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() throws Resources.NotFoundException {
        View view = this.f107742d;
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        View viewFindViewById = view.findViewById(R.id.t_a);
        View viewFindViewById2 = view.findViewById(R.id.hhb);
        ul0 ul0Var = this.f107743e;
        View view2 = this.f107744f;
        Rect rectM = ul0Var.m(view2);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/IFinderLivePromoteItem$runShopBubbleAnimateV2$2$1", "onGlobalLayout", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/plugin/IFinderLivePromoteItem$runShopBubbleAnimateV2$2$1", "onGlobalLayout", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view3 = this.f107744f;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/IFinderLivePromoteItem$runShopBubbleAnimateV2$2$1", "onGlobalLayout", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/IFinderLivePromoteItem$runShopBubbleAnimateV2$2$1", "onGlobalLayout", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setPivotX(0.0f);
        view2.setPivotY(0.0f);
        i iVar = this.f107745g;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        ld2.u.n(iVar, kotlinx.coroutines.internal.b0.f293133a, null, new nl0(this.f107743e, this.f107744f, rectM, viewFindViewById, viewFindViewById2, null), 2, null);
    }
}
