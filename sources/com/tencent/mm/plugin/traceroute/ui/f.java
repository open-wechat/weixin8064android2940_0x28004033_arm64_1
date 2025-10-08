package com.tencent.mm.plugin.traceroute.ui;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes10.dex */
public class f implements d4 {

    /* renamed from: d */
    public final /* synthetic */ NetworkDiagnoseAllInOneUI f165349d;

    public f(NetworkDiagnoseAllInOneUI networkDiagnoseAllInOneUI) {
        this.f165349d = networkDiagnoseAllInOneUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        NetworkDiagnoseAllInOneUI networkDiagnoseAllInOneUI = this.f165349d;
        networkDiagnoseAllInOneUI.f165317p++;
        int i16 = networkDiagnoseAllInOneUI.f165317p;
        if (i16 > 99) {
            return false;
        }
        if (networkDiagnoseAllInOneUI.f165309e == 1) {
            networkDiagnoseAllInOneUI.f165314m.setText(networkDiagnoseAllInOneUI.getString(R.string.bpi, Integer.valueOf(i16)));
        }
        return true;
    }
}
