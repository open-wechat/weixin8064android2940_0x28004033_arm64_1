package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class u8 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w8 f108502d;

    public u8(w8 w8Var) {
        this.f108502d = w8Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        ah0.v.V(new t8(this.f108502d));
        return true;
    }
}
