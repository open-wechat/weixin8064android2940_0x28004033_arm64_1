package wh0;

import com.tencent.mm.sdk.platformtools.d4;
import rd5.t0;

/* loaded from: classes11.dex */
public final class g implements d4 {

    /* renamed from: d */
    public final /* synthetic */ p f391956d;

    public g(p pVar) {
        this.f391956d = pVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        p pVar = this.f391956d;
        if (!pVar.R) {
            return true;
        }
        ((t0) t0.f344539d).h(new b(pVar), "MMXp2pWrapper-THREAD-POOL-TAG");
        return true;
    }
}
