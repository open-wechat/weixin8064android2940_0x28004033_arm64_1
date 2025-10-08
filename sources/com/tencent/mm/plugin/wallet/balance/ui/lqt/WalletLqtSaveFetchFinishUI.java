package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import wq4.qi4;

@tw4.a(19)
/* loaded from: classes10.dex */
public class WalletLqtSaveFetchFinishUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public TextView f168015e;

    /* renamed from: f, reason: collision with root package name */
    public WalletTextView f168016f;

    /* renamed from: g, reason: collision with root package name */
    public Button f168017g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f168018h;

    /* renamed from: i, reason: collision with root package name */
    public qi4 f168019i;

    /* renamed from: m, reason: collision with root package name */
    public CdnImageView f168020m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f168021n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f168022o;

    /* renamed from: p, reason: collision with root package name */
    public LinearLayout f168023p;

    /* renamed from: q, reason: collision with root package name */
    public ViewGroup f168024q;

    /* renamed from: r, reason: collision with root package name */
    public WeImageView f168025r;

    /* renamed from: s, reason: collision with root package name */
    public WeImageView f168026s;

    /* renamed from: t, reason: collision with root package name */
    public int f168027t;

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45612d74;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        overridePendingTransition(R.anim.f34704df, 0);
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.aaw));
        hideTitleView();
        enableBackMenu(false);
        this.f168015e = (TextView) findViewById(R.id.nrn);
        this.f168016f = (WalletTextView) findViewById(R.id.f39703t0);
        this.f168017g = (Button) findViewById(R.id.g6_);
        this.f168018h = (TextView) findViewById(R.id.lba);
        this.f168020m = (CdnImageView) findViewById(R.id.f40144au2);
        this.f168021n = (TextView) findViewById(R.id.f40145au3);
        this.f168022o = (TextView) findViewById(R.id.f40143au1);
        this.f168023p = (LinearLayout) findViewById(R.id.auj);
        this.f168024q = (ViewGroup) findViewById(R.id.g69);
        this.f168025r = (WeImageView) findViewById(R.id.d2a);
        this.f168026s = (WeImageView) findViewById(R.id.d2c);
        this.f168027t = getIntent().getIntExtra("entrance_type", 0);
        int intExtra = getIntent().getIntExtra("key_mode", 1);
        double doubleExtra = getIntent().getDoubleExtra("key_amount", 0.0d);
        String stringExtra = getIntent().getStringExtra("profile_date_wording");
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_guide_cell");
        if (byteArrayExtra != null) {
            try {
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletLqtSaveFetchFinishUI", e16, "", new Object[0]);
            }
        }
        byte[] byteArrayExtra2 = getIntent().getByteArrayExtra("key_operation_view");
        if (byteArrayExtra2 != null) {
            try {
                this.f168019i = (qi4) new qi4().parseFrom(byteArrayExtra2);
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletLqtSaveFetchFinishUI", e17, "", new Object[0]);
            }
        }
        if (intExtra == 1) {
            if (this.f168027t == 14) {
                String stringExtra2 = getIntent().getStringExtra("KEY_Purchase_Result_Wording");
                if (x8.K0(stringExtra2)) {
                    this.f168015e.setText(getString(R.string.kqz));
                    setMMTitle(getString(R.string.kqz));
                } else {
                    this.f168015e.setText(stringExtra2);
                    setMMTitle(stringExtra2);
                }
                String stringExtra3 = getIntent().getStringExtra("KEY_Confirm_Result_Wording");
                if (x8.K0(stringExtra3)) {
                    this.f168017g.setText(getResources().getString(R.string.hyg));
                } else {
                    this.f168017g.setText(stringExtra3);
                }
                this.f168025r.setVisibility(8);
                this.f168026s.setVisibility(0);
                this.f168017g.setTextColor(getResources().getColor(R.color.f35675io));
                if (js4.d.b()) {
                    this.f168017g.setBackground(getResources().getDrawable(R.drawable.f37861jl));
                } else {
                    this.f168017g.setBackground(getResources().getDrawable(R.drawable.f37860jk));
                }
            } else {
                this.f168015e.setText(getString(R.string.f49307kr0));
                setMMTitle(getString(R.string.f49307kr0));
                this.f168025r.setVisibility(0);
                this.f168026s.setVisibility(8);
            }
        } else if (intExtra == 2) {
            this.f168015e.setText(getString(R.string.kpm));
            setMMTitle(getString(R.string.kpm));
        }
        this.f168016f.setText(com.tencent.mm.wallet_core.ui.r1.o(doubleExtra));
        this.f168017g.setOnClickListener(new f5(this));
        if (!x8.K0(stringExtra)) {
            this.f168018h.setText(stringExtra);
            this.f168018h.setVisibility(0);
        }
        qi4 qi4Var = this.f168019i;
        if (qi4Var == null) {
            this.f168023p.setVisibility(8);
            getWindow().getDecorView().post(new i5(this));
            return;
        }
        if (!x8.K0(qi4Var.f408301m)) {
            this.f168020m.setUrl(this.f168019i.f408301m);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(29559, "7", Long.valueOf(System.currentTimeMillis()));
        this.f168021n.setText(this.f168019i.f408295d);
        this.f168022o.setText(this.f168019i.f408296e);
        this.f168023p.setOnClickListener(new g5(this));
        this.f168023p.setVisibility(0);
        getWindow().getDecorView().post(new h5(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity
    public void setContentViewVisibility(int i16) {
        View contentView = getContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchFinishUI", "setContentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchFinishUI", "setContentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(fe4.e.class);
    }
}
