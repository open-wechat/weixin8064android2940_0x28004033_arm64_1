package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes13.dex */
public final class oe implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SettingsHearingAidVolumeConfirmUI f151877d;

    public oe(SettingsHearingAidVolumeConfirmUI settingsHearingAidVolumeConfirmUI) {
        this.f151877d = settingsHearingAidVolumeConfirmUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = SettingsHearingAidVolumeConfirmUI.f151076t;
        SettingsHearingAidVolumeConfirmUI settingsHearingAidVolumeConfirmUI = this.f151877d;
        settingsHearingAidVolumeConfirmUI.getClass();
        if (((up3.x) ((i90.y0) bv4.n0.c(i90.y0.class))).aa().getStreamVolume(3) == 0) {
            WeButton weButton = settingsHearingAidVolumeConfirmUI.f151077e;
            if (weButton == null) {
                kotlin.jvm.internal.o.o("mBtnStart");
                throw null;
            }
            weButton.setBackgroundResource(R.drawable.d3c);
            WeImageView weImageView = settingsHearingAidVolumeConfirmUI.f151078f;
            if (weImageView == null) {
                kotlin.jvm.internal.o.o("mBtnStartIcon");
                throw null;
            }
            weImageView.setIconColor(settingsHearingAidVolumeConfirmUI.getContext().getResources().getColor(R.color.FG_4));
        } else if (System.currentTimeMillis() - settingsHearingAidVolumeConfirmUI.f151088s > 5000) {
            if (fp.b.a()) {
                WeButton weButton2 = settingsHearingAidVolumeConfirmUI.f151077e;
                if (weButton2 == null) {
                    kotlin.jvm.internal.o.o("mBtnStart");
                    throw null;
                }
                weButton2.setBackgroundResource(R.drawable.d3e);
            } else {
                WeButton weButton3 = settingsHearingAidVolumeConfirmUI.f151077e;
                if (weButton3 == null) {
                    kotlin.jvm.internal.o.o("mBtnStart");
                    throw null;
                }
                weButton3.setBackgroundResource(R.drawable.d3d);
            }
            WeImageView weImageView2 = settingsHearingAidVolumeConfirmUI.f151078f;
            if (weImageView2 == null) {
                kotlin.jvm.internal.o.o("mBtnStartIcon");
                throw null;
            }
            weImageView2.setIconColor(settingsHearingAidVolumeConfirmUI.getContext().getResources().getColor(R.color.aby));
        }
        settingsHearingAidVolumeConfirmUI.f151082m.postDelayed(this, 20L);
    }
}
