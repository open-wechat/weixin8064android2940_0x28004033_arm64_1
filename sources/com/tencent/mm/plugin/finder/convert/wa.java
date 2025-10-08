package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class wa implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f99168d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99169e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f99170f;

    public wa(od odVar, c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        this.f99168d = odVar;
        this.f99169e = s0Var;
        this.f99170f = baseFinderFeed;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshCommentLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f99168d.D1(this.f99169e, this.f99170f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshCommentLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
