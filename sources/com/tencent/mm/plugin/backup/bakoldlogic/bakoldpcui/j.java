package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMWizardActivity;

/* loaded from: classes14.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f87106d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BakOperatingUI f87107e;

    public j(BakOperatingUI bakOperatingUI, int i16) {
        this.f87107e = bakOperatingUI;
        this.f87106d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f87106d;
        m2.j("MicroMsg.BakOperatingUI", "BakOperatingUI onCloseSocket, %d", Integer.valueOf(i16));
        BakOperatingUI bakOperatingUI = this.f87107e;
        if (i16 != 15) {
            MMWizardActivity.O6(bakOperatingUI, new Intent(bakOperatingUI, (Class<?>) BakConnErrorUI.class));
        } else {
            int i17 = BakOperatingUI.f87067s;
            bakOperatingUI.N6(1);
        }
    }
}
