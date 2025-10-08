package com.tencent.mm.plugin.account.ui;

/* loaded from: classes7.dex */
public class g8 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rz0.g1 f69554d;

    public g8(MMFBFriendUI mMFBFriendUI, rz0.g1 g1Var) {
        this.f69554d = g1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        rg0.j1.u().d().w(65829, 1);
        rg0.j1.d().g(this.f69554d);
        return false;
    }
}
