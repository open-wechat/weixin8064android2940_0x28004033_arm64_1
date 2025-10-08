package sm3;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class e implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f357499d;

    public e(l lVar) {
        this.f357499d = lVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        l lVar = this.f357499d;
        if (!lVar.f357516q) {
            int i16 = lVar.f357510h;
            if (i16 >= 10) {
                lVar.f357510h = 0;
                m2.s("MicroMsg.Rtos.RtosServiceImpl", "bind service expire three times, abandon and clear bind info", null);
                lVar.ma(17);
                lVar.fa();
            } else {
                lVar.f357510h = i16 + 1;
                m2.s("MicroMsg.Rtos.RtosServiceImpl", "bind service expire, try start service again, retry times = " + lVar.f357510h, null);
                lVar.ma(16);
                lVar.Ba(null);
            }
        }
        return false;
    }
}
