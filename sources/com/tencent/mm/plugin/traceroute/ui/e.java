package com.tencent.mm.plugin.traceroute.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.l2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import tw4.e1;

/* loaded from: classes10.dex */
public class e implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ NetworkDiagnoseAllInOneUI f165348d;

    public e(NetworkDiagnoseAllInOneUI networkDiagnoseAllInOneUI) {
        this.f165348d = networkDiagnoseAllInOneUI;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        String str;
        m2.j("MicroMsg.NetworkDiagnoseAllInOneUI", "get location, isOK:%b", Boolean.valueOf(z16));
        NetworkDiagnoseAllInOneUI networkDiagnoseAllInOneUI = this.f165348d;
        ru0.e eVar = networkDiagnoseAllInOneUI.f165323v;
        if (eVar != null) {
            ((ru0.p) eVar).k(networkDiagnoseAllInOneUI.f165324w);
        }
        x3.h(new c(this));
        String str2 = networkDiagnoseAllInOneUI.f165318q;
        if (z16) {
            str = (String.valueOf(f17) + "-" + String.valueOf(f16)) + "," + networkDiagnoseAllInOneUI.f165318q;
        } else {
            if (!networkDiagnoseAllInOneUI.f165326y && !l2.a()) {
                NetworkDiagnoseAllInOneUI networkDiagnoseAllInOneUI2 = this.f165348d;
                networkDiagnoseAllInOneUI2.f165326y = true;
                e1.B(networkDiagnoseAllInOneUI2, networkDiagnoseAllInOneUI2.getString(R.string.fs_), networkDiagnoseAllInOneUI.getString(R.string.yv), networkDiagnoseAllInOneUI.getString(R.string.g6z), networkDiagnoseAllInOneUI.getString(R.string.sg), false, new d(this), null);
            }
            m2.e("MicroMsg.NetworkDiagnoseAllInOneUI", "get geolocation fail", null);
            str = "," + networkDiagnoseAllInOneUI.f165318q;
        }
        g0.INSTANCE.kvStat(14533, str);
        return false;
    }
}
