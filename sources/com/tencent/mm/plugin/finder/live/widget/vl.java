package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class vl implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wl f113454d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tb2.e f113455e;

    public vl(wl wlVar, tb2.e eVar) {
        this.f113454d = wlVar;
        this.f113455e = eVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        ah0.v.V(new ul(this.f113454d, this.f113455e));
        return true;
    }
}
