package com.tencent.mm.plugin.teenmode.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import wq4.nh5;
import wq4.q76;

/* loaded from: classes6.dex */
public class SettingsTeenModeMainMiniProgram extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public WeImageView f162986e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageView f162987f;

    /* renamed from: g, reason: collision with root package name */
    public WeImageView f162988g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f162989h;

    /* renamed from: i, reason: collision with root package name */
    public int f162990i = 0;

    public final void K6() {
        TextView textView = (TextView) findViewById(R.id.o0e);
        TextView textView2 = (TextView) findViewById(R.id.o0i);
        TextView textView3 = (TextView) findViewById(R.id.o0g);
        textView.setContentDescription(getString(R.string.jsu));
        textView2.setContentDescription(getString(R.string.jrw));
        textView3.setContentDescription(getString(R.string.jrx));
        this.f162986e.setVisibility(8);
        this.f162987f.setVisibility(8);
        this.f162988g.setVisibility(8);
        this.f162989h.setVisibility(4);
        int i16 = this.f162990i;
        if (i16 == 0) {
            this.f162987f.setVisibility(0);
            this.f162989h.setVisibility(0);
            textView2.setContentDescription(getString(R.string.f49090js0) + getString(R.string.jrw));
        } else if (i16 == 1) {
            this.f162986e.setVisibility(0);
            textView.setContentDescription(getString(R.string.f49090js0) + getString(R.string.jsu));
        } else if (i16 == 2) {
            this.f162988g.setVisibility(0);
            textView3.setContentDescription(getString(R.string.f49090js0) + getString(R.string.jrx));
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SETTING_TEEN_MODE_MINI_PROGRAM_RANGE_INT_SYNC, Integer.valueOf(this.f162990i));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cma;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        this.f162986e = (WeImageView) findViewById(R.id.o0d);
        this.f162987f = (WeImageView) findViewById(R.id.o0h);
        this.f162988g = (WeImageView) findViewById(R.id.o0f);
        this.f162989h = (LinearLayout) findViewById(R.id.dgw);
        this.f162990i = ((l44.a0) bv4.n0.c(l44.a0.class)).Ob();
        K6();
        ((View) this.f162986e.getParent()).setOnClickListener(new j5(this));
        ((View) this.f162987f.getParent()).setOnClickListener(new k5(this));
        ((View) this.f162988g.getParent()).setOnClickListener(new l5(this));
        this.f162989h.setOnClickListener(new m5(this));
        setBackBtn(new n5(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        q76 q76Var = new q76();
        q76Var.f408092d = this.f162990i;
        if (((m44.t1) bv4.n0.c(m44.t1.class)).f302564h != null) {
            nh5 nh5Var = new nh5();
            q76Var.f408093e = nh5Var;
            nh5Var.d(((m44.t1) bv4.n0.c(m44.t1.class)).f302564h.getBytes());
        }
        q76Var.f408094f = ((m44.t1) bv4.n0.c(m44.t1.class)).f302565i;
        ((lv0.f) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Fa()).b(new s53.h0(225, q76Var));
        ((l44.a0) bv4.n0.c(l44.a0.class)).o7();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }
}
