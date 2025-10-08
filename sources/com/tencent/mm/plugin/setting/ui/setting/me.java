package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class me implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsHearingAidVolumeConfirmUI f151814d;

    public me(SettingsHearingAidVolumeConfirmUI settingsHearingAidVolumeConfirmUI) {
        this.f151814d = settingsHearingAidVolumeConfirmUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidVolumeConfirmUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsHearingAidVolumeConfirmUI settingsHearingAidVolumeConfirmUI = this.f151814d;
        if (!settingsHearingAidVolumeConfirmUI.f151089z5) {
            AppCompatActivity context = settingsHearingAidVolumeConfirmUI.getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.d(R.string.fl);
            b4Var.c();
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidVolumeConfirmUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (((up3.x) ((i90.y0) bv4.n0.c(i90.y0.class))).aa().getStreamVolume(3) != 0) {
            settingsHearingAidVolumeConfirmUI.L6();
            Intent intent = new Intent();
            intent.setClass(settingsHearingAidVolumeConfirmUI, SettingsHearingAidTestUI.class);
            intent.putExtra("audio_auto_play", settingsHearingAidVolumeConfirmUI.f151085p);
            intent.putExtra("audio_test_type", 2);
            settingsHearingAidVolumeConfirmUI.startActivityForResult(intent, settingsHearingAidVolumeConfirmUI.f151084o);
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidVolumeConfirmUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        TextView textView = settingsHearingAidVolumeConfirmUI.f151080h;
        if (textView == null) {
            kotlin.jvm.internal.o.o("tipsInfo");
            throw null;
        }
        Runnable runnable = settingsHearingAidVolumeConfirmUI.f151081i;
        textView.removeCallbacks(runnable);
        TextView textView2 = settingsHearingAidVolumeConfirmUI.f151080h;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("tipsInfo");
            throw null;
        }
        textView2.setText(settingsHearingAidVolumeConfirmUI.getString(R.string.nxe));
        TextView textView3 = settingsHearingAidVolumeConfirmUI.f151080h;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("tipsInfo");
            throw null;
        }
        textView3.setVisibility(0);
        TextView textView4 = settingsHearingAidVolumeConfirmUI.f151080h;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("tipsInfo");
            throw null;
        }
        textView4.postDelayed(runnable, 3000L);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidVolumeConfirmUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
