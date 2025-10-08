package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class ya implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f99303d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f99304e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99305f;

    public ya(od odVar, BaseFinderFeed baseFinderFeed, c75.s0 s0Var) {
        this.f99303d = odVar;
        this.f99304e = baseFinderFeed;
        this.f99305f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshDescContent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BaseFinderFeed baseFinderFeed = this.f99304e;
        od odVar = this.f99303d;
        if (odVar.B(baseFinderFeed)) {
            od odVar2 = this.f99303d;
            od.x0(odVar2, this.f99305f, this.f99304e, false, 0L, null, 0, 4, odVar2.c0(), 0L, odVar.L(this.f99305f), 1, 312, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshDescContent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
