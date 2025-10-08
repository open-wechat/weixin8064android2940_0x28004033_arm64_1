package com.tencent.mm.plugin.honey_pay.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import ay2.k;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OfflineUpdateCardListEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import dl.dm;
import ey2.b;
import ey2.c;
import wq4.p96;

/* loaded from: classes4.dex */
public class HoneyPayCardBackUI extends HoneyPayBaseUI {

    /* renamed from: g, reason: collision with root package name */
    public CdnImageView f133796g;

    /* renamed from: h, reason: collision with root package name */
    public WalletTextView f133797h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f133798i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f133799m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f133800n;

    /* renamed from: o, reason: collision with root package name */
    public String f133801o;

    /* renamed from: p, reason: collision with root package name */
    public p96 f133802p;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bjg;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f133796g = (CdnImageView) findViewById(R.id.h1z);
        this.f133797h = (WalletTextView) findViewById(R.id.f41723h23);
        this.f133798i = (TextView) findViewById(R.id.f41724h24);
        this.f133799m = (TextView) findViewById(R.id.f41720h20);
        this.f133800n = (TextView) findViewById(R.id.f41722h22);
        this.f133797h.b();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1 && i17 == -1) {
            m2.j(this.f133794e, "unbind success", null);
            OfflineUpdateCardListEvent offlineUpdateCardListEvent = new OfflineUpdateCardListEvent();
            dm dmVar = offlineUpdateCardListEvent.f51904g;
            dmVar.f212611a = 2;
            dmVar.f212612b = this.f133801o;
            offlineUpdateCardListEvent.e();
            finish();
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.honey_pay.ui.HoneyPayBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f133795f = R.color.f36066to;
        fixStatusbar(true);
        super.onCreate(bundle);
        setMMTitle("");
        setBackBtn(new b(this));
        addSceneEndListener(2851);
        this.f133801o = getIntent().getStringExtra("key_card_no");
        initView();
        m2.j(this.f133794e, "do qry card detail: %s", this.f133801o);
        k kVar = new k(this.f133801o);
        kVar.N(this);
        doSceneProgress(kVar, true);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(2851);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof k)) {
            return true;
        }
        k kVar = (k) n1Var;
        kVar.R(new c(this, kVar));
        return true;
    }
}
