package com.tencent.mm.plugin.account.ui;

/* loaded from: classes7.dex */
public class c2 implements com.tencent.mm.ui.tools.j7 {

    /* renamed from: d */
    public final /* synthetic */ InviteMMFBFriendsUI f69449d;

    public c2(InviteMMFBFriendsUI inviteMMFBFriendsUI) {
        this.f69449d = inviteMMFBFriendsUI;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String str) {
        com.tencent.mm.sdk.platformtools.x8.n(str);
        InviteMMFBFriendsUI inviteMMFBFriendsUI = this.f69449d;
        inviteMMFBFriendsUI.f69045i = str;
        p2 p2Var = inviteMMFBFriendsUI.f69042f;
        if (p2Var != null) {
            String strTrim = inviteMMFBFriendsUI.f69045i.trim();
            com.tencent.mm.sdk.platformtools.x8.n(strTrim);
            p2Var.f69753o = strTrim;
            p2Var.c();
            p2Var.q();
        }
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void T2() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        return false;
    }
}
