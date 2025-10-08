package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;

/* loaded from: classes.dex */
public final class ck implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f106244d;

    public ck(rk rkVar) {
        this.f106244d = rkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LiveMutableData liveMutableData = ((zd2.k2) this.f106244d.P0(zd2.k2.class)).f443871n;
        if (liveMutableData != null) {
            liveMutableData.postValue(Boolean.TRUE);
        }
    }
}
