package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class bb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97438e;

    public bb(c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        this.f97437d = s0Var;
        this.f97438e = baseFinderFeed;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshFinderLivingStatusView$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f97437d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        BaseFinderFeed baseFinderFeed = this.f97438e;
        b32.s1 contact = baseFinderFeed.getContact();
        com.tencent.mm.plugin.finder.view.tp tpVar = new com.tencent.mm.plugin.finder.view.tp(context, contact != null ? contact.O0() : null, s0Var.getAdapterPosition(), baseFinderFeed.getFeedObject().isLiveFeed(), baseFinderFeed.getFeedObject().getId());
        FinderObject feedObject = baseFinderFeed.getFeedObject().getFeedObject();
        sf2.f2 f2Var = sf2.f2.f355343e;
        tpVar.c(true, false, feedObject, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshFinderLivingStatusView$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
