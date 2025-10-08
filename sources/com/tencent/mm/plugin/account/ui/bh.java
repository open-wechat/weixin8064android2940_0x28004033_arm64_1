package com.tencent.mm.plugin.account.ui;

import android.os.Bundle;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class bh extends vz0.j0 {

    /* renamed from: d */
    public final /* synthetic */ ShareToFacebookRedirectUI f69442d;

    public bh(ShareToFacebookRedirectUI shareToFacebookRedirectUI) {
        this.f69442d = shareToFacebookRedirectUI;
    }

    @Override // vz0.j0, vz0.h0
    public void a(int i16, String str) {
        int i17 = ShareToFacebookRedirectUI.f69344n;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareToFacebookRedirectUI", "refresh token error. errType:%d, errMsg:%s", Integer.valueOf(i16), str);
        super.a(i16, str);
        if (i16 == 3) {
            ShareToFacebookRedirectUI shareToFacebookRedirectUI = this.f69442d;
            shareToFacebookRedirectUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareToFacebookRedirectUI", "dealWithRefreshTokenFail", null);
            String string = shareToFacebookRedirectUI.getContext().getString(R.string.yv);
            tw4.e1.t(shareToFacebookRedirectUI.getContext(), shareToFacebookRedirectUI.getContext().getString(R.string.c8h), string, new eh(shareToFacebookRedirectUI), null);
        }
    }

    @Override // vz0.j0, vz0.h0
    public void b(Bundle bundle) {
        super.b(bundle);
    }
}
