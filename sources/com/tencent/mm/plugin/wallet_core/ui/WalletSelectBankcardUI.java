package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.ui.base.MaxListView;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.ArrayList;
import java.util.List;

@tw4.a(19)
/* loaded from: classes10.dex */
public class WalletSelectBankcardUI extends WalletBaseUI {

    /* renamed from: e */
    public TextView f170056e;

    /* renamed from: f */
    public MaxListView f170057f;

    /* renamed from: g */
    public TextView f170058g;

    /* renamed from: h */
    public int f170059h = 0;

    /* renamed from: i */
    public String f170060i = null;

    /* renamed from: m */
    public boolean f170061m = true;

    /* renamed from: n */
    public String f170062n = null;

    /* renamed from: o */
    public List f170063o = null;

    public static void L6(WalletSelectBankcardUI walletSelectBankcardUI, Bankcard bankcard) {
        walletSelectBankcardUI.getInput().putParcelable("key_bankcard", bankcard);
        walletSelectBankcardUI.getNetController().d(new Object[0]);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d8a;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needConfirmFinish() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.kfr);
        this.f170059h = getInput().getInt("key_scene", 0);
        this.f170060i = getInput().getString("key_top_tips");
        this.f170061m = getInput().getBoolean("key_is_show_new_bankcard", true);
        this.f170062n = getInput().getString("bottom_tips");
        ArrayList parcelableArrayList = getInput().getParcelableArrayList("key_showing_bankcards");
        this.f170063o = parcelableArrayList;
        if (parcelableArrayList == null) {
            this.f170063o = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().h();
        }
        this.f170056e = (TextView) findViewById(R.id.ode);
        this.f170057f = (MaxListView) findViewById(R.id.aem);
        this.f170058g = (TextView) findViewById(R.id.avy);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f170060i)) {
            this.f170056e.setVisibility(8);
        } else {
            this.f170056e.setVisibility(0);
            this.f170056e.setText(this.f170060i);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f170062n)) {
            this.f170058g.setVisibility(8);
        } else {
            this.f170058g.setVisibility(0);
            this.f170058g.setText(this.f170062n);
        }
        if (this.f170059h == 0) {
            this.f170058g.setVisibility(0);
            b4 b4Var = new b4(this);
            b4Var.f170114d = new o8(this);
            String string = getString(R.string.kz0);
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(b4Var, string.length() - 14, string.length(), 33);
            this.f170058g.setText(spannableString);
            this.f170058g.setMovementMethod(LinkMovementMethod.getInstance());
        }
        this.f170057f.setAdapter((ListAdapter) new t8(this, null));
        this.f170057f.setOnItemClickListener(new r8(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }
}
