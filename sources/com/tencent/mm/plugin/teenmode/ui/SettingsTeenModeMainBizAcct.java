package com.tencent.mm.plugin.teenmode.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import wq4.nh5;
import wq4.r76;

/* loaded from: classes7.dex */
public class SettingsTeenModeMainBizAcct extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public WeImageView f162974e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageView f162975f;

    /* renamed from: g, reason: collision with root package name */
    public WeImageView f162976g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f162977h;

    /* renamed from: i, reason: collision with root package name */
    public int f162978i = 0;

    public final void K6() {
        TextView textView = (TextView) findViewById(R.id.o0e);
        TextView textView2 = (TextView) findViewById(R.id.o0i);
        TextView textView3 = (TextView) findViewById(R.id.o0g);
        textView.setContentDescription(getString(R.string.jsu));
        textView2.setContentDescription(getString(R.string.f49091js1));
        textView3.setContentDescription(getString(R.string.jsy));
        this.f162974e.setVisibility(8);
        this.f162975f.setVisibility(8);
        this.f162976g.setVisibility(8);
        this.f162977h.setVisibility(4);
        int i16 = this.f162978i;
        if (i16 == 0) {
            this.f162975f.setVisibility(0);
            this.f162977h.setVisibility(0);
            textView2.setContentDescription(getString(R.string.f49090js0) + getString(R.string.f49091js1));
        } else if (i16 == 1) {
            this.f162974e.setVisibility(0);
            textView.setContentDescription(getString(R.string.f49090js0) + getString(R.string.jsu));
        } else if (i16 == 2) {
            this.f162976g.setVisibility(0);
            textView3.setContentDescription(getString(R.string.f49090js0) + getString(R.string.jsy));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsTeenModeMainBizAcct", "doSaveConfig: %s", Integer.valueOf(this.f162978i));
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SETTING_TEEN_MODE_BIZ_ACCT_RANGE_INT_SYNC, Integer.valueOf(this.f162978i));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cm9;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        this.f162974e = (WeImageView) findViewById(R.id.o0d);
        this.f162975f = (WeImageView) findViewById(R.id.o0h);
        this.f162976g = (WeImageView) findViewById(R.id.o0f);
        this.f162977h = (LinearLayout) findViewById(R.id.dgw);
        this.f162978i = ((l44.a0) bv4.n0.c(l44.a0.class)).D3();
        K6();
        ((View) this.f162974e.getParent()).setOnClickListener(new u4(this));
        ((View) this.f162975f.getParent()).setOnClickListener(new v4(this));
        ((View) this.f162976g.getParent()).setOnClickListener(new w4(this));
        this.f162977h.setOnClickListener(new x4(this));
        setBackBtn(new y4(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        r76 r76Var = new r76();
        r76Var.f408834d = this.f162978i;
        if (((m44.t1) bv4.n0.c(m44.t1.class)).f302564h != null) {
            nh5 nh5Var = new nh5();
            r76Var.f408835e = nh5Var;
            nh5Var.d(((m44.t1) bv4.n0.c(m44.t1.class)).f302564h.getBytes());
        }
        r76Var.f408836f = ((m44.t1) bv4.n0.c(m44.t1.class)).f302565i;
        ((lv0.f) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Fa()).b(new s53.h0(224, r76Var));
        ((l44.a0) bv4.n0.c(l44.a0.class)).o7();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }
}
