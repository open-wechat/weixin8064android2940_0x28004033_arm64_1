package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.view.FinderLiveOverScrollRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class uf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f108536d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vf f108537e;

    public uf(List list, vf vfVar) {
        this.f108536d = list;
        this.f108537e = vfVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        List list = this.f108536d;
        vf vfVar = this.f108537e;
        synchronized (list) {
            if (kotlin.jvm.internal.o.b(((zd2.v0) vfVar.P0(zd2.v0.class)).f444235v3, Boolean.FALSE)) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (ph5.z.D((int[]) ((oh5.n) vfVar.X).getValue(), ((qb2.fd) obj).getType())) {
                        arrayList2.add(obj);
                    }
                }
                arrayList.addAll(arrayList2);
            } else {
                arrayList.addAll(list);
            }
        }
        this.f108537e.N1(arrayList, true);
        vf vfVar2 = this.f108537e;
        vfVar2.K = ((zd2.t4) vfVar2.P0(zd2.t4.class)).f444095s;
        boolean z16 = ((zd2.t4) this.f108537e.P0(zd2.t4.class)).f444094r;
        int itemCount = ((zd2.t4) this.f108537e.P0(zd2.t4.class)).f444093q;
        long j16 = ((zd2.v0) this.f108537e.P0(zd2.v0.class)).Q1 - this.f108537e.K;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "[updateMessagesOnViewAttach] readCount:" + this.f108537e.K + ", unreadCount" + j16 + ",reachLast" + z16 + ", position" + itemCount, null);
        if (this.f108537e.F.getItemCount() > 0) {
            if (z16) {
                this.f108537e.B1().post(new tf(this.f108537e));
                return;
            }
            if (itemCount < 0) {
                itemCount = 0;
            } else if (itemCount >= this.f108537e.F.getItemCount()) {
                itemCount = this.f108537e.F.getItemCount() - 1;
            }
            FinderLiveOverScrollRecyclerView finderLiveOverScrollRecyclerViewB1 = this.f108537e.B1();
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(Integer.valueOf(itemCount));
            Collections.reverse(arrayList3);
            ie0.a.d(finderLiveOverScrollRecyclerViewB1, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin$updateMessagesOnViewAttach$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            finderLiveOverScrollRecyclerViewB1.Z0(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(finderLiveOverScrollRecyclerViewB1, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin$updateMessagesOnViewAttach$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            this.f108537e.K1(j16);
        }
    }
}
