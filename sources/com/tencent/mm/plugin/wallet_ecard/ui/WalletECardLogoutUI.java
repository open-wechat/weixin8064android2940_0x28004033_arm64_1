package com.tencent.mm.plugin.wallet_ecard.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class WalletECardLogoutUI extends WalletECardBaseUI {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f170990p = 0;

    /* renamed from: e, reason: collision with root package name */
    public TextView f170991e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f170992f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f170993g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f170994h;

    /* renamed from: i, reason: collision with root package name */
    public View f170995i;

    /* renamed from: m, reason: collision with root package name */
    public CdnImageView f170996m;

    /* renamed from: n, reason: collision with root package name */
    public String f170997n;

    /* renamed from: o, reason: collision with root package name */
    public String f170998o;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44818a51;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f170991e = (TextView) findViewById(R.id.d_g);
        this.f170992f = (TextView) findViewById(R.id.d_f);
        this.f170994h = (LinearLayout) findViewById(R.id.d_e);
        this.f170993g = (TextView) findViewById(R.id.d__);
        this.f170996m = (CdnImageView) findViewById(R.id.d_b);
        this.f170995i = findViewById(R.id.d_d);
        ((Button) findViewById(R.id.d_c)).setOnClickListener(new l(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addSceneEndListener(2931);
        initView();
        setMMTitle(R.string.bte);
        m2.j("MicroMsg.WalletECardLogoutUI", "do qry logout desc", null);
        ag4.k kVar = new ag4.k(1L);
        kVar.N(this);
        doSceneProgress(kVar, true);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(2931);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof ag4.k)) {
            return false;
        }
        ag4.k kVar = (ag4.k) n1Var;
        kVar.R(new m(this, kVar));
        return true;
    }
}
