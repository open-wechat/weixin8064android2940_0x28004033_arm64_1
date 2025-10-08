package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public final class qp implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsHearingAidTestEnvironmentUI f151945d;

    public qp(SettingsHearingAidTestEnvironmentUI settingsHearingAidTestEnvironmentUI) {
        this.f151945d = settingsHearingAidTestEnvironmentUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestEnvironmentUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsHearingAidTestEnvironmentUI settingsHearingAidTestEnvironmentUI = this.f151945d;
        if (!settingsHearingAidTestEnvironmentUI.A5) {
            AppCompatActivity context = settingsHearingAidTestEnvironmentUI.getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.d(R.string.fm);
            b4Var.c();
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestEnvironmentUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (lp3.t.f299149a.b()) {
            SettingsHearingAidTestEnvironmentUI.K6(settingsHearingAidTestEnvironmentUI);
        } else {
            AppCompatActivity context2 = settingsHearingAidTestEnvironmentUI.getContext();
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(context2);
            b4Var2.f198353c = settingsHearingAidTestEnvironmentUI.getString(R.string.nwl);
            b4Var2.f198357g = 2;
            new Handler(Looper.getMainLooper()).postDelayed(new pp(b4Var2.c(), settingsHearingAidTestEnvironmentUI), 5000L);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestEnvironmentUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
