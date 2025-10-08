package com.tencent.mm.plugin.account.bind.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMWizardActivity;
import dr.h0;
import qz0.m1;
import rg0.j1;
import rz0.p0;
import ur.d;
import vr.v1;

/* loaded from: classes7.dex */
public class BindMContactStatusUI extends MMWizardActivity {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f68750m = 0;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f68751f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f68752g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f68753h;

    /* renamed from: i, reason: collision with root package name */
    public Button f68754i;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44305kd;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f68751f = (ImageView) findViewById(R.id.f40098ai2);
        this.f68752g = (TextView) findViewById(R.id.f40096ai0);
        this.f68753h = (TextView) findViewById(R.id.ahy);
        this.f68754i = (Button) findViewById(R.id.f40097ai1);
        if (p0.b() == h0.SUCC) {
            this.f68751f.setImageResource(R.raw.mobile_binded_icon);
            String str = (String) j1.u().d().l(6, null);
            if (str == null || str.equals("")) {
                str = (String) j1.u().d().l(4097, null);
            }
            this.f68753h.setText(getString(R.string.agz));
            this.f68752g.setText(getString(R.string.ahl, str));
        } else {
            this.f68751f.setImageResource(R.raw.mobile_unbind_icon);
            this.f68753h.setText(R.string.ah_);
            this.f68752g.setText(R.string.ah_);
            this.f68753h.setVisibility(8);
        }
        this.f68754i.setOnClickListener(new m1(this));
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.f46704ah3);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        if (!getIntent().getBooleanExtra("intent_back_launcherui", false)) {
            N6(1);
            return true;
        }
        Intent intent = new Intent();
        intent.addFlags(67108864);
        ((d) ((v1) n0.c(v1.class))).f375172d.r(intent, this);
        return true;
    }
}
