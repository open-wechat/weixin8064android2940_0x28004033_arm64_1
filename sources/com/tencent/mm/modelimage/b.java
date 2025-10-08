package com.tencent.mm.modelimage;

import android.net.TrafficStats;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes7.dex */
public class b implements d4 {

    /* renamed from: d */
    public final /* synthetic */ d f66818d;

    public b(d dVar) {
        this.f66818d = dVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        d dVar = this.f66818d;
        long uidRxBytes = TrafficStats.getUidRxBytes(dVar.f66861m);
        long uidTxBytes = TrafficStats.getUidTxBytes(dVar.f66861m);
        long j16 = (uidRxBytes - dVar.f66859h) + (uidTxBytes - dVar.f66860i);
        long j17 = j16 / 1024;
        if (j16 <= 20480) {
            dVar.f66855d.sendEmptyMessage(1);
        } else {
            dVar.f66859h = uidRxBytes;
            dVar.f66860i = uidTxBytes;
            dVar.f66863o.c(1000L, 1000L);
        }
        return true;
    }
}
