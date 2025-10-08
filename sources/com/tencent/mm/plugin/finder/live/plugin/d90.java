package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.plugin.finder.live.multistream.MultiStreamRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class d90 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h90 f106349d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d90(h90 h90Var) {
        super(0);
        this.f106349d = h90Var;
    }

    @Override // di5.a
    public Object invoke() {
        MultiStreamRecyclerView multiRecyclerView;
        h90 h90Var = this.f106349d;
        h90Var.f106849r.setAlpha(1.0f);
        fy fyVar = (fy) h90Var.W0(fy.class);
        if (fyVar != null) {
            multiRecyclerView = fyVar.v1().f220430b;
            kotlin.jvm.internal.o.f(multiRecyclerView, "multiRecyclerView");
        } else {
            multiRecyclerView = null;
        }
        if (multiRecyclerView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            MultiStreamRecyclerView multiStreamRecyclerView = multiRecyclerView;
            ie0.a.d(multiStreamRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTXLivePlayerPlugin$startPlay$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            multiRecyclerView.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(multiStreamRecyclerView, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTXLivePlayerPlugin$startPlay$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        return oh5.f0.f319900a;
    }
}
