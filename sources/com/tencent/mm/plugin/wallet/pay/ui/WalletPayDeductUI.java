package com.tencent.mm.plugin.wallet.pay.ui;

import android.R;
import android.app.Dialog;
import android.content.Intent;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.plugin.wallet_core.ui.b4;
import com.tencent.mm.plugin.wallet_core.utils.y1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import com.tencent.mm.wallet_core.ui.b2;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import java.util.Collections;
import pb0.a3;
import rf4.x1;

/* loaded from: classes10.dex */
public class WalletPayDeductUI extends MMPreference implements View.OnClickListener, com.tencent.mm.modelbase.u0 {

    /* renamed from: e */
    public com.tencent.mm.ui.base.preference.r f168675e;

    /* renamed from: f */
    public Orders f168676f;

    /* renamed from: g */
    public MMSwitchBtn f168677g;

    /* renamed from: h */
    public ArrayList f168678h;

    /* renamed from: i */
    public Button f168679i;

    /* renamed from: m */
    public TextView f168680m;

    /* renamed from: n */
    public TextView f168681n;

    /* renamed from: o */
    public TextView f168682o;

    /* renamed from: q */
    public String f168684q;

    /* renamed from: r */
    public String f168685r;

    /* renamed from: s */
    public Bankcard f168686s;

    /* renamed from: t */
    public LinearLayout f168687t;

    /* renamed from: w */
    public String f168690w;

    /* renamed from: x */
    public String f168691x;

    /* renamed from: p */
    public Dialog f168683p = null;

    /* renamed from: u */
    public boolean f168688u = false;

    /* renamed from: v */
    public int f168689v = 0;

    public void M6() {
        ArrayList arrayList = this.f168678h;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        int size = this.f168678h.size();
        for (int i16 = 0; i16 < size; i16++) {
            ((com.tencent.mm.ui.base.preference.h0) this.f168675e).m(((Preference) this.f168678h.get(i16)).f186190q, false);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f168675e).notifyDataSetChanged();
    }

    public void N6(boolean z16) {
        if (z16) {
            View viewFindViewById = findViewById(R.id.list);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet/pay/ui/WalletPayDeductUI", "updateCheckBox", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/pay/ui/WalletPayDeductUI", "updateCheckBox", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (this.f168676f.S.f169698i == 1) {
                this.f168687t.setVisibility(0);
            } else {
                this.f168687t.setVisibility(8);
            }
            M6();
            if (((a3) bv4.n0.c(a3.class)).Ma().w()) {
                this.f168680m.setVisibility(8);
                this.f168679i.setText(com.tencent.mm.R.string.kkr);
            } else {
                this.f168680m.setVisibility(0);
                this.f168680m.setText(com.tencent.mm.R.string.kkq);
                this.f168679i.setText(com.tencent.mm.R.string.kko);
            }
        } else {
            ArrayList arrayList2 = this.f168678h;
            if (arrayList2 != null && arrayList2.size() > 0) {
                int size = this.f168678h.size();
                for (int i16 = 0; i16 < size; i16++) {
                    ((com.tencent.mm.ui.base.preference.h0) this.f168675e).m(((Preference) this.f168678h.get(i16)).f186190q, true);
                }
            }
            View viewFindViewById2 = findViewById(R.id.list);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/wallet/pay/ui/WalletPayDeductUI", "updateCheckBox", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/wallet/pay/ui/WalletPayDeductUI", "updateCheckBox", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f168687t.setVisibility(8);
            this.f168680m.setVisibility(8);
            this.f168679i.setText(com.tencent.mm.R.string.kkp);
        }
        m2.j("MicroMsg.WalletPayDeductUI", "isCheck=" + this.f168677g.f197967x, null);
    }

