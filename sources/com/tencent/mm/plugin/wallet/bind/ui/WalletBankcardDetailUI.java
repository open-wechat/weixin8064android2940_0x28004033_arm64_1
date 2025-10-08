package com.tencent.mm.plugin.wallet.bind.ui;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import java.util.Collections;
import me4.f1;
import nt0.w1;
import rf4.x1;
import tw4.e1;

/* loaded from: classes10.dex */
public class WalletBankcardDetailUI extends WalletBaseUI {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f168522o = 0;

    /* renamed from: e, reason: collision with root package name */
    public Bankcard f168523e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f168524f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f168525g;

    /* renamed from: h, reason: collision with root package name */
    public View f168526h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f168527i;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f168528m;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout f168529n;

    public final void L6(boolean z16) {
        if (w1.J() || z16 || ((sg4.i) ((tg4.k) n0.c(tg4.k.class))).aa().f()) {
            getInput().putBoolean("offline_pay", false);
            com.tencent.mm.wallet_core.a.d(this, getInput());
        } else {
            r1.s0(0, 1);
            e1.k(this, R.string.kga, -1, R.string.kg_, R.string.kgb, true, new k(this), new l(this));
        }
    }

    public void M6(boolean z16) {
        if (!z16) {
            this.f168527i.setVisibility(8);
            this.f168528m.setVisibility(8);
            this.f168529n.setVisibility(0);
            return;
        }
        this.f168527i.setVisibility(8);
        this.f168528m.setVisibility(0);
        ((TextView) findViewById(R.id.pa6)).setOnClickListener(new f(this));
        TextView textView = (TextView) findViewById(R.id.pah);
        TextView textView2 = (TextView) findViewById(R.id.pai);
        TextView textView3 = (TextView) findViewById(R.id.paf);
        TextView textView4 = (TextView) findViewById(R.id.pag);
        textView.setText(r1.n(this.f168523e.field_onceQuotaKind, null));
        textView2.setText(r1.n(this.f168523e.field_onceQuotaVirtual, null));
        textView3.setText(r1.n(this.f168523e.field_dayQuotaKind, null));
        textView4.setText(r1.n(this.f168523e.field_dayQuotaVirtual, null));
        if (x8.K0(this.f168523e.field_repay_url)) {
            return;
        }
        this.f168525g.setVisibility(0);
        View view = this.f168526h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardDetailUI", "setDomesticView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardDetailUI", "setDomesticView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void N6() {
        this.f168527i.setVisibility(0);
        this.f168528m.setVisibility(8);
        ((TextView) findViewById(R.id.pa9)).setOnClickListener(new g(this));
        ((TextView) findViewById(R.id.pal)).setOnClickListener(new h(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d5h;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        Bankcard bankcard = (Bankcard) getInput().getParcelable("key_bankcard");
        this.f168523e = bankcard;
        if (bankcard == null) {
            return;
        }
        this.f168527i = (LinearLayout) findViewById(R.id.pa8);
        this.f168528m = (LinearLayout) findViewById(R.id.pae);
        this.f168529n = (LinearLayout) findViewById(R.id.pac);
        this.f168525g = (TextView) findViewById(R.id.paa);
        View viewFindViewById = findViewById(R.id.paj);
        this.f168526h = viewFindViewById;
        viewFindViewById.setOnClickListener(new e(this));
        Bankcard bankcard2 = this.f168523e;
        if (1 == bankcard2.field_bankcardState) {
            N6();
            return;
        }
        if (bankcard2.G0()) {
            M6(true);
            this.f168524f = (TextView) findViewById(R.id.pa7);
            x1 x1VarDa = f1.aa().da();
            String str = this.f168523e.field_bindSerial;
            x1VarDa.getClass();
            this.f168524f.setVisibility(8);
        } else {
            M6(false);
            this.f168524f = (TextView) findViewById(R.id.pab);
            x1 x1VarDa2 = f1.aa().da();
            String str2 = this.f168523e.field_bindSerial;
            x1VarDa2.getClass();
            this.f168524f.setVisibility(8);
        }
        addIconOptionMenu(0, R.raw.icons_outlined_more, new j(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addSceneEndListener(com.tencent.mm.plugin.appbrand.weishi.i.CTRL_INDEX);
        setMMTitle(R.string.kg9);
        initView();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, android.app.Activity
    public Dialog onCreateDialog(int i16) {
        e1.g(getContext(), getString(R.string.kfw), getResources().getStringArray(R.array.f34881am), "", new m(this));
        return null;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        removeSceneEndListener(com.tencent.mm.plugin.appbrand.weishi.i.CTRL_INDEX);
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            if (n1Var instanceof ke4.b) {
                TextView textView = this.f168524f;
                if (textView != null) {
                    textView.setVisibility(0);
                }
            } else if (n1Var instanceof ke4.a) {
                ke4.a aVar = (ke4.a) n1Var;
                m2.e("MicroMsg.WalletBankcardDetailUI", "NetSceneGetUnbindInfo succ and level = " + aVar.f288953d, null);
                int i18 = aVar.f288953d;
                if (i18 == 2 || i18 == 3) {
                    e1.F(this, aVar.f288954e, null, false, new n(this, i18));
                } else {
                    L6(false);
                }
            }
        } else if (n1Var instanceof ke4.a) {
            m2.e("MicroMsg.WalletBankcardDetailUI", "NetSceneGetUnbindInfo error", null);
            L6(false);
            return true;
        }
        return false;
    }
}
