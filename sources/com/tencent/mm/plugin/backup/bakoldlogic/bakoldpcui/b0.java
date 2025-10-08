package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.content.Intent;
import com.tencent.mm.ui.MMWizardActivity;

/* loaded from: classes14.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BakWaitingUI f87090d;

    public b0(BakWaitingUI bakWaitingUI) {
        this.f87090d = bakWaitingUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        BakWaitingUI bakWaitingUI = this.f87090d;
        int i16 = bakWaitingUI.f87084f;
        if (6 == i16 || 1 == i16) {
            Intent intent = new Intent(bakWaitingUI, (Class<?>) BakOperatingUI.class);
            intent.putExtra("cmd", bakWaitingUI.f87084f);
            MMWizardActivity.O6(bakWaitingUI, intent);
        }
    }
}
