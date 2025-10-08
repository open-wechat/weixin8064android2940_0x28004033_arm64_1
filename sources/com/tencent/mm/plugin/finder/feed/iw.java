package com.tencent.mm.plugin.finder.feed;

import android.graphics.Rect;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class iw implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f101150d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f101151e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f101152f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f101153g;

    public iw(yx yxVar, boolean z16, LinearLayoutManager linearLayoutManager, long j16) {
        this.f101150d = yxVar;
        this.f101151e = z16;
        this.f101152f = linearLayoutManager;
        this.f101153g = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c75.s0 s0Var;
        RecyclerView recyclerView;
        yx yxVar = this.f101150d;
        c75.n0 n0VarC0 = yxVar.C0();
        if (n0VarC0 == null || (s0Var = (c75.s0) c75.n0.V(n0VarC0, yxVar.f105322p0.hashCode(), false, 2, null)) == null) {
            return;
        }
        Rect rect = new Rect();
        if (!s0Var.itemView.getGlobalVisibleRect(rect) || rect.height() <= 0) {
            return;
        }
        boolean z16 = this.f101151e;
        if (z16) {
            or orVar = yxVar.f105318m;
            if (orVar != null && (recyclerView = ((gz) orVar).getRecyclerView()) != null) {
                recyclerView.smoothScrollBy(0, rect.height());
            }
        } else {
            LinearLayoutManager linearLayoutManager = this.f101152f;
            if (linearLayoutManager != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                arrayList.add(1);
                Collections.reverse(arrayList);
                ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter$hideSearchBar$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter$hideSearchBar$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(yxVar.T, "[hideSearchBar] to hide search bar. delay=" + this.f101153g + " isSmooth=" + z16 + " height=" + rect.height(), null);
    }
}
