package com.tencent.mm.plugin.account.ui;

/* loaded from: classes7.dex */
public class g2 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ rz0.g1 f69547d;

    public g2(InviteMMFBFriendsUI inviteMMFBFriendsUI, rz0.g1 g1Var) {
        this.f69547d = g1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        rg0.j1.u().d().w(65829, 1);
        rg0.j1.d().g(this.f69547d);
        return false;
    }
}
