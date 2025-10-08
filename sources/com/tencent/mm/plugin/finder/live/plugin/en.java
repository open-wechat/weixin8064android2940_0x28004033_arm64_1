package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class en implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kn f106552d;

    public en(kn knVar) {
        this.f106552d = knVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        ah0.v.V(new dn(this.f106552d));
        return false;
    }
}