    public final void O6() {
        x1 x1VarDa = me4.f1.aa().da();
        if (this.f168686s == null) {
            this.f168686s = x1VarDa.l(null, null, true, true, true);
        }
        if (this.f168686s == null) {
            m2.j("MicroMsg.WalletPayDeductUI", "no bank card!", null);
            finish();
            return;
        }
        SpannableString spannableString = new SpannableString(this.f168686s.field_desc);
        b4 b4Var = new b4(getContext());
        b4Var.f170114d = new a0(this, rf4.l1.a(false));
        spannableString.setSpan(b4Var, 0, spannableString.length(), 18);
        this.f168681n.setText(spannableString);
        this.f168681n.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return com.tencent.mm.R.layout.d7r;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f168680m = (TextView) getContentView().findViewById(com.tencent.mm.R.id.ait);
        this.f168679i = (Button) getContentView().findViewById(com.tencent.mm.R.id.kao);
        this.f168687t = (LinearLayout) findViewById(com.tencent.mm.R.id.krh);
        ((TextView) findViewById(com.tencent.mm.R.id.crj)).setText(this.f168676f.S.f169693d);
        ((TextView) findViewById(com.tencent.mm.R.id.obc)).setText(((Orders.Commodity) ((ArrayList) this.f168676f.M).get(0)).f169677h);
        WalletTextView walletTextView = (WalletTextView) findViewById(com.tencent.mm.R.id.dz2);
        walletTextView.setTypeface(0);
        walletTextView.setText(r1.l(this.f168676f.f169649m));
        ((TextView) findViewById(com.tencent.mm.R.id.dz0)).setText(((Orders.Commodity) ((ArrayList) this.f168676f.M).get(0)).f169679m + "");
        TextView textView = (TextView) findViewById(com.tencent.mm.R.id.gc7);
        TextView textView2 = (TextView) findViewById(com.tencent.mm.R.id.cri);
        if (x8.K0(this.f168676f.S.f169702p)) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(this.f168676f.S.f169702p);
            if (!x8.K0(this.f168676f.S.f169703q)) {
                textView2.setTextColor(y1.b(this.f168676f.S.f169703q, true));
            }
        }
        this.f168681n = (TextView) findViewById(com.tencent.mm.R.id.crl);
        this.f168682o = (TextView) findViewById(com.tencent.mm.R.id.ad5);
        Orders.DeductInfo deductInfo = this.f168676f.S;
        boolean z16 = deductInfo.f169695f == 1;
        this.f168688u = z16;
        this.f168689v = deductInfo.f169699m;
        this.f168690w = deductInfo.f169700n;
        this.f168691x = deductInfo.f169701o;
        m2.j("MicroMsg.WalletPayDeductUI", "open: %s, show_type: %s", Boolean.valueOf(z16), Integer.valueOf(this.f168689v));
        if (this.f168689v == 0) {
            MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) findViewById(com.tencent.mm.R.id.btf);
            this.f168677g = mMSwitchBtn;
            mMSwitchBtn.setCheck(this.f168688u);
            this.f168677g.setSwitchListener(new y(this));
            N6(this.f168688u);
        } else {
            if (!x8.K0(this.f168690w)) {
                this.f168679i.setText(this.f168690w);
            }
            if (!x8.K0(this.f168691x)) {
                this.f168680m.setText(this.f168691x);
                this.f168680m.setVisibility(0);
            }
            View viewFindViewById = findViewById(com.tencent.mm.R.id.crh);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet/pay/ui/WalletPayDeductUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/pay/ui/WalletPayDeductUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            M6();
        }
        int i16 = this.f168676f.S.f169698i;
        if (this.f168676f.S.f169698i == 1) {
            rg0.j1.i();
            this.f168685r = (String) rg0.j1.u().d().m(y2.USERINFO_WALLET_DEDUCT_CHANGE_WORDING_STRING, "");
            rg0.j1.i();
            String str = (String) rg0.j1.u().d().m(y2.USERINFO_WALLET_DEDUCT_SELECT_WORDING_STRING, "");
            this.f168684q = str;
            if (x8.K0(str) || x8.K0(this.f168684q)) {
                m2.j("MicroMsg.WalletPayDeductUI", "need do pay manager", null);
                this.f168683p = b2.h(getContext(), false, null);
                xe4.p pVar = new xe4.p();
                rg0.j1.i();
                rg0.j1.n().f345592b.g(pVar);
            } else {
                this.f168682o.setText(this.f168685r);
                O6();
            }
        } else {
            this.f168687t.setVisibility(8);
        }
        if (x8.K0(this.f168676f.S.f169696g)) {
            textView.setVisibility(8);
        } else {
            String string = getString(com.tencent.mm.R.string.kkm);
            String string2 = getString(com.tencent.mm.R.string.kkn);
            String string3 = getString(com.tencent.mm.R.string.kkl, string, string2);
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(this, string3);
            b4 b4Var = new b4(getContext());
            SpannableString spannableString = new SpannableString(spannableStringI);
            spannableString.setSpan(b4Var, spannableStringI.length() - string2.length(), spannableStringI.length(), 33);
            textView.setTextColor(getResources().getColor(com.tencent.mm.R.color.tk));
            textView.setText(spannableString);
            textView.setOnClickListener(this);
            textView.setVisibility(0);
        }
        this.f168679i.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/pay/ui/WalletPayDeductUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int id6 = view.getId();
        if (id6 == com.tencent.mm.R.id.kao) {
            Intent intent = new Intent();
            if (this.f168689v == 0) {
                intent.putExtra("auto_deduct_flag", this.f168677g.f197967x ? 1 : 0);
            } else {
                intent.putExtra("auto_deduct_flag", this.f168676f.S.f169695f);
            }
            Bankcard bankcard = this.f168686s;
            if (bankcard != null) {
                intent.putExtra("deduct_bank_type", bankcard.field_bankcardType);
                intent.putExtra("deduct_bind_serial", this.f168686s.field_bindSerial);
                m2.j("MicroMsg.WalletPayDeductUI", "deduct bankType: %s", this.f168686s.field_bankcardType);
            }
            setResult(-1, intent);
            finish();
        } else if (id6 == com.tencent.mm.R.id.gc7 && !x8.K0(this.f168676f.S.f169696g)) {
            Intent intent2 = new Intent();
            intent2.putExtra("rawUrl", this.f168676f.S.f169696g);
            intent2.putExtra("showShare", false);
            r1.W(getContext(), intent2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/pay/ui/WalletPayDeductUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0155  */
    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet.pay.ui.WalletPayDeductUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.i();
        rg0.j1.n().f345592b.s(385, this);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        m2.j("MicroMsg.WalletPayDeductUI", "errType: %d, errCode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if ((n1Var instanceof xe4.p) && i16 == 0 && i17 == 0) {
            rg0.j1.i();
            this.f168685r = (String) rg0.j1.u().d().m(y2.USERINFO_WALLET_DEDUCT_CHANGE_WORDING_STRING, getString(com.tencent.mm.R.string.kvi));
            rg0.j1.i();
            this.f168684q = (String) rg0.j1.u().d().m(y2.USERINFO_WALLET_DEDUCT_SELECT_WORDING_STRING, getString(com.tencent.mm.R.string.kvk));
            this.f168682o.setText(this.f168685r);
            O6();
        }
        Dialog dialog = this.f168683p;
        if (dialog != null) {
            dialog.dismiss();
        }
    }
}
