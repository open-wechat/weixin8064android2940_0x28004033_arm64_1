package com.tencent.mm.plugin.teenmode.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import com.tencent.mm.ui.widget.MMClearEditText;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/teenmode/ui/TeenModeGuardianInfoUI;", "Lcom/tencent/mm/ui/MMWizardActivity;", "<init>", "()V", "plugin-teenmode_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class TeenModeGuardianInfoUI extends MMWizardActivity {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f162995h = 0;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f162996f = oh5.h.a(new s5(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f162997g = oh5.h.a(new r5(this));

    public static final void Q6(TeenModeGuardianInfoUI teenModeGuardianInfoUI, String str) {
        TextView textView = (TextView) teenModeGuardianInfoUI.findViewById(R.id.dhj);
        if (x8.K0(str)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cya;
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        Button button = (Button) findViewById(R.id.kao);
        button.setOnClickListener(new t5(this));
        TextView textView = (TextView) findViewById(R.id.f40666cu2);
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_teenmode_reset_password_optimize, false);
        if (zNa) {
            textView.setText(getResources().getString(R.string.jtd));
        }
        ScrollView scrollView = (ScrollView) findViewById(R.id.mcm);
        InputPanelLinearLayout inputPanelLinearLayout = (InputPanelLinearLayout) findViewById(R.id.hdf);
        inputPanelLinearLayout.a(new v5(button, this, inputPanelLinearLayout, scrollView));
        oh5.g gVar = this.f162996f;
        MMClearEditText[] mMClearEditTextArr = {(MMClearEditText) ((oh5.n) gVar).getValue(), (MMClearEditText) ((oh5.n) this.f162997g).getValue()};
        for (int i16 = 0; i16 < 2; i16++) {
            mMClearEditTextArr[i16].addTextChangedListener(new w5(button, this));
        }
        if (!zNa) {
            ((MMClearEditText) ((oh5.n) gVar).getValue()).requestFocus();
        }
        setBackBtn(new x5(this));
        ((m44.t1) bv4.n0.c(m44.t1.class)).m(12);
    }
}
