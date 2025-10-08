package com.tencent.mm.plugin.teenmode.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;
import wq4.q76;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainEmoticon;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-teenmode_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class SettingsTeenModeMainEmoticon extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public WeImageView f162979e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageView f162980f;

    /* renamed from: g, reason: collision with root package name */
    public int f162981g;

    public final void K6() {
        TextView textView = (TextView) findViewById(R.id.o0g);
        TextView textView2 = (TextView) findViewById(R.id.qgr);
        textView.setContentDescription(getString(R.string.jsy));
        textView2.setContentDescription(getString(R.string.ls9));
        WeImageView weImageView = this.f162979e;
        if (weImageView != null) {
            weImageView.setVisibility(8);
        }
        WeImageView weImageView2 = this.f162980f;
        if (weImageView2 != null) {
            weImageView2.setVisibility(8);
        }
        int i16 = this.f162981g;
        if (i16 == 0) {
            WeImageView weImageView3 = this.f162980f;
            if (weImageView3 != null) {
                weImageView3.setVisibility(0);
            }
            textView2.setContentDescription(getString(R.string.f49090js0) + getString(R.string.ls9));
        } else if (i16 == 2) {
            WeImageView weImageView4 = this.f162979e;
            if (weImageView4 != null) {
                weImageView4.setVisibility(0);
            }
            textView.setContentDescription(getString(R.string.f49090js0) + getString(R.string.jsy));
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SETTING_TEEN_MODE_EMOTICON_RANGE_INT_SYNC, Integer.valueOf(this.f162981g));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.did;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        View viewFindViewById = findViewById(R.id.qgq);
        this.f162980f = viewFindViewById instanceof WeImageView ? (WeImageView) viewFindViewById : null;
        View viewFindViewById2 = findViewById(R.id.o0f);
        this.f162979e = viewFindViewById2 instanceof WeImageView ? (WeImageView) viewFindViewById2 : null;
        this.f162981g = ((l44.a0) bv4.n0.c(l44.a0.class)).De();
        K6();
        WeImageView weImageView = this.f162980f;
        Object parent = weImageView != null ? weImageView.getParent() : null;
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            view.setOnClickListener(new z4(this));
        }
        WeImageView weImageView2 = this.f162979e;
        Object parent2 = weImageView2 != null ? weImageView2.getParent() : null;
        View view2 = parent2 instanceof View ? (View) parent2 : null;
        if (view2 != null) {
            view2.setOnClickListener(new a5(this));
        }
        setBackBtn(new b5(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        q76 q76Var = new q76();
        q76Var.f408092d = this.f162981g;
        q76Var.f408094f = ((m44.t1) bv4.n0.c(m44.t1.class)).f302565i;
        ((lv0.f) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Fa()).b(new s53.h0(x61.b0.CTRL_INDEX, q76Var));
        ((l44.a0) bv4.n0.c(l44.a0.class)).o7();
    }
}
