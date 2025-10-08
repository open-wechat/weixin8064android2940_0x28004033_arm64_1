package com.tencent.mm.plugin.wallet.pwd.ui;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.ui.widget.sortlist.DragSortListView;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes8.dex */
public class WalletUniversalPayOrderUI extends WalletBaseUI {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f168941t = 0;

    /* renamed from: e, reason: collision with root package name */
    public DragSortListView f168942e;

    /* renamed from: f, reason: collision with root package name */
    public o3 f168943f;

    /* renamed from: g, reason: collision with root package name */
    public ViewGroup f168944g;

    /* renamed from: h, reason: collision with root package name */
    public ViewGroup f168945h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f168946i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f168947m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f168948n;

    /* renamed from: o, reason: collision with root package name */
    public MMSwitchBtn f168949o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f168950p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f168951q;

    /* renamed from: r, reason: collision with root package name */
    public Dialog f168952r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f168953s = true;

    public static void L6(WalletUniversalPayOrderUI walletUniversalPayOrderUI) {
        walletUniversalPayOrderUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUniversalPayOrderUI", "do open unipay order", null);
        walletUniversalPayOrderUI.f168952r = tw4.e1.P(walletUniversalPayOrderUI, walletUniversalPayOrderUI.getString(R.string.f46357tj), walletUniversalPayOrderUI.getString(R.string.kvq), false, false, new j3(walletUniversalPayOrderUI));
        new xe4.b().j().s(new k3(walletUniversalPayOrderUI));
    }

    public static void M6(WalletUniversalPayOrderUI walletUniversalPayOrderUI) {
        walletUniversalPayOrderUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUniversalPayOrderUI", "do close unipay order", null);
        walletUniversalPayOrderUI.f168952r = tw4.e1.P(walletUniversalPayOrderUI, walletUniversalPayOrderUI.getString(R.string.f46357tj), walletUniversalPayOrderUI.getString(R.string.kvq), false, false, new l3(walletUniversalPayOrderUI));
        new xe4.a().j().s(new m3(walletUniversalPayOrderUI));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d6b;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f168942e = (DragSortListView) findViewById(R.id.f43821ph3);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this).inflate(R.layout.d6_, (ViewGroup) null, false);
        this.f168944g = viewGroup;
        this.f168946i = (TextView) viewGroup.findViewById(R.id.pgz);
        this.f168947m = (TextView) this.f168944g.findViewById(R.id.pgv);
        this.f168948n = (TextView) this.f168944g.findViewById(R.id.pgx);
        this.f168949o = (MMSwitchBtn) this.f168944g.findViewById(R.id.pgw);
        this.f168950p = (TextView) this.f168944g.findViewById(R.id.pgy);
        this.f168942e.addHeaderView(this.f168944g, null, false);
        ViewGroup viewGroup2 = (ViewGroup) LayoutInflater.from(this).inflate(R.layout.d69, (ViewGroup) null, false);
        this.f168945h = viewGroup2;
        this.f168951q = (TextView) viewGroup2.findViewById(R.id.pgu);
        this.f168942e.addFooterView(this.f168945h, null, false);
        o3 o3Var = new o3(this);
        this.f168943f = o3Var;
        this.f168942e.setAdapter((ListAdapter) o3Var);
        this.f168942e.setDropListener(new f3(this));
        this.f168942e.setRemoveListener(new g3(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.aaw));
        hideActionbarLine();
        setMMTitle("");
        initView();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUniversalPayOrderUI", "do query uni pay order", null);
        this.f168952r = tw4.e1.P(this, getString(R.string.f46357tj), getString(R.string.kvq), false, false, new h3(this));
        new xe4.c().j().s(new i3(this));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16343, 1);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }
}
