package sm3;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class k implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f357505d;

    public k(l lVar) {
        this.f357505d = lVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        l lVar = this.f357505d;
        if (lVar.f357517r > 50) {
            m2.s("MicroMsg.Rtos.RtosServiceImpl", "start service so much frequently, clear bind info", null);
            lVar.ma(18);
            lVar.fa();
        }
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "reset start service count", null);
        lVar.f357517r = 0;
        return false;
    }
}
