package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class bm implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ cm f125876d;

    /* renamed from: e */
    public final /* synthetic */ LinearLayoutManager f125877e;

    /* renamed from: f */
    public final /* synthetic */ int f125878f;

    /* renamed from: g */
    public final /* synthetic */ int f125879g;

    public bm(cm cmVar, LinearLayoutManager linearLayoutManager, int i16, int i17) {
        this.f125876d = cmVar;
        this.f125877e = linearLayoutManager;
        this.f125878f = i16;
        this.f125879g = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cm cmVar = this.f125876d;
        if (!cmVar.f126005u) {
            LinearLayoutManager linearLayoutManager = this.f125877e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(this.f125879g));
            arrayList.add(Integer.valueOf(this.f125878f));
            Collections.reverse(arrayList);
            ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalCollectionUIC$scrollToPosition$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalCollectionUIC$scrollToPosition$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
        cmVar.f126005u = true;
    }
}
