package b13;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class e0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f11000d;

    public e0(m0 m0Var) {
        this.f11000d = m0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        m2.j("MicroMsg.TalkMgr", "seizeMicTimer reach", null);
        m0 m0Var = this.f11000d;
        if (m0Var.f11030p != 5) {
            return false;
        }
        m0Var.f11030p = 3;
        ((u34.f0) m0Var.f11036v).s();
        m0Var.f11038x.c(100L, 100L);
        return false;
    }
}
