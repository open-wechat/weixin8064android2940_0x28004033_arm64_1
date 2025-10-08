package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.MenuItem;
import com.tencent.mm.autogen.mmdata.rpt.WCPaySaftyClickReportStruct;
import tw4.t4;

/* loaded from: classes4.dex */
public class y implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.wallet_core.model.o1 f169102d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f169103e;

    public y(z zVar, com.tencent.mm.wallet_core.model.o1 o1Var) {
        this.f169103e = zVar;
        this.f169102d = o1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        com.tencent.mm.wallet_core.model.o1 o1Var = this.f169102d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletDigitalCertUI", "del crt %s", o1Var.f200603c);
        this.f169103e.f169110d.doSceneProgress(new com.tencent.mm.wallet_core.model.r0(o1Var.f200603c));
        WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct = new WCPaySaftyClickReportStruct();
        wCPaySaftyClickReportStruct.f59182d = 2L;
        wCPaySaftyClickReportStruct.f59183e = 1L;
        wCPaySaftyClickReportStruct.k();
    }
}
