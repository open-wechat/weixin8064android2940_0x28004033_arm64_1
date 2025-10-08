package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class c9 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e9 f106204d;

    public c9(e9 e9Var) {
        this.f106204d = e9Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        ah0.v.V(new b9(this.f106204d));
        return true;
    }
}
