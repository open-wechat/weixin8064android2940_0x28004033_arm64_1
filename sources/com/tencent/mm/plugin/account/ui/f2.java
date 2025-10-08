package com.tencent.mm.plugin.account.ui;

import android.os.Bundle;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class f2 extends vz0.j0 {

    /* renamed from: d */
    public final /* synthetic */ InviteMMFBFriendsUI f69521d;

    public f2(InviteMMFBFriendsUI inviteMMFBFriendsUI) {
        this.f69521d = inviteMMFBFriendsUI;
    }

    @Override // vz0.j0, vz0.h0
    public void a(int i16, String str) {
        super.a(i16, str);
        if (i16 == 3) {
            int i17 = InviteMMFBFriendsUI.f69040n;
            InviteMMFBFriendsUI inviteMMFBFriendsUI = this.f69521d;
            inviteMMFBFriendsUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.InviteFacebookFriendsUI", "dealWithRefreshTokenFail", null);
            tw4.e1.t(inviteMMFBFriendsUI, inviteMMFBFriendsUI.getString(R.string.c8h), inviteMMFBFriendsUI.getString(R.string.yv), new b2(inviteMMFBFriendsUI), null);
        }
    }

    @Override // vz0.j0, vz0.h0
    public void b(Bundle bundle) {
        super.b(bundle);
    }
}
