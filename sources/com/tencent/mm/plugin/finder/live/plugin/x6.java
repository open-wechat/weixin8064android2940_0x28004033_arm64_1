package com.tencent.mm.plugin.finder.live.plugin;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class x6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f108955d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(q7 q7Var) {
        super(1);
        this.f108955d = q7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        RecyclerView recyclerView = this.f108955d.f107934r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iIntValue));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin$7", "invoke", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin$7", "invoke", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
        return oh5.f0.f319900a;
    }
}
