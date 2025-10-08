package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.ring_author_clickStruct;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class kq implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f101351d;

    public kq(String str) {
        this.f101351d = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderRingtoneTimelineContract$Presenter$bindRingtoneTimelineUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q80.v0 v0Var = (q80.v0) bv4.n0.c(q80.v0.class);
        String feedId = this.f101351d;
        kotlin.jvm.internal.o.f(feedId, "$feedId");
        ((p80.o0) v0Var).getClass();
        ring_author_clickStruct ring_author_clickstruct = new ring_author_clickStruct();
        ring_author_clickstruct.f60238d = ring_author_clickstruct.b("feedid", feedId, true);
        ring_author_clickstruct.f60239e = 2L;
        ring_author_clickstruct.k();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderRingtoneTimelineContract$Presenter$bindRingtoneTimelineUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
