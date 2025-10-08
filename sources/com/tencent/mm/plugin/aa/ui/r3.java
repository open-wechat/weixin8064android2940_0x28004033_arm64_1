package com.tencent.mm.plugin.aa.ui;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.ui.xa;
import wq4.fl4;

/* loaded from: classes7.dex */
public class r3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68572a;

    public r3(LaunchAAUI launchAAUI) {
        this.f68572a = launchAAUI;
    }

    @Override // a65.a
    public Object call(Object obj) throws Resources.NotFoundException {
        iz0.i iVar = (iz0.i) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "fetch operation data finish", null);
        if (iVar != null) {
            LaunchAAUI launchAAUI = this.f68572a;
            launchAAUI.W = iVar;
            if (!launchAAUI.Z6()) {
                launchAAUI.r7();
                launchAAUI.w7();
                launchAAUI.h7();
                launchAAUI.p7();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "initGroupSolitatireEntrance\uff0cis show :%s", Boolean.valueOf(launchAAUI.W.f275171e));
                iz0.i iVar2 = launchAAUI.W;
                if (iVar2 != null && iVar2.f275171e && !launchAAUI.Z6() && com.tencent.mm.storage.d3.E4(launchAAUI.f68325n)) {
                    launchAAUI.addTextOptionMenu(1, launchAAUI.getString(R.string.ga7), new n5(launchAAUI), null, xa.NORMAL);
                }
            }
            fl4 fl4Var = launchAAUI.W.f275170d;
            launchAAUI.J1.a();
            launchAAUI.J1.setBannerData(fl4Var);
        }
        return null;
    }
}
