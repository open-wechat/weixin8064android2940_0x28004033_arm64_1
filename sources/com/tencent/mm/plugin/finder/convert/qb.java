package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.FinderCountDownTextView;
import java.util.ArrayList;
import wq4.xe2;

/* loaded from: classes2.dex */
public final class qb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f98630d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98631e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f98632f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderCountDownTextView f98633g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ od f98634h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ xe2 f98635i;

    public qb(boolean z16, c75.s0 s0Var, BaseFinderFeed baseFinderFeed, FinderCountDownTextView finderCountDownTextView, od odVar, xe2 xe2Var) {
        this.f98630d = z16;
        this.f98631e = s0Var;
        this.f98632f = baseFinderFeed;
        this.f98633g = finderCountDownTextView;
        this.f98634h = odVar;
        this.f98635i = xe2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshNativeDramaCover$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = this.f98630d;
        c75.s0 s0Var = this.f98631e;
        if (z16) {
            Context context = s0Var.f20431e;
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = context.getString(R.string.f7n);
            b4Var.c();
            ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshNativeDramaCover$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        StringBuilder sb6 = new StringBuilder("enterPromote click ");
        BaseFinderFeed baseFinderFeed = this.f98632f;
        sb6.append(baseFinderFeed.getItemId());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", sb6.toString(), null);
        baseFinderFeed.k1(true);
        FinderCountDownTextView finderCountDownTextView = this.f98633g;
        if (finderCountDownTextView != null) {
            finderCountDownTextView.a();
        }
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        od.q(this.f98634h, context2, this.f98635i, baseFinderFeed);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshNativeDramaCover$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
