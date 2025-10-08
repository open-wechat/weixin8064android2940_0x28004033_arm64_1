package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ky4;
import wq4.t86;

/* loaded from: classes8.dex */
public class WalletLqtBalanceAutoTransferUI extends WalletBaseUI {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f167903u = 0;

    /* renamed from: e, reason: collision with root package name */
    public MMSwitchBtn f167904e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f167905f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f167906g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f167907h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f167908i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f167909m;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout f167910n;

    /* renamed from: o, reason: collision with root package name */
    public View f167911o;

    /* renamed from: p, reason: collision with root package name */
    public int f167912p;

    /* renamed from: q, reason: collision with root package name */
    public t86 f167913q;

    /* renamed from: r, reason: collision with root package name */
    public ky4 f167914r;

    /* renamed from: s, reason: collision with root package name */
    public String f167915s;

    /* renamed from: t, reason: collision with root package name */
    public View f167916t;

    public final void L6() {
        this.f167910n.setVisibility(8);
        View view = this.f167911o;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtBalanceAutoTransferUI", "hideTimeLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtBalanceAutoTransferUI", "hideTimeLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final String M6(t86 t86Var, int i16) {
        DecimalFormat decimalFormat = new DecimalFormat("00");
        return getString(i16, decimalFormat.format(t86Var.f410587d / 60), decimalFormat.format(t86Var.f410588e / 60));
    }

    public final void N6() {
        this.f167904e.setCheck(true);
        View view = this.f167916t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtBalanceAutoTransferUI", "setAccountChecked", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtBalanceAutoTransferUI", "setAccountChecked", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        P6();
    }

    public final void O6() {
        this.f167904e.setCheck(false);
        View view = this.f167916t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtBalanceAutoTransferUI", "setAccountUnChecked", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtBalanceAutoTransferUI", "setAccountUnChecked", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        L6();
    }

    public final void P6() {
        this.f167910n.setVisibility(0);
        View view = this.f167911o;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtBalanceAutoTransferUI", "showTimeLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtBalanceAutoTransferUI", "showTimeLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bt8;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f167904e = (MMSwitchBtn) findViewById(R.id.f41936hz0);
        this.f167908i = (TextView) findViewById(R.id.hz9);
        this.f167909m = (TextView) findViewById(R.id.f41940hz4);
        this.f167907h = (TextView) findViewById(R.id.hz6);
        this.f167910n = (LinearLayout) findViewById(R.id.hz7);
        this.f167911o = findViewById(R.id.f41939hz3);
        this.f167905f = (TextView) findViewById(R.id.f41938hz2);
        this.f167906g = (TextView) findViewById(R.id.hz8);
        this.f167916t = findViewById(R.id.hz5);
        this.f167904e.setSwitchListener(new v(this));
        this.f167910n.setOnClickListener(new w(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtBalanceAutoTransferUI", "on activity result: %s, %s", Integer.valueOf(i16), Integer.valueOf(i17));
        String stringExtra = intent != null ? intent.getStringExtra("encrypt_pwd") : "";
        if (i16 == 16) {
            if (i17 != -1) {
                O6();
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtBalanceAutoTransferUI", "do open", null);
                new com.tencent.mm.plugin.wallet.balance.model.lqt.d(stringExtra).j().s(new b0(this, com.tencent.mm.wallet_core.ui.b2.e(getContext(), false, false, null)));
                return;
            }
        }
        if (i16 != 32) {
            super.onActivityResult(i16, i17, intent);
        } else if (i17 != -1) {
            N6();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtBalanceAutoTransferUI", "do close", null);
            new com.tencent.mm.plugin.wallet.balance.model.lqt.b(stringExtra).j().s(new c0(this, com.tencent.mm.wallet_core.ui.b2.e(getContext(), false, false, null)));
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        initView();
        setActionbarColor(getResources().getColor(R.color.aaw));
        hideActionbarLine();
        if (getIntent().getIntExtra("show_open_toast", 0) == 1) {
            co.a.makeText(this, R.string.koo, 0).show();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtBalanceAutoTransferUI", "do qry setting", null);
        new com.tencent.mm.plugin.wallet.balance.model.lqt.e().j().s(new a0(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }
}
