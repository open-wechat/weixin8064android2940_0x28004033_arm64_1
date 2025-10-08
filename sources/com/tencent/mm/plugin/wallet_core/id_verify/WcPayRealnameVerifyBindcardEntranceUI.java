package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class WcPayRealnameVerifyBindcardEntranceUI extends WalletBaseUI {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f169243i = 0;

    /* renamed from: e, reason: collision with root package name */
    public Button f169244e;

    /* renamed from: f, reason: collision with root package name */
    public Button f169245f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f169246g;

    /* renamed from: h, reason: collision with root package name */
    public final IListener f169247h = new IListener<WalletRealNameResultNotifyEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.wallet_core.id_verify.WcPayRealnameVerifyBindcardEntranceUI.1
        {
            this.__eventId = 323604482;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WcPayRealnameVerifyBindcardEntranceUI wcPayRealnameVerifyBindcardEntranceUI = WcPayRealnameVerifyBindcardEntranceUI.this;
            wcPayRealnameVerifyBindcardEntranceUI.f169247h.dead();
            int i16 = ((WalletRealNameResultNotifyEvent) iEvent).f52314g.f214693a;
            if (i16 != -1 && i16 != 0) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyBindcardEntranceUI", "WcPayRealnameVerifyBindcardEntranceUI finish", null);
            wcPayRealnameVerifyBindcardEntranceUI.finish();
            return false;
        }
    };

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d9a;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f169244e = (Button) findViewById(R.id.pps);
        this.f169245f = (Button) findViewById(R.id.ppt);
        this.f169246g = (TextView) findViewById(R.id.pql);
        String string = getInput().getString("realname_verify_process_add_bank_word");
        if (!x8.K0(string)) {
            this.f169246g.setText(string);
        }
        this.f169244e.setOnClickListener(new o1(this));
        this.f169245f.setOnClickListener(new p1(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyBindcardEntranceUI", "onActivityResult: %s, %s", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 != 1) {
            super.onActivityResult(i16, i17, intent);
            return;
        }
        if (i17 != -1 || intent == null || intent.getExtras() == null) {
            return;
        }
        getInput().putString("realname_verify_process_face_token", intent.getExtras().getString("token"));
        getProcess().o(this, 0, getInput());
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.f35335f));
        hideActionbarLine();
        setMMTitle("");
        initView();
        setBackBtn(new n1(this));
        this.f169247h.alive();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f169247h.dead();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }
}
