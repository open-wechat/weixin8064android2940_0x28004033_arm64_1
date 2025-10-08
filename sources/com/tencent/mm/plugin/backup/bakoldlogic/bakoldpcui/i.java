package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.content.Intent;
import com.tencent.mm.ui.MMWizardActivity;

/* loaded from: classes14.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BakFinishUI f87105d;

    public i(BakFinishUI bakFinishUI) {
        this.f87105d = bakFinishUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        BakFinishUI bakFinishUI = this.f87105d;
        MMWizardActivity.O6(bakFinishUI, new Intent(bakFinishUI, (Class<?>) BakConnErrorUI.class));
    }
}
