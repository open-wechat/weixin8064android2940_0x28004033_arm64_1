package com.tencent.mm.plugin.account.bind.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelsimple.w0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import qz0.a3;
import qz0.b3;
import qz0.c3;
import qz0.d3;
import qz0.g3;
import qz0.h3;
import qz0.i3;
import qz0.j3;
import qz0.k3;
import qz0.z2;
import rg0.j1;
import rj.v;
import rz0.e1;

/* loaded from: classes6.dex */
public class BindQQUI extends MMWizardActivity implements u0 {

    /* renamed from: i */
    public static final /* synthetic */ int f68831i = 0;

    /* renamed from: g */
    public r3 f68833g;

    /* renamed from: f */
    public int f68832f = 0;

    /* renamed from: h */
    public String f68834h = null;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.kh;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        long jLongValue = new v(x8.q1((Integer) j1.u().d().l(9, null))).longValue();
        if (jLongValue == 0) {
            setMMTitle(R.string.ai7);
            TextView textView = (TextView) findViewById(R.id.moe);
            textView.setVisibility(8);
            textView.setText(R.string.ai6);
            ((TextView) findViewById(R.id.mof)).setVisibility(8);
            Button button = (Button) findViewById(R.id.aik);
            button.setVisibility(0);
            button.setText(R.string.ai5);
            button.setOnClickListener(new c3(this));
            removeOptionMenu(1);
        } else {
            setMMTitle(R.string.ai4);
            TextView textView2 = (TextView) findViewById(R.id.moe);
            textView2.setVisibility(8);
            textView2.setText(R.string.ai2);
            TextView textView3 = (TextView) findViewById(R.id.mof);
            textView3.setVisibility(0);
            textView3.setText(getString(R.string.ai3) + jLongValue);
            Button button2 = (Button) findViewById(R.id.aik);
            button2.setVisibility(8);
            button2.setText(R.string.fv8);
            button2.setOnClickListener(new d3(this));
            addIconOptionMenu(1, R.raw.icons_outlined_more, new g3(this));
        }
        if (this.f68832f == 1) {
            addTextOptionMenu(0, getString(R.string.vm), new a3(this));
        } else {
            setBackBtn(new b3(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1 && i17 == -1) {
            m2.j("MicroMsg.BindQQUI", "summerunbind REQUEST_CODE_SET_PSW ok and start NetSceneCheckUnBind again qq", null);
            j1.d().g(new e1(1));
            this.f68833g = tw4.e1.P(this, getString(R.string.yv), getString(R.string.vx), true, true, new z2(this));
        }
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f68832f = getIntent().getIntExtra("bindqq_regbymobile", 0);
        j1.d().a(254, this);
        j1.d().a(255, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j1.d().s(254, this);
        j1.d().s(255, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        initView();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n1Var.getType();
        r3 r3Var = this.f68833g;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f68833g = null;
        }
        if (n1Var.getType() != 254) {
            if (n1Var.getType() == 255) {
                if (i17 == 0) {
                    MMWizardActivity.O6(this, new Intent(this, (Class<?>) StartUnbindQQ.class));
                    return;
                } else {
                    tw4.e1.B(getContext(), getString(R.string.j0f), null, getString(R.string.j0g), getString(R.string.j0e), true, new j3(this), new k3(this));
                    return;
                }
            }
            return;
        }
        if (i16 == 0 && i17 == 0) {
            String strK = ((e1) n1Var).K();
            this.f68834h = strK;
            if (strK != null && strK.length() > 0) {
                j1.u().d().w(102407, this.f68834h);
            }
            if (x8.K0(null)) {
                j1.d().g(new w0(2));
                return;
            } else {
                Intent intent = new Intent(this, (Class<?>) StartUnbindQQ.class);
                intent.putExtra("notice", (String) null);
                MMWizardActivity.O6(this, intent);
                return;
            }
        }
        r3 r3Var2 = this.f68833g;
        if (r3Var2 != null) {
            r3Var2.dismiss();
            this.f68833g = null;
        }
        if (i17 == -3) {
            tw4.e1.B(getContext(), getString(R.string.j0f), null, getString(R.string.j0g), getString(R.string.j0e), true, new h3(this), new i3(this));
            return;
        }
        if (i17 == -81) {
            tw4.e1.m(this, R.string.inw, R.string.yv, null);
            return;
        }
        if (i17 == -82) {
            tw4.e1.m(this, R.string.inx, R.string.yv, null);
            return;
        }
        if (i17 == -83) {
            tw4.e1.m(this, R.string.inu, R.string.yv, null);
            return;
        }
        if (i17 == -84) {
            tw4.e1.m(this, R.string.inv, R.string.yv, null);
        } else if (i17 == -85) {
            tw4.e1.m(this, R.string.int_res_0x7f10504d, R.string.yv, null);
        } else if (i17 == -86) {
            tw4.e1.m(this, R.string.iny, R.string.yv, null);
        }
    }
}
