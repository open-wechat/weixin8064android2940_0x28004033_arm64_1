package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArtistUI f159899d;

    public m0(ArtistUI artistUI) {
        this.f159899d = artistUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.ArtistUI$2");
        ArtistUI artistUI = this.f159899d;
        if (ArtistUI.K6(artistUI) == null) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.ArtistUI$2");
            return;
        }
        com.tencent.mm.plugin.sns.model.l4.Na().o0();
        ArtistUI.K6(artistUI).notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.ArtistUI$2");
    }
}
