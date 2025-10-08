package com.tencent.mm.plugin.account.ui;

/* loaded from: classes7.dex */
public class b8 implements com.tencent.mm.ui.tools.j7 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFBFriendUI f69432d;

    public b8(MMFBFriendUI mMFBFriendUI) {
        this.f69432d = mMFBFriendUI;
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
        MMFBFriendUI mMFBFriendUI = this.f69432d;
        mMFBFriendUI.f69157n = str;
        x7 x7Var = mMFBFriendUI.f69152f;
        if (x7Var != null) {
            String strTrim = mMFBFriendUI.f69157n.trim();
            com.tencent.mm.sdk.platformtools.x8.n(strTrim);
            x7Var.f69947p = strTrim;
            x7Var.c();
            x7Var.q();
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
