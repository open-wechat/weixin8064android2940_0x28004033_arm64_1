package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.content.Intent;
import com.tencent.mm.ui.MMWizardActivity;

/* loaded from: classes14.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BakOperatingUI f87119d;

    public u(BakOperatingUI bakOperatingUI) {
        this.f87119d = bakOperatingUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        BakOperatingUI bakOperatingUI = this.f87119d;
        Intent intent = new Intent(bakOperatingUI, (Class<?>) BakFinishUI.class);
        intent.putExtra("cmd", bakOperatingUI.f87068f);
        MMWizardActivity.O6(bakOperatingUI, intent);
    }
}
