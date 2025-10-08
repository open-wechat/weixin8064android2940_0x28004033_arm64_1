package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.ArrayList;
import nt0.jd;

/* loaded from: classes10.dex */
public class WalletSwitchWalletCurrencyUI extends WalletBaseUI implements View.OnClickListener {

    /* renamed from: e, reason: collision with root package name */
    public ListView f170074e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f170075f = null;

    /* renamed from: g, reason: collision with root package name */
    public f9 f170076g = null;

    /* renamed from: h, reason: collision with root package name */
    public rf4.j1 f170077h;

    public void L6(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSwitchWalletCurrencyUI", "doGetAllWalletType isShowProcess = " + z16, null);
        doSceneProgress(new jf4.r(), z16);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d8j;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f170074e = (ListView) findViewById(R.id.mq_);
        f9 f9Var = new f9(this, this.f170075f);
        this.f170076g = f9Var;
        this.f170074e.setAdapter((ListAdapter) f9Var);
        ArrayList arrayList = this.f170075f;
        if (arrayList != null && arrayList.size() > 0) {
            f9 f9Var2 = this.f170076g;
            f9Var2.f170243d = this.f170075f;
            f9Var2.notifyDataSetChanged();
        }
        this.f170074e.setOnItemClickListener(new c9(this));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletSwitchWalletCurrencyUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletSwitchWalletCurrencyUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.l09);
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_HAD_SHOW_WALLET_MULTI_WALLET_GUIDE_BOOLEAN, Boolean.TRUE);
        getIntent().getIntExtra("switch_wallet_scene", 0);
        ArrayList arrayListX0 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Pa().x0();
        this.f170075f = arrayListX0;
        if (arrayListX0 == null || arrayListX0.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSwitchWalletCurrencyUI", "not data cache,do NetSceneQueryUserWallet", null);
            L6(true);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSwitchWalletCurrencyUI", "use cache data first, and do NetSceneQueryUserWallet for update cache", null);
            L6(false);
        }
        initView();
        setResult(0);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof jf4.r) {
            if (i16 != 0 || i17 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletSwitchWalletCurrencyUI", "NetSceneQueryUserWallet error", null);
                if (this.f170075f == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletSwitchWalletCurrencyUI", "wallet list is null in cache", null);
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletSwitchWalletCurrencyUI", "use cache wallet list data", null);
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSwitchWalletCurrencyUI", "NetSceneQueryUserWallet succ and update view", null);
            ArrayList arrayListX0 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Pa().x0();
            this.f170075f = arrayListX0;
            f9 f9Var = this.f170076g;
            f9Var.f170243d = arrayListX0;
            f9Var.notifyDataSetChanged();
            return true;
        }
        if (!(n1Var instanceof jf4.v) || i16 != 0 || i17 != 0) {
            return false;
        }
        this.f170077h.field_wallet_selected = 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSwitchWalletCurrencyUI", "set user wallet succ. current wallet type = " + this.f170077h.field_wallet_type + " " + this.f170077h.field_wallet_tpa_country_mask, null);
        ((cs.u0) ((ds.s0) bv4.n0.c(ds.s0.class))).aa();
        ((pb0.a3) bv4.n0.c(pb0.a3.class)).Pa().update(this.f170077h, new String[0]);
        rf4.j1 j1Var = this.f170076g.f170245f;
        if (j1Var != null) {
            j1Var.field_wallet_selected = 0;
            ((pb0.a3) bv4.n0.c(pb0.a3.class)).Pa().update(j1Var, new String[0]);
        }
        rg0.j1.i();
        rg0.j1.u().d().w(339975, Integer.valueOf(this.f170077h.field_wallet_type));
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, Integer.valueOf(this.f170077h.field_wallet_tpa_country_mask));
        jd.m(this.f170077h.field_wallet_tpa_country_mask);
        ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).getClass();
        qi1.d.f();
        if (nt0.w1.A()) {
            ((pb0.a3) bv4.n0.c(pb0.a3.class)).ga(this, null);
        }
        Intent intent = new Intent();
        intent.putExtra("is_switch_wallet", 1);
        setResult(-1, intent);
        finish();
        return true;
    }
}
