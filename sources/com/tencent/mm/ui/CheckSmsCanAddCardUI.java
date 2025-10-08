package com.tencent.mm.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.ui.SimpleLoginUI;
import wq4.oz;
import wq4.pz;

/* loaded from: classes6.dex */
public class CheckSmsCanAddCardUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public String f185033e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f185034f;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bmq;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean z16;
        super.onCreate(bundle);
        hideTitleView();
        if (!nt0.n8.h() || rg0.m.s()) {
            MMWizardActivity.P6(this, new Intent(this, (Class<?>) SimpleLoginUI.class), getIntent());
            finish();
            return;
        }
        Uri data = getIntent().getData();
        if (data != null) {
            String host = data.getHost();
            if (com.tencent.mm.sdk.platformtools.x8.K0(host) || !host.equals("cardpackage")) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CheckSmsCanAddCardUI", "err host, host = %s", host);
            } else {
                String queryParameter = data.getQueryParameter("encrystr");
                this.f185033e = queryParameter;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckSmsCanAddCardUI", "encryptCardInfo = %s", queryParameter);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f185033e)) {
                    z16 = true;
                }
            }
            z16 = false;
        } else {
            z16 = false;
        }
        if (!z16) {
            co.a.makeText(this, getString(R.string.f49171k62), 1).show();
            LauncherUI.d7(this);
            finish();
            return;
        }
        nt0.n8.e().a(1038, this);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new oz();
        lVar.f66575b = new pz();
        lVar.f66577d = 1038;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/api/checksmscanaddcard";
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f185034f = oVarA;
        oz ozVar = (oz) oVarA.f66620a.f66594a;
        String str = this.f185033e;
        ozVar.f406905d = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckSmsCanAddCardUI", "encry value is %s", str);
        com.tencent.mm.modelbase.o oVar = this.f185034f;
        com.tencent.mm.modelbase.c3.d(oVar, null, false);
        this.f185034f = oVar;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        nt0.n8.e().s(1038, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws ClassNotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckSmsCanAddCardUI", "onSceneEnd errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0) {
            co.a.makeText(this, getString(R.string.f49171k62), 1).show();
            LauncherUI.d7(this);
            finish();
            return;
        }
        pz pzVar = (pz) this.f185034f.f66621b.f66604a;
        String str2 = pzVar.f407798d;
        String str3 = pzVar.f407799e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CheckSmsCanAddCardUI", "onSceneEnd cardid:%s extMsg:%s", str2, str3);
        Intent intent = new Intent();
        intent.putExtra("key_card_id", str2);
        intent.putExtra("key_card_ext", str3);
        intent.putExtra("key_from_scene", 8);
        intent.putExtra("key_is_sms_add_card", true);
        oq4.l.k(this, "card", ".ui.CardDetailUI", intent, false);
        finish();
    }
}
