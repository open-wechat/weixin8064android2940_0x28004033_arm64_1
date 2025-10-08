package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.content.Intent;
import com.tencent.mm.ui.MMWizardActivity;

/* loaded from: classes14.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BakOperatingUI f87118d;

    public t(BakOperatingUI bakOperatingUI) {
        this.f87118d = bakOperatingUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        BakOperatingUI bakOperatingUI = this.f87118d;
        int i16 = bakOperatingUI.f87068f;
        if (6 == i16) {
            bakOperatingUI.f87074o.post(new s(this));
        } else if (1 == i16) {
            Intent intent = new Intent(bakOperatingUI, (Class<?>) BakFinishUI.class);
            intent.putExtra("cmd", bakOperatingUI.f87068f);
            MMWizardActivity.O6(bakOperatingUI, intent);
        }
    }
}
