package com.tencent.mm.plugin.wallet.balance.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class WalletSelectBankcardModeUI extends WalletBaseUI {

    /* renamed from: e */
    public ListView f167824e;

    /* renamed from: f */
    public i2 f167825f;

    /* renamed from: g */
    public int f167826g = 0;

    /* renamed from: h */
    public int f167827h = 0;

    /* renamed from: i */
    public final ArrayList f167828i = new ArrayList();

    /* renamed from: m */
    public int f167829m = -1;

    /* renamed from: n */
    public ArrayList f167830n;

    /* renamed from: o */
    public Bankcard f167831o;

    /* renamed from: p */
    public String f167832p;

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean checkProcLife() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d88;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        Bankcard bankcard;
        setMMTitle(R.string.kfr);
        setBackBtn(new f2(this));
        TextView textView = (TextView) findViewById(R.id.pf0);
        int i16 = this.f167826g;
        if (i16 == 0) {
            textView.setText(R.string.kzj);
        } else if (i16 == 1) {
            textView.setText(R.string.kzk);
        }
        this.f167824e = (ListView) findViewById(R.id.pao);
        i2 i2Var = new i2(this);
        this.f167825f = i2Var;
        this.f167824e.setAdapter((ListAdapter) i2Var);
        this.f167824e.setOnItemClickListener(new g2(this));
        ArrayList arrayList = this.f167828i;
        arrayList.clear();
        this.f167832p = getString(R.string.kfj);
        if (this.f167826g == 0) {
            rf4.x1 x1VarDa = me4.f1.aa().da();
            ArrayList arrayListJ = x1VarDa.j();
            this.f167830n = arrayListJ;
            int i17 = 0;
            this.f167831o = x1VarDa.k(arrayListJ, null, false, true);
            rf4.f fVar = x1VarDa.f345173k;
            if (fVar != null) {
                this.f167827h = fVar.f345006c;
                m2.e("MicroMsg.WalletSelectBankcardModeUI", "is_show_charge is " + this.f167827h, null);
            } else {
                this.f167827h = 0;
                m2.e("MicroMsg.WalletSelectBankcardModeUI", "userInfo.getBalanceFetchInfo() is null", null);
            }
            ArrayList arrayList2 = this.f167830n;
            if (arrayList2 == null || arrayList2.size() <= 0) {
                m2.j("MicroMsg.WalletSelectBankcardModeUI", "hy: no bankcard show new only", null);
            } else {
                m2.j("MicroMsg.WalletSelectBankcardModeUI", "mBankcardList size is " + this.f167830n.size(), null);
                Iterator it = this.f167830n.iterator();
                while (it.hasNext()) {
                    Bankcard bankcard2 = (Bankcard) it.next();
                    h2 h2Var = new h2(null);
                    h2Var.f167870a = bankcard2.field_desc;
                    if (bankcard2.field_fetch_charge_rate <= 0.0d || this.f167827h != 1) {
                        m2.j("MicroMsg.WalletSelectBankcardModeUI", "the bank " + bankcard2.field_desc + " field_fetch_charge_rate is " + bankcard2.field_fetch_charge_rate + " is_show_charge is " + this.f167827h, null);
                    } else if (TextUtils.isEmpty(bankcard2.field_fetch_charge_info)) {
                        h2Var.f167871b = getString(R.string.kel) + "" + (bankcard2.field_fetch_charge_rate * 100.0d) + "%";
                    } else {
                        h2Var.f167871b = bankcard2.field_fetch_charge_info;
                    }
                    arrayList.add(h2Var);
                    if (this.f167829m == -1 && (bankcard = this.f167831o) != null && bankcard.equals(bankcard2)) {
                        this.f167829m = i17;
                    }
                    i17++;
                }
                if (this.f167829m == -1 && this.f167831o == null) {
                    this.f167829m = i17;
                }
            }
            h2 h2Var2 = new h2(null);
            h2Var2.f167870a = this.f167832p;
            h2Var2.f167871b = "";
            arrayList.add(h2Var2);
        }
        this.f167825f.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setResult(0);
        this.f167826g = getIntent().getIntExtra("key_scene_select_bankcard_mode_ui", 0);
        this.f167829m = getIntent().getIntExtra("key_select_index", -1);
        m2.j("MicroMsg.WalletSelectBankcardModeUI", "onCreate() mFromScene is " + this.f167826g, null);
        initView();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            setResult(0);
            finish();
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }
}
