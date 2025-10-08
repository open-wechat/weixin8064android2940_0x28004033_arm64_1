package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class mi implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ri f98342d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f98343e;

    /* renamed from: f */
    public final /* synthetic */ BaseFinderFeed f98344f;

    public mi(ri riVar, c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        this.f98342d = riVar;
        this.f98343e = s0Var;
        this.f98344f = baseFinderFeed;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f98343e;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        BaseFinderFeed baseFinderFeed = this.f98344f;
        this.f98342d.p(s0Var, context, baseFinderFeed, baseFinderFeed.getFeedObject().getUserName());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedRoundCornerConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
