package com.tencent.mm.plugin.appbrand.appusage;

/* loaded from: classes8.dex */
public final class i implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ l f72054d;

    public i(l lVar) {
        this.f72054d = lVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        this.f72054d.ga(l3.f72097f);
        return false;
    }
}
