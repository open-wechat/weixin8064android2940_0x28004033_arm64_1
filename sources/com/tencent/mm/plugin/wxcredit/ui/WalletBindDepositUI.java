package com.tencent.mm.plugin.wxcredit.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import lm4.a;
import lm4.b;
import tw4.e1;
import z95.p;

/* loaded from: classes10.dex */
public class WalletBindDepositUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public WalletFormView f178299e;

    /* renamed from: f, reason: collision with root package name */
    public WalletFormView f178300f;

    /* renamed from: g, reason: collision with root package name */
    public WalletFormView f178301g;

    /* renamed from: h, reason: collision with root package name */
    public Button f178302h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f178303i = true;

    /* renamed from: m, reason: collision with root package name */
    public ElementQuery f178304m = new ElementQuery();

    public final void L6() {
        if (x8.K0(this.f178304m.f169616e)) {
            this.f178301g.setText("");
            return;
        }
        if (2 == this.f178304m.f169626r) {
            this.f178301g.setText(this.f178304m.f169616e + " " + getString(R.string.kki));
            return;
        }
        this.f178301g.setText(this.f178304m.f169616e + " " + getString(R.string.kl8));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d4x;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.kgn);
        WalletFormView walletFormView = (WalletFormView) findViewById(R.id.f43775pb4);
        this.f178299e = walletFormView;
        p.a(walletFormView);
        this.f178301g = (WalletFormView) findViewById(R.id.pbk);
        WalletFormView walletFormView2 = (WalletFormView) findViewById(R.id.jms);
        this.f178300f = walletFormView2;
        p.f(this, walletFormView2);
        this.f178302h = (Button) findViewById(R.id.kao);
        setEditFocusListener(this.f178299e, 0, false);
        setEditFocusListener(this.f178300f, 0, false);
        this.f178301g.setOnClickListener(new a(this));
        this.f178302h.setOnClickListener(new b(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.WalletBindDepositUI", "onAcvityResult requestCode:" + i16, null);
        if (i17 == -1 && i16 == 1) {
            ElementQuery elementQuery = (ElementQuery) intent.getParcelableExtra("elemt_query");
            if (!elementQuery.b()) {
                e1.i(this, R.string.kgl, R.string.f46545yv);
            } else {
                this.f178304m = elementQuery;
                L6();
            }
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onSceneEnd(int r4, int r5, java.lang.String r6, com.tencent.mm.modelbase.n1 r7) {
        /*
            r3 = this;
            r6 = 0
            if (r4 != 0) goto L8b
            if (r5 != 0) goto L8b
            boolean r4 = r7 instanceof jf4.z
            if (r4 == 0) goto L8b
            jf4.z r7 = (jf4.z) r7
            com.tencent.mm.plugin.wallet_core.model.ElementQuery r4 = r7.f279763e
            if (r4 == 0) goto L8b
            boolean r4 = r4.b()
            r5 = 1
            r0 = 2131756318(0x7f10051e, float:1.914354E38)
            if (r4 != 0) goto L20
            r4 = 2131779294(0x7f105ede, float:1.919014E38)
            tw4.e1.i(r3, r4, r0)
            return r5
        L20:
            com.tencent.mm.plugin.wallet_core.model.ElementQuery r4 = r7.f279763e
            r3.f178304m = r4
            r3.L6()
            com.tencent.mm.plugin.wallet_core.model.ElementQuery r4 = r3.f178304m
            boolean r7 = r4.f169624p
            if (r7 == 0) goto L3a
            boolean r4 = r4.c()
            if (r4 == 0) goto L3a
            r4 = 2131779262(0x7f105ebe, float:1.9190076E38)
            tw4.e1.i(r3, r4, r0)
            return r5
        L3a:
            com.tencent.mm.wallet_core.h r4 = com.tencent.mm.wallet_core.a.g(r3)
            if (r4 == 0) goto L87
            com.tencent.mm.plugin.wallet_core.model.ElementQuery r7 = r3.f178304m
            int r7 = r7.I
            android.os.Bundle r1 = r4.f200444c
            java.lang.String r2 = "key_support_bankcard"
            boolean r1 = r1.containsKey(r2)
            if (r1 != 0) goto L4f
            goto L57
        L4f:
            android.os.Bundle r1 = r4.f200444c
            int r1 = r1.getInt(r2, r5)
            if (r1 != 0) goto L59
        L57:
            r6 = r5
            goto L5f
        L59:
            ht4.e0 r2 = com.tencent.mm.plugin.wallet_core.model.Bankcard.f169543t3
            r7 = r7 & r1
            if (r7 <= 0) goto L5f
            goto L57
        L5f:
            if (r6 != 0) goto L87
            boolean r4 = r4.r()
            r6 = 0
            java.lang.String r7 = "MicroMsg.WalletBindDepositUI"
            if (r4 == 0) goto L76
            java.lang.String r4 = "Overseas user try to bind domestic card!"
            com.tencent.mm.sdk.platformtools.m2.s(r7, r4, r6)
            r4 = 2131779185(0x7f105e71, float:1.918992E38)
            tw4.e1.i(r3, r4, r0)
            goto L81
        L76:
            java.lang.String r4 = "Domestic user try to bind international card!"
            com.tencent.mm.sdk.platformtools.m2.s(r7, r4, r6)
            r4 = 2131779184(0x7f105e70, float:1.9189918E38)
            tw4.e1.i(r3, r4, r0)
        L81:
            com.tencent.mm.wallet_core.ui.formview.WalletFormView r4 = r3.f178299e
            r4.d()
            return r5
        L87:
            r3.L6()
            return r5
        L8b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wxcredit.ui.WalletBindDepositUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):boolean");
    }
}
