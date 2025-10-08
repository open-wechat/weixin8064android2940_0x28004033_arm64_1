package sm3;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class t implements d4 {

    /* renamed from: d */
    public final /* synthetic */ x f357527d;

    public t(x xVar) {
        this.f357527d = xVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        m2.s("MicroMsg.Rtos.RtosWatchService", "require login but expire time", null);
        r rVar = this.f357527d.f357539g;
        if (rVar == null) {
            return false;
        }
        ((om3.e) rVar).a("", "");
        return false;
    }
}
