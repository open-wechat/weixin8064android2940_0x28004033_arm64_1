package com.tencent.mm.plugin.account.ui;

import android.os.Bundle;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class f8 extends vz0.j0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFBFriendUI f69526d;

    public f8(MMFBFriendUI mMFBFriendUI) {
        this.f69526d = mMFBFriendUI;
    }

    @Override // vz0.j0, vz0.h0
    public void a(int i16, String str) {
        super.a(i16, str);
        if (i16 == 3) {
            int i17 = MMFBFriendUI.f69150p;
            MMFBFriendUI mMFBFriendUI = this.f69526d;
            mMFBFriendUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FacebookFriendUI", "dealWithRefreshTokenFail", null);
            tw4.e1.t(mMFBFriendUI, mMFBFriendUI.getString(R.string.c8h), mMFBFriendUI.getString(R.string.f46545yv), new a8(mMFBFriendUI), null);
        }
    }

    @Override // vz0.j0, vz0.h0
    public void b(Bundle bundle) {
        super.b(bundle);
    }
}
