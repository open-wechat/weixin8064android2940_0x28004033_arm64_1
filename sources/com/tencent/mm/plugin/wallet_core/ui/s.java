package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class s implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f170572d;

    public s(l lVar) {
        this.f170572d = lVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "click bottomsheet ", null);
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WX_PAY_HK_PLUGIN_DISABLE_URL_STRING_SYNC, null);
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        l lVar = this.f170572d;
        if (zK0) {
            Context context = lVar.f170351d;
            tw4.e1.x(context, context.getString(R.string.l0g), "", context.getString(R.string.ke6), new w(lVar));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "jump to h5:%s ", str);
            com.tencent.mm.wallet_core.ui.r1.Z(lVar.f170351d, str, false, 4);
        }
    }
}
