package com.tencent.mm.plugin.order.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.order.model.MallTransactionObject;
import com.tencent.mm.plugin.order.model.a;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.wallet_core.h;
import com.tencent.mm.wallet_core.ui.WalletPreferenceUI;
import com.tencent.mm.wallet_core.ui.w;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import sd3.e;
import tw4.e1;
import wd3.x;
import wd3.y;
import xd3.k;
import xd3.n;

/* loaded from: classes10.dex */
public class MallOrderTransactionInfoUI extends WalletPreferenceUI {

    /* renamed from: h, reason: collision with root package name */
    public r f144061h;

    /* renamed from: i, reason: collision with root package name */
    public MallTransactionObject f144062i = null;

    /* renamed from: m, reason: collision with root package name */
    public w f144063m;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.wallet_core.ui.WalletPreferenceUI
    public boolean N6(int i16, int i17, String str, n1 n1Var) {
        a aVar;
        n nVar;
        List listA;
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        if (!(n1Var instanceof ud3.n) || (aVar = ((ud3.n) n1Var).f372437d) == null) {
            return true;
        }
        this.f144062i = aVar.f144018a;
        ((h0) this.f144061h).t();
        AppCompatActivity context = getContext();
        r rVar = this.f144061h;
        MallTransactionObject mallTransactionObject = this.f144062i;
        Object[] objArr = {this.f144063m};
        if (mallTransactionObject == null) {
            listA = null;
        } else {
            if (mallTransactionObject.f143980e != 21) {
                k kVar = new k();
                Object obj = objArr[0];
                nVar = kVar;
                if (obj instanceof w) {
                    kVar.f422810a = (w) obj;
                    nVar = kVar;
                }
            } else {
                nVar = new n();
            }
            listA = nVar.a(context, rVar, mallTransactionObject);
        }
        if (listA != null) {
            for (int i18 = 0; i18 < listA.size(); i18++) {
                ((h0) this.f144061h).d((Preference) listA.get(i18), -1);
            }
        }
        ((h0) this.f144061h).notifyDataSetChanged();
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bwt;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50420b3;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.grg);
        setBackBtn(new y(this));
        this.f144061h = getPreferenceScreen();
        w wVar = new w(this, false);
        this.f144063m = wVar;
        wVar.a();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletPreferenceUI, com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        super.onCreate(bundle);
        h hVarG = com.tencent.mm.wallet_core.a.g(this);
        if (hVarG != null && (hVarG instanceof e)) {
            Bundle bundleE = com.tencent.mm.wallet_core.a.e(this);
            if (bundleE == null) {
                bundleE = new Bundle();
            }
            stringExtra = bundleE.getString("key_trans_id");
            Bundle bundleE2 = com.tencent.mm.wallet_core.a.e(this);
            if (bundleE2 == null) {
                bundleE2 = new Bundle();
            }
            stringExtra2 = bundleE2.getString("bill_id");
        } else if (getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0) == 1 || getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0) == 2) {
            stringExtra = getIntent().getStringExtra("trans_id");
            stringExtra2 = getIntent().getStringExtra("bill_id");
        } else {
            stringExtra = null;
            stringExtra2 = null;
        }
        if (x8.K0(stringExtra)) {
            m2.s(MMPreference.TAG, "mOrders info is Illegal!", null);
            e1.m(getContext(), R.string.ks_, 0, new x(this));
        }
        Bundle bundleE3 = com.tencent.mm.wallet_core.a.e(this);
        if (bundleE3 == null) {
            bundleE3 = new Bundle();
        }
        bundleE3.getInt("key_pay_type");
        initView();
        M6().d(new ud3.n(stringExtra, stringExtra2, -1), true);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletPreferenceUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        w wVar = this.f144063m;
        if (wVar != null) {
            wVar.b();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        return false;
    }
}
