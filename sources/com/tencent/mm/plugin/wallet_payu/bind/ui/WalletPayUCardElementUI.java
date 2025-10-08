package com.tencent.mm.plugin.wallet_payu.bind.ui;

import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_payu.bind.model.NetScenePayUElementQuery$PayUBankcardElement;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.HashMap;
import java.util.HashSet;
import jg4.b;
import jg4.c;
import jg4.d;
import jg4.e;
import jg4.g;
import nt0.w1;
import tw4.a;
import z95.i0;
import z95.p;

@a(19)
/* loaded from: classes10.dex */
public class WalletPayUCardElementUI extends WalletBaseUI implements i0 {

    /* renamed from: e */
    public WalletFormView f171200e;

    /* renamed from: f */
    public WalletFormView f171201f;

    /* renamed from: g */
    public WalletFormView f171202g;

    /* renamed from: h */
    public TextView f171203h;

    /* renamed from: i */
    public TextView f171204i;

    /* renamed from: m */
    public Button f171205m;

    /* renamed from: n */
    public g f171206n;

    /* renamed from: o */
    public boolean f171207o = false;

    /* renamed from: p */
    public boolean f171208p = false;

    /* renamed from: q */
    public HashMap f171209q = null;

    /* renamed from: r */
    public HashSet f171210r = null;

    public static void L6(WalletPayUCardElementUI walletPayUCardElementUI, View view, Editable editable) {
        if (editable != null) {
            walletPayUCardElementUI.getClass();
            if (editable.length() != 0) {
                if (view.getId() == walletPayUCardElementUI.f171200e.getId()) {
                    walletPayUCardElementUI.f171207o = true;
                } else if (view.getId() == walletPayUCardElementUI.f171202g.getId()) {
                    walletPayUCardElementUI.f171208p = true;
                } else {
                    view.getId();
                    walletPayUCardElementUI.f171201f.getId();
                }
            }
        }
        walletPayUCardElementUI.f171206n.a();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c94;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needConfirmFinish() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f171206n = new g(this);
        this.f171209q = new HashMap();
        this.f171210r = new HashSet();
        WalletFormView walletFormView = (WalletFormView) findViewById(R.id.bb3);
        this.f171200e = walletFormView;
        p.a(walletFormView);
        WalletFormView walletFormView2 = (WalletFormView) findViewById(R.id.cqm);
        this.f171201f = walletFormView2;
        p.d(this, walletFormView2);
        WalletFormView walletFormView3 = (WalletFormView) findViewById(R.id.cpz);
        this.f171202g = walletFormView3;
        p.c(this, walletFormView3);
        this.f171203h = (TextView) findViewById(R.id.pbh);
        this.f171204i = (TextView) findViewById(R.id.pb7);
        this.f171205m = (Button) findViewById(R.id.kao);
        setEditFocusListener(this.f171200e, 0, false);
        setEditFocusListener(this.f171202g, 0, false);
        this.f171200e.setOnInputValidChangeListener(this);
        this.f171202g.setOnInputValidChangeListener(this);
        this.f171201f.setOnInputValidChangeListener(this);
        this.f171200e.setEncryptType(0);
        this.f171202g.b(new b(this));
        this.f171201f.b(new c(this));
        this.f171200e.b(new d(this));
        this.f171205m.setOnClickListener(new e(this));
        ((TextView) findViewById(R.id.pek)).setText(w1.J() ? R.string.kwm : R.string.kwn);
        mg4.c.a(this, (TextView) findViewById(R.id.ngo));
    }

    @Override // z95.i0
    public void onInputValidChange(boolean z16) {
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f171206n.a();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof ig4.b) {
            ig4.b bVar = (ig4.b) n1Var;
            this.f171209q.put(bVar.f270004d, (NetScenePayUElementQuery$PayUBankcardElement) getInput().getParcelable("key_card_element"));
            this.f171206n.a();
            this.f171210r.remove(bVar.f270004d);
            return true;
        }
        if ((n1Var instanceof ig4.a) && (i16 != 0 || i17 != 0)) {
            this.f171200e.setEncryptType(0);
        }
        return false;
    }
}
