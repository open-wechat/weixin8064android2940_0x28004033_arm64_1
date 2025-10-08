package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.ui.RegAffiliateAccountUI;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.SummaryBelowPreference;
import java.io.IOException;
import java.util.Map;
import wq4.hs6;
import wq4.mz4;
import wq4.nh5;
import wq4.nz4;

/* loaded from: classes.dex */
public class SettingsSelectCreateAccount extends MMPreference {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f151254e;

    /* renamed from: f, reason: collision with root package name */
    public int f151255f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f151256g = null;

    /* renamed from: h, reason: collision with root package name */
    public String f151257h = null;

    public final void M6() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 5298;
        lVar.f66576c = "/cgi-bin/micromsg-bin/precheckaffiliatedacct";
        mz4 mz4Var = new mz4();
        mz4Var.f405279e = this.f151257h;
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
        mz4Var.f405280f = this.f151255f;
        lVar.f66574a = mz4Var;
        lVar.f66575b = new nz4();
        com.tencent.mm.modelbase.c3.d(lVar.a(), new cl(this), false);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public View getBottomView() {
        LinearLayout linearLayout = (LinearLayout) com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.ckx, (ViewGroup) null);
        linearLayout.findViewById(R.id.mq6).setOnClickListener(new al(this));
        return linearLayout;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getHeaderResourceId() {
        return R.layout.cky;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return this.f151255f == 0 ? R.layout.f45461cm2 : R.layout.f45460cm1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws ClassNotFoundException {
        Bundle bundleExtra;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 702) {
            if (intent != null) {
                Map map = (Map) intent.getBundleExtra("result_data").getSerializable("next_params");
                if (map != null) {
                    this.f151256g = (String) map.get("ticket");
                }
                if (this.f151256g != null) {
                    c01.b.c(this, getString(R.string.gbc, com.tencent.mm.sdk.platformtools.k2.d(), cv0.b.c("CN"), "reg", 1, 0), 703, false);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23530, this.f151257h, vn.w0.k(), 0, 1, 1002, 0, null, Integer.valueOf(this.f151255f));
                }
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f151254e;
            if (r3Var == null || !r3Var.isShowing()) {
                return;
            }
            this.f151254e.dismiss();
            return;
        }
        if (i16 != 703) {
            if (i16 == 704) {
                com.tencent.mm.ui.widget.dialog.r3 r3Var2 = this.f151254e;
                if (r3Var2 != null && r3Var2.isShowing()) {
                    this.f151254e.dismiss();
                }
                setResult(i17, intent);
                finish();
                return;
            }
            return;
        }
        if (intent != null && (bundleExtra = intent.getBundleExtra("result_data")) != null && bundleExtra.getString("go_next", "").equals("agree_privacy")) {
            Intent intent2 = new Intent(this, (Class<?>) RegAffiliateAccountUI.class);
            intent2.putExtra("RegTicket", this.f151256g);
            intent2.putExtra("sessionID", this.f151257h);
            intent2.putExtra("RegScene", this.f151255f);
            startActivityForResult(intent2, 704);
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var3 = this.f151254e;
        if (r3Var3 == null || !r3Var3.isShowing()) {
            return;
        }
        this.f151254e.dismiss();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        this.f151255f = getIntent().getIntExtra("RegScene", 0);
        super.onCreate(bundle);
        setMMTitle("");
        setActionbarColor(getContext().getResources().getColor(R.color.f35332c));
        setBackGroundColorResource(R.color.aaw);
        setBackGroundColorResource(R.color.aaw);
        if (getListView() != null) {
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.f36518cz);
            getListView().setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
            getListView().setBackgroundColor(getResources().getColor(R.color.aaw));
        }
        String str = System.currentTimeMillis() + "";
        this.f151257h = str;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23530, str, vn.w0.k(), 0, 1, 1001, 0, null, Integer.valueOf(this.f151255f));
        setBackBtn(new bl(this));
        ((SummaryBelowPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("register_by_phone")).I = true;
        SummaryBelowPreference summaryBelowPreference = (SummaryBelowPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("register_by_weixin");
        summaryBelowPreference.I = true;
        if (this.f151255f == 0) {
            summaryBelowPreference.P(getString(R.string.ixk, nt0.w1.m()));
        } else {
            summaryBelowPreference.P(getString(R.string.ixj, nt0.w1.m()));
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        if ("register_by_phone".equals(str)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23530, this.f151257h, vn.w0.k(), 0, 2, 1001, 10101, null, Integer.valueOf(this.f151255f));
            setResult(1);
            finish();
        } else if ("register_by_weixin".equals(str)) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[8];
            objArr[0] = this.f151257h;
            objArr[1] = vn.w0.k();
            objArr[2] = 0;
            objArr[3] = 2;
            objArr[4] = 1001;
            objArr[5] = Integer.valueOf(this.f151255f == 0 ? 10102 : 10104);
            objArr[6] = null;
            objArr[7] = Integer.valueOf(this.f151255f);
            g0Var.c(23530, objArr);
            try {
                this.f151254e = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.f46576zq), true, true, null);
                M6();
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SettingsSelectCreateAccount", e16, null, new Object[0]);
            }
        }
        return false;
    }
}
