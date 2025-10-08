package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import pp2.qa;

/* loaded from: classes2.dex */
public final class s1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f114986d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114987e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u1 f114988f;

    public s1(BaseFinderFeed baseFinderFeed, c75.s0 s0Var, u1 u1Var) {
        this.f114986d = baseFinderFeed;
        this.f114987e = s0Var;
        this.f114988f = u1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/LiveReplayConvert$bindUserInfo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qa qaVar = (qa) bv4.n0.c(qa.class);
        c75.s0 s0Var = this.f114987e;
        long adapterPosition = s0Var.getAdapterPosition();
        BaseFinderFeed baseFinderFeed = this.f114986d;
        ((yc2.h0) qaVar).sb(baseFinderFeed, adapterPosition, "94");
        kotlin.jvm.internal.o.f(s0Var.f20431e, "getContext(...)");
        this.f114988f.f115021i.invoke(baseFinderFeed.getFeedObject(), baseFinderFeed.getFeedObject().getUserName());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/LiveReplayConvert$bindUserInfo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
