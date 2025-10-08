package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.Map;
import kotlin.Metadata;
import wq4.hs6;
import wq4.mz4;
import wq4.nh5;
import wq4.nz4;

@tw4.a(7)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/account/ui/PreCheckAffiliateAccountUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-account_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class PreCheckAffiliateAccountUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public int f69238e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f69239f;

    /* renamed from: g, reason: collision with root package name */
    public String f69240g;

    /* renamed from: h, reason: collision with root package name */
    public final String f69241h = System.currentTimeMillis() + "";

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws ClassNotFoundException {
        Bundle bundleExtra;
        super.onActivityResult(i16, i17, intent);
        switch (i16) {
            case 702:
                if (intent != null) {
                    Bundle bundleExtra2 = intent.getBundleExtra("result_data");
                    kotlin.jvm.internal.o.d(bundleExtra2);
                    Map map = (Map) bundleExtra2.getSerializable("next_params");
                    if (map != null) {
                        this.f69240g = (String) map.get("ticket");
                    }
                    if (this.f69240g != null) {
                        String string = getString(R.string.gbc, com.tencent.mm.sdk.platformtools.k2.d(), cv0.b.c("CN"), "reg", 1, 0);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                        c01.b.c(this, string, 703, false);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23530, this.f69241h, vn.w0.k(), 0, 1, 1002, 0, null, Integer.valueOf(this.f69238e));
                    } else {
                        setResult(0, intent);
                        finish();
                    }
                } else {
                    setResult(0, intent);
                    finish();
                }
                com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f69239f;
                if (r3Var != null) {
                    r3Var.dismiss();
                    break;
                }
                break;
            case 703:
                if (intent == null || (bundleExtra = intent.getBundleExtra("result_data")) == null || !kotlin.jvm.internal.o.b(bundleExtra.getString("go_next", ""), "agree_privacy")) {
                    setResult(0, intent);
                    finish();
                } else {
                    Intent intent2 = new Intent(this, (Class<?>) RegAffiliateAccountUI.class);
                    intent2.putExtra("RegTicket", this.f69240g);
                    intent2.putExtra("sessionID", this.f69241h);
                    intent2.putExtra("RegScene", this.f69238e);
                    startActivityForResult(intent2, 704);
                }
                com.tencent.mm.ui.widget.dialog.r3 r3Var2 = this.f69239f;
                if (r3Var2 != null) {
                    r3Var2.dismiss();
                    break;
                }
                break;
            case 704:
                com.tencent.mm.ui.widget.dialog.r3 r3Var3 = this.f69239f;
                if (r3Var3 != null) {
                    r3Var3.dismiss();
                }
                setResult(i17, intent);
                finish();
                break;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        this.f69239f = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.f46576zq), true, true, null);
        this.f69238e = getIntent().getIntExtra("RegScene", 0);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 5298;
        lVar.f66576c = "/cgi-bin/micromsg-bin/precheckaffiliatedacct";
        mz4 mz4Var = new mz4();
        mz4Var.f405279e = this.f69241h;
        xc3.r rVar = xc3.r.INSTANCE;
        byte[] bArrL = rVar.l();
        hs6 hs6Var = new hs6();
        nh5 nh5Var = new nh5();
        nh5Var.d(bArrL);
        hs6Var.f401007f = nh5Var;
        nh5 nh5Var2 = new nh5();
        nh5Var2.d(rVar.J8());
        hs6Var.f401011m = nh5Var2;
        nh5 nh5Var3 = new nh5();
        nh5Var3.d(hs6Var.toByteArray());
        mz4Var.f405278d = nh5Var3;
        mz4Var.f405280f = this.f69238e;
        lVar.f66574a = mz4Var;
        lVar.f66575b = new nz4();
        com.tencent.mm.modelbase.c3.d(lVar.a(), new kd(this), false);
    }
}
