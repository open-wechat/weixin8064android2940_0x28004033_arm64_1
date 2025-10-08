package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class gd implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hd f126451d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f126452e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f126453f;

    public gd(hd hdVar, BaseFinderFeed baseFinderFeed, di5.a aVar) {
        this.f126451d = hdVar;
        this.f126452e = baseFinderFeed;
        this.f126453f = aVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        long itemId = this.f126452e.getItemId();
        hd hdVar = this.f126451d;
        hdVar.P3(itemId).removeObservers(hdVar.getActivity());
        this.f126453f.invoke();
    }
}
