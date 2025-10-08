package nt0;

import java.util.Map;

/* loaded from: classes6.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f314357d;

    public o(s sVar, Map map) {
        this.f314357d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map map = this.f314357d;
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".sysmsg.ClientCheckGetExtInfo.ReportContext"), 0);
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".sysmsg.ClientCheckGetExtInfo.Basic"), 0);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".sysmsg.ClientCheckGetExtInfo.Cellular"), 0) == 1;
        yo3.l lVar = yo3.l.INSTANCE;
        if (iO2 != 0) {
            lVar.S9(iO, 0, z16);
        } else {
            lVar.S9(iO, 1008, z16);
        }
    }
}
