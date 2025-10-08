package com.tencent.mm.plugin.finder.live.plugin;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class t50 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w50 f108381d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f108382e;

    public t50(w50 w50Var, kotlin.jvm.internal.f0 f0Var) {
        this.f108381d = w50Var;
        this.f108382e = f0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        RecyclerView recyclerView = this.f108381d.f108810w;
        kotlin.jvm.internal.f0 f0Var = this.f108382e;
        int i16 = f0Var.f292775d + 1;
        f0Var.f292775d = i16;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRandomMatchLinkMicStatePlugin$startMatch$1", "onTimerExpired", "()Z", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRandomMatchLinkMicStatePlugin$startMatch$1", "onTimerExpired", "()Z", "Undefined", "smoothScrollToPosition", "(I)V");
        return true;
    }
}
