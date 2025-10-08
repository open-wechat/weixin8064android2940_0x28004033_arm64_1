package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import pp2.qa;

/* loaded from: classes2.dex */
public final class m4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f114875d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114876e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p4 f114877f;

    public m4(BaseFinderFeed baseFinderFeed, c75.s0 s0Var, p4 p4Var) {
        this.f114875d = baseFinderFeed;
        this.f114876e = s0Var;
        this.f114877f = p4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/RelatedLivingConvert$bindUserInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qa qaVar = (qa) bv4.n0.c(qa.class);
        c75.s0 s0Var = this.f114876e;
        long adapterPosition = s0Var.getAdapterPosition();
        BaseFinderFeed baseFinderFeed = this.f114875d;
        ((yc2.h0) qaVar).sb(baseFinderFeed, adapterPosition, "94");
        kotlin.jvm.internal.o.f(s0Var.f20431e, "getContext(...)");
        this.f114877f.f114943i.invoke(baseFinderFeed.getFeedObject(), baseFinderFeed.getFeedObject().getUserName());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/RelatedLivingConvert$bindUserInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
