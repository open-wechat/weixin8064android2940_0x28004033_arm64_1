package com.tencent.mm.plugin.wallet_core.id_verify;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class WcPayRealnameVerifySuccessUI extends WalletBaseUI {

    /* renamed from: e */
    public Button f169290e;

    /* renamed from: f */
    public Button f169291f;

    /* renamed from: g */
    public TextView f169292g;

    /* renamed from: h */
    public TextView f169293h;

    /* renamed from: i */
    public ImageView f169294i;

    /* renamed from: m */
    public TextView f169295m;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d9f;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.f));
        hideActionbarLine();
        showHomeBtn(false);
        setMMTitle("");
        this.f169292g = (TextView) findViewById(R.id.pqj);
        this.f169293h = (TextView) findViewById(R.id.pqi);
        this.f169294i = (ImageView) findViewById(R.id.pqk);
        this.f169290e = (Button) findViewById(R.id.pqg);
        this.f169291f = (Button) findViewById(R.id.pqh);
        this.f169295m = (TextView) findViewById(R.id.pqf);
        int i16 = getInput().getInt("realname_verify_process_finish_err_jump");
        int i17 = getInput().getInt("realname_verify_process_finish_passport_page_style");
        if (i16 == 1) {
            this.f169290e.setVisibility(0);
            this.f169291f.setVisibility(0);
            this.f169294i.setImageDrawable(gk.e(getContext(), R.raw.icons_outlined_error1, getResources().getColor(R.color.Red_100)));
            String string = getInput().getString("realname_verify_process_finish_page");
            if (!x8.K0(string)) {
                this.f169290e.setText(string);
            }
            this.f169291f.setText(R.string.sg);
            this.f169290e.setOnClickListener(new y3(this));
            this.f169291f.setOnClickListener(new z3(this));
        } else if (i17 == 1) {
            this.f169294i.setVisibility(8);
            this.f169290e.setVisibility(0);
            this.f169291f.setVisibility(0);
            String string2 = getInput().getString("realname_verify_process_finish_confirm_btn_title");
            String string3 = getInput().getString("realname_verify_process_finish_cancel_btn_title");
            if (!x8.K0(string2)) {
                this.f169290e.setText(string2);
            }
            if (!x8.K0(string3)) {
                this.f169291f.setText(string3);
            }
            this.f169290e.setOnClickListener(new c4(this));
            this.f169291f.setOnClickListener(new d4(this));
        } else {
            this.f169290e.setVisibility(8);
            this.f169291f.setVisibility(0);
            this.f169294i.setImageResource(R.raw.realname_done);
            String string4 = getInput().getString("realname_verify_process_finish_page");
            if (!x8.K0(string4)) {
                this.f169291f.setText(string4);
            }
            this.f169291f.setOnClickListener(new a4(this));
        }
        String string5 = getInput().getString("realname_verify_process_finish_title");
        String string6 = getInput().getString("realname_verify_process_finish_desc");
        if (!x8.K0(string5)) {
            this.f169292g.setText(string5);
        }
        if (!x8.K0(string6)) {
            this.f169293h.setText(string6);
            this.f169293h.setVisibility(0);
        }
        String string7 = getInput().getString("realname_verify_process_finish_bottom_wording");
        if (x8.K0(string7)) {
            this.f169295m.setVisibility(8);
        } else {
            this.f169295m.setVisibility(0);
            com.tencent.mm.wallet_core.ui.r1.y0(this.f169295m, string7, 0, string7.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new w3(this), true), getContext());
        }
        setBackBtn(new x3(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }
}
