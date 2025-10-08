package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class g2 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SDKOAuthUI f174690d;

    public g2(SDKOAuthUI sDKOAuthUI) {
        this.f174690d = sDKOAuthUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SDKOAuthUI sDKOAuthUI = this.f174690d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "doDelAvatar appid: %s", sDKOAuthUI.f173663e);
        sDKOAuthUI.N6();
        sDKOAuthUI.f173668m = tw4.e1.P(sDKOAuthUI, null, sDKOAuthUI.getString(R.string.f46576zq), true, true, new f2(sDKOAuthUI));
        p90.j jVar = (p90.j) bv4.n0.c(p90.j.class);
        int i17 = sDKOAuthUI.f173669n.getItem(sDKOAuthUI.f173665g).f412615d;
        ((o90.e) jVar).getClass();
        rg0.j1.d().g(new com.tencent.mm.modelsimple.c0(i17));
    }
}
