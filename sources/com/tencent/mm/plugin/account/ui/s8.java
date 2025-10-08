package com.tencent.mm.plugin.account.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.ui.MMFBLoginUI;

/* loaded from: classes13.dex */
public final class s8 implements com.tencent.mm.ui.mmfb.sdk.k {

    /* renamed from: a */
    public final /* synthetic */ MMFBLoginUI f69816a;

    public s8(MMFBLoginUI mMFBLoginUI, MMFBLoginUI.AnonymousClass1 anonymousClass1) {
        this.f69816a = mMFBLoginUI;
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void b(Bundle bundle) {
        MMFBLoginUI mMFBLoginUI = this.f69816a;
        mMFBLoginUI.f69161f = mMFBLoginUI.f69160e.f196073a;
        if (mMFBLoginUI.isFinishing()) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(mMFBLoginUI, mMFBLoginUI.getString(R.string.yv), mMFBLoginUI.getString(R.string.gic), true, true, null);
        mMFBLoginUI.f69162g = r3VarP;
        r3VarP.setOnCancelListener(mMFBLoginUI.f69163h);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FacebookLoginUI", "dkwt Ready to Facebook auth user[%s] token[%d][%s]", "facebook@wechat_auth", Integer.valueOf(mMFBLoginUI.f69161f.length()), mMFBLoginUI.f69161f.substring(0, 4));
        mMFBLoginUI.f69164i = new com.tencent.mm.modelsimple.v0("facebook@wechat_auth", mMFBLoginUI.f69161f, 0, "", "", "", 0, "", true, false);
        rg0.j1.d().g(mMFBLoginUI.f69164i);
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void c(com.tencent.mm.ui.mmfb.sdk.h hVar) {
        hVar.getMessage();
        String message = hVar.getMessage();
        MMFBLoginUI mMFBLoginUI = this.f69816a;
        tw4.e1.r(mMFBLoginUI, message, mMFBLoginUI.getString(R.string.c88));
        MMFBLoginUI.M6(mMFBLoginUI, false);
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(mMFBLoginUI.getClass().getName());
        sb6.append(",L14,");
        rg0.j1.b();
        sb6.append(rg0.m.f("L14"));
        sb6.append(",2");
        l01.a.b(10645, sb6.toString());
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(582L, 8L, 1L, false);
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void d(com.tencent.mm.ui.mmfb.sdk.n nVar) {
        nVar.getMessage();
        String message = nVar.getMessage();
        MMFBLoginUI mMFBLoginUI = this.f69816a;
        tw4.e1.r(mMFBLoginUI, message, mMFBLoginUI.getString(R.string.c88));
        MMFBLoginUI.M6(mMFBLoginUI, false);
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(mMFBLoginUI.getClass().getName());
        sb6.append(",L14,");
        rg0.j1.b();
        sb6.append(rg0.m.f("L14"));
        sb6.append(",2");
        l01.a.b(10645, sb6.toString());
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(582L, 7L, 1L, false);
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void onCancel() {
        MMFBLoginUI mMFBLoginUI = this.f69816a;
        MMFBLoginUI.M6(mMFBLoginUI, false);
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(mMFBLoginUI.getClass().getName());
        sb6.append(",L14,");
        rg0.j1.b();
        sb6.append(rg0.m.f("L14"));
        sb6.append(",2");
        l01.a.b(10645, sb6.toString());
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(582L, 9L, 1L, false);
    }
}
