package com.tencent.mm.plugin.traceroute.ui;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes11.dex */
public class q implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NetworkDiagnoseUI f165358d;

    public q(NetworkDiagnoseUI networkDiagnoseUI) {
        this.f165358d = networkDiagnoseUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        NetworkDiagnoseUI networkDiagnoseUI = this.f165358d;
        int i16 = networkDiagnoseUI.f165335e + 1;
        networkDiagnoseUI.f165336f = i16;
        networkDiagnoseUI.f165335e = i16;
        if (i16 < 100) {
            networkDiagnoseUI.f165338h.setProgress(i16);
            return true;
        }
        networkDiagnoseUI.f165338h.setProgress(100);
        return false;
    }
}
