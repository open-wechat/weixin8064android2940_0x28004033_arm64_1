package com.tencent.mm.plugin.wallet_index.ui;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.v9;

/* loaded from: classes.dex */
public class q implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final Intent f171156d = new Intent();

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f171157e;

    public q(r rVar) {
        this.f171157e = rVar;
    }

    public final void a(int i16, Intent intent) {
        m2.j("MicroMsg.WalletBrandUI", "KindaBrand.kindaEndWithResult resultCode: %d, data: %s", Integer.valueOf(i16), intent.toString());
        WalletBrandUI walletBrandUI = this.f171157e.f171158a;
        walletBrandUI.f171057t = i16;
        walletBrandUI.f171058u = intent;
        walletBrandUI.setResult(i16, intent);
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 != this.f171157e.f171158a.f171050m) {
            return;
        }
        if (intent == null) {
            Throwable th6 = new Throwable("KindaBrand Intent data null!");
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.WalletBrandUI", c4.c(th6), null);
            return;
        }
        if (i17 != -1) {
            a(i17, intent);
            return;
        }
        if (!intent.hasExtra("key_jsapi_close_page_after_pay")) {
            this.f171156d.putExtras(intent);
            a(i17, this.f171156d);
            return;
        }
        int intExtra = intent.getIntExtra("key_jsapi_close_page_after_pay", 0);
        m2.j("MicroMsg.WalletBrandUI", "KindaBrand.mmOnActivityResult resultCode:%s ClosePage:%s src requestCode:%s", Integer.valueOf(i17), Integer.valueOf(intExtra), Integer.valueOf(this.f171157e.f171158a.getIntent().getIntExtra("requestCode", -1)));
        this.f171156d.putExtra("key_jsapi_close_page_after_pay", intExtra);
        this.f171157e.f171158a.setResult(i17, this.f171156d);
        if (intExtra == 1 && this.f171157e.f171158a.getIntent().getIntExtra("requestCode", -1) == 214) {
            m2.j("MicroMsg.WalletBrandUI", "store pay need close:%b, url:%s", Boolean.valueOf(r4.G().A("key_jsapi_pay_need_close", this.f171157e.f171158a.f171049i.P)), this.f171157e.f171158a.f171049i.P);
            ((rd5.t0) rd5.t0.f344539d).j(new p(this), 1000L);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(24610, "7", "1", "1", "");
        }
    }
}
