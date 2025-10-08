package com.tencent.mm.plugin.honey_pay.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;
import ay2.g;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.c2;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tencent.mm.wallet_core.ui.r1;
import com.tenpay.android.wechat.TenpaySecureEditText;
import ey2.a1;
import ey2.b1;
import ey2.c1;
import ey2.d1;
import ey2.z0;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.HashSet;
import tw4.e1;
import wq4.m74;
import wq4.p96;
import wq4.z83;

/* loaded from: classes10.dex */
public class HoneyPayModifyQuotaUI extends HoneyPayBaseUI {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f133879x = 0;

    /* renamed from: g, reason: collision with root package name */
    public WalletFormView f133880g;

    /* renamed from: h, reason: collision with root package name */
    public Button f133881h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f133882i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f133883m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f133884n;

    /* renamed from: o, reason: collision with root package name */
    public long f133885o;

    /* renamed from: p, reason: collision with root package name */
    public long f133886p;

    /* renamed from: q, reason: collision with root package name */
    public String f133887q;

    /* renamed from: r, reason: collision with root package name */
    public String f133888r;

    /* renamed from: s, reason: collision with root package name */
    public String f133889s;

    /* renamed from: t, reason: collision with root package name */
    public String f133890t;

    /* renamed from: u, reason: collision with root package name */
    public String f133891u;

    /* renamed from: v, reason: collision with root package name */
    public String f133892v;

    /* renamed from: w, reason: collision with root package name */
    public p96 f133893w;

    public static boolean M6(HoneyPayModifyQuotaUI honeyPayModifyQuotaUI) {
        if (x8.K0(honeyPayModifyQuotaUI.f133880g.getText())) {
            honeyPayModifyQuotaUI.O6(false);
            honeyPayModifyQuotaUI.P6(false);
            honeyPayModifyQuotaUI.f133881h.setEnabled(false);
            return false;
        }
        int iK0 = r1.k0(honeyPayModifyQuotaUI.f133880g.getText(), "100");
        long j16 = iK0;
        if (j16 < honeyPayModifyQuotaUI.f133886p) {
            honeyPayModifyQuotaUI.P6(true);
            honeyPayModifyQuotaUI.f133881h.setEnabled(false);
            return false;
        }
        if (j16 > honeyPayModifyQuotaUI.f133885o) {
            honeyPayModifyQuotaUI.O6(true);
            honeyPayModifyQuotaUI.f133881h.setEnabled(false);
            return false;
        }
        if (iK0 == 0) {
            honeyPayModifyQuotaUI.f133881h.setEnabled(false);
            return false;
        }
        honeyPayModifyQuotaUI.O6(false);
        honeyPayModifyQuotaUI.P6(false);
        honeyPayModifyQuotaUI.f133881h.setEnabled(true);
        return true;
    }

    public final void N6() throws ClassNotFoundException {
        String str = this.f133794e;
        m2.j(str, "go to check pwd ui", null);
        long jL0 = r1.l0(this.f133880g.getText(), "100");
        Intent intent = new Intent(this, (Class<?>) HoneyPayCheckPwdUI.class);
        intent.putExtra("key_scene", 2);
        intent.putExtra("key_credit_line", jL0);
        intent.putExtra("key_card_no", this.f133887q);
        intent.putExtra("key_take_message", this.f133888r);
        try {
            intent.putExtra("key_toke_mess", this.f133893w.toByteArray());
        } catch (IOException e16) {
            m2.n(str, e16, "", new Object[0]);
        }
        startActivityForResult(intent, 1);
    }

    public final void O6(boolean z16) {
        if (!z16 || this.f133882i.isShown()) {
            if (z16 || !this.f133882i.isShown()) {
                return;
            }
            this.f133882i.startAnimation(AnimationUtils.loadAnimation(this, R.anim.f34681cs));
            this.f133882i.setVisibility(8);
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(c2.b());
        sb6.append(r1.i("" + this.f133885o, "100", 2, RoundingMode.HALF_UP));
        String string = sb6.toString();
        if (x8.K0(this.f133891u)) {
            this.f133882i.setText(getString(R.string.fx9, string));
        } else {
            this.f133882i.setText(this.f133891u);
        }
        this.f133882i.startAnimation(AnimationUtils.loadAnimation(this, R.anim.f34661c8));
        this.f133882i.setVisibility(0);
    }

    public final void P6(boolean z16) {
        if (!z16 || this.f133882i.isShown()) {
            if (z16 || !this.f133882i.isShown()) {
                return;
            }
            this.f133882i.startAnimation(AnimationUtils.loadAnimation(this, R.anim.f34681cs));
            this.f133882i.setVisibility(8);
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(c2.b());
        sb6.append(r1.i("" + this.f133886p, "100", 2, RoundingMode.HALF_UP).toString());
        this.f133882i.setText(getString(R.string.fxc, sb6.toString()));
        this.f133882i.startAnimation(AnimationUtils.loadAnimation(this, R.anim.f34661c8));
        this.f133882i.setVisibility(0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bjt;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f133880g = (WalletFormView) findViewById(R.id.f41732h40);
        this.f133881h = (Button) findViewById(R.id.h3y);
        this.f133882i = (TextView) findViewById(R.id.f41735h43);
        this.f133883m = (TextView) findViewById(R.id.f41734h42);
        this.f133884n = (TextView) findViewById(R.id.h3z);
        setActionbarColor(getContext().getResources().getColor(R.color.f35330a));
        if (x8.K0(this.f133890t)) {
            this.f133883m.setText(R.string.f48124fx4);
        } else {
            this.f133883m.setText(this.f133890t);
        }
        if (!x8.K0(this.f133892v)) {
            this.f133884n.setText(this.f133892v);
        }
        TenpaySecureEditText tenpaySecureEditText = this.f133880g.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setPadding(0, 0, 0, 0);
        }
        this.f133880g.getTitleTv().setText(c2.b());
        setEditFocusListener(this.f133880g, 2, false);
        this.f133880g.b(new z0(this));
        this.f133881h.setOnClickListener(new a1(this));
        this.f133880g.postDelayed(new b1(this), 100L);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1 && i17 == -1 && intent.getBooleanExtra("key_modify_create_line_succ", false)) {
            setResult(-1, intent);
            finish();
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.honey_pay.ui.HoneyPayBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f133885o = getIntent().getLongExtra("key_max_credit_line", 0L);
        this.f133886p = getIntent().getLongExtra("key_min_credit_line", 0L);
        this.f133887q = getIntent().getStringExtra("key_card_no");
        this.f133888r = getIntent().getStringExtra("key_take_message");
        this.f133889s = getIntent().getStringExtra("key_title");
        this.f133890t = getIntent().getStringExtra("key_subtitle");
        this.f133891u = getIntent().getStringExtra("key_over_quota_tips");
        this.f133892v = getIntent().getStringExtra("key_bottom_tips");
        initView();
        if (x8.K0(this.f133889s)) {
            setMMTitle(R.string.fxd);
        } else {
            setMMTitle(this.f133889s);
        }
        addSceneEndListener(2815);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(2815);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) throws ClassNotFoundException {
        if (!(n1Var instanceof g)) {
            return false;
        }
        hideProgress();
        z83 z83Var = ((g) n1Var).f10318r;
        this.f133888r = z83Var.f415845g;
        this.f133893w = z83Var.f415842d;
        m74 m74Var = z83Var.f415846h;
        if (m74Var == null) {
            N6();
            return false;
        }
        e1.B(this, m74Var.f404739d, "", m74Var.f404741f, m74Var.f404740e, false, new c1(this), null);
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(d1.class);
    }
}
