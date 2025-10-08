package com.tencent.mm.plugin.wallet_payu.order.ui;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.minigame.download.mmdownloader.b;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.r1;
import ng4.c;
import wq4.dv4;

/* loaded from: classes10.dex */
public class PayUMallOrderDetailUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public String f171223e = "";

    /* renamed from: f, reason: collision with root package name */
    public dv4 f171224f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f171225g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f171226h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f171227i;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f171228m;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout f171229n;

    /* renamed from: o, reason: collision with root package name */
    public LinearLayout f171230o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f171231p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f171232q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f171233r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f171234s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f171235t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f171236u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f171237v;

    public final void L6() {
        dv4 dv4Var = this.f171224f;
        if (dv4Var == null) {
            return;
        }
        if (x8.K0(dv4Var.f397679d)) {
            this.f171225g.setVisibility(8);
        } else {
            this.f171225g.setVisibility(0);
            this.f171231p.setText(this.f171224f.f397679d);
        }
        if (x8.K0(this.f171224f.f397690r)) {
            this.f171226h.setVisibility(8);
        } else {
            this.f171226h.setVisibility(0);
            this.f171232q.setText(this.f171224f.f397690r);
        }
        if (x8.K0(this.f171224f.f397681f)) {
            this.f171227i.setVisibility(8);
        } else {
            this.f171227i.setVisibility(0);
            this.f171233r.setText(this.f171224f.f397681f);
        }
        if (x8.K0(this.f171224f.f397685m)) {
            this.f171228m.setVisibility(8);
        } else {
            this.f171228m.setVisibility(0);
            this.f171234s.setText(r1.n(r3.f397680e / 100.0d, this.f171224f.f397685m));
        }
        if (this.f171224f.f397682g >= 0) {
            this.f171229n.setVisibility(0);
            this.f171235t.setText(r1.p(this.f171224f.f397682g));
        } else {
            this.f171229n.setVisibility(8);
        }
        if (x8.K0(this.f171224f.f397683h)) {
            this.f171230o.setVisibility(8);
        } else {
            this.f171230o.setVisibility(0);
            this.f171236u.setText(this.f171224f.f397683h);
        }
        int i16 = this.f171224f.f397687o;
        if (i16 == 3) {
            this.f171237v.setText(R.string.kf8);
        } else if (i16 != 5) {
            this.f171237v.setText(R.string.f49335kw3);
        } else {
            this.f171237v.setText(R.string.f49281kn1);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45370c93;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addSceneEndListener(b.CTRL_INDEX);
        String string = getInput().getString("key_trans_id");
        this.f171223e = string;
        if (x8.K0(string)) {
            m2.e("MicroMsg.PayUMallOrderDetailUI", "hy: trans id is null", null);
            finish();
        }
        doSceneProgress(new c(this.f171223e));
        this.f171225g = (LinearLayout) findViewById(R.id.cwi);
        this.f171226h = (LinearLayout) findViewById(R.id.cvu);
        this.f171227i = (LinearLayout) findViewById(R.id.f40683cw4);
        this.f171228m = (LinearLayout) findViewById(R.id.cw9);
        this.f171229n = (LinearLayout) findViewById(R.id.cwg);
        this.f171230o = (LinearLayout) findViewById(R.id.cwb);
        this.f171231p = (TextView) findViewById(R.id.cwj);
        this.f171232q = (TextView) findViewById(R.id.cvw);
        this.f171233r = (TextView) findViewById(R.id.cw5);
        this.f171234s = (TextView) findViewById(R.id.cw_);
        this.f171235t = (TextView) findViewById(R.id.cwh);
        this.f171236u = (TextView) findViewById(R.id.cwc);
        this.f171237v = (TextView) findViewById(R.id.cwm);
        L6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(b.CTRL_INDEX);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        if (!(n1Var instanceof c)) {
            return true;
        }
        this.f171224f = ((c) n1Var).f311198f;
        L6();
        return true;
    }
}
