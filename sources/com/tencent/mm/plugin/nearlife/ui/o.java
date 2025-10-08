package com.tencent.mm.plugin.nearlife.ui;

import com.tencent.mm.modelgeo.Addr;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class o implements o20.e {

    /* renamed from: a */
    public final /* synthetic */ CheckInLifeUI f143516a;

    public o(CheckInLifeUI checkInLifeUI) {
        this.f143516a = checkInLifeUI;
    }

    @Override // o20.e
    public void onLocationAddr(Addr addr) {
        m2.j("MicroMsg.CheckInLifeUI", "get info %s", addr.toString());
        CheckInLifeUI checkInLifeUI = this.f143516a;
        if (x8.K0(checkInLifeUI.f143424p0)) {
            String str = addr.f66776g;
            checkInLifeUI.f143424p0 = str;
            if (x8.K0(str) || !checkInLifeUI.f143427r1) {
                return;
            }
            checkInLifeUI.W.l(checkInLifeUI.f143424p0, addr.f66785s, addr.f66792z);
        }
    }
}
