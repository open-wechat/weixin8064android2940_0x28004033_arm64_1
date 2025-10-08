package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import pp2.qa;

/* loaded from: classes2.dex */
public final class k2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f114840d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114841e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q2 f114842f;

    public k2(BaseFinderFeed baseFinderFeed, c75.s0 s0Var, q2 q2Var) {
        this.f114840d = baseFinderFeed;
        this.f114841e = s0Var;
        this.f114842f = q2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/LivingConvert$bindUserInfo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qa qaVar = (qa) bv4.n0.c(qa.class);
        c75.s0 s0Var = this.f114841e;
        long adapterPosition = s0Var.getAdapterPosition();
        BaseFinderFeed baseFinderFeed = this.f114840d;
        ((yc2.h0) qaVar).sb(baseFinderFeed, adapterPosition, "94");
        kotlin.jvm.internal.o.f(s0Var.f20431e, "getContext(...)");
        this.f114842f.f114956i.invoke(baseFinderFeed.getFeedObject(), baseFinderFeed.getFeedObject().getUserName());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/LivingConvert$bindUserInfo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
