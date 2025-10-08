package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class fk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedShareRelativeListLoader f100867d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f100868e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zk f100869f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ dj f100870g;

    public fk(FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader, LinearLayoutManager linearLayoutManager, zk zkVar, dj djVar) {
        this.f100867d = finderFeedShareRelativeListLoader;
        this.f100868e = linearLayoutManager;
        this.f100869f = zkVar;
        this.f100870g = djVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer rawInitPos = this.f100867d.getRawInitPos();
        int iIntValue = rawInitPos != null ? rawInitPos.intValue() : -1;
        if (iIntValue >= 0) {
            LinearLayoutManager linearLayoutManager = this.f100868e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList);
            ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderLongVideoShareContract$onAttach$3$2$1$call$1$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/finder/feed/FinderLongVideoShareContract$onAttach$3$2$1$call$1$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            this.f100869f.f105449u = iIntValue;
            this.f100870g.f(iIntValue);
        }
    }
}
