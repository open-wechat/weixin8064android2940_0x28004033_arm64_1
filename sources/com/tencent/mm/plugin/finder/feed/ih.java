package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class ih implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kh f101135d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wh f101136e;

    public ih(kh khVar, wh whVar) {
        this.f101135d = khVar;
        this.f101136e = whVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f101135d.f101335o.isEmpty()) {
            wh whVar = this.f101136e;
            ah0.v.V(new vh(whVar.getResources().getString(R.string.nkr), whVar, true, whVar.getResources().getColor(R.color.BW_0_Alpha_0_9)));
        }
    }
}
