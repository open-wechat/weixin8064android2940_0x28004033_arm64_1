package b13;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class d0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f10987d;

    public d0(m0 m0Var) {
        this.f10987d = m0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        m2.j("MicroMsg.TalkMgr", "onSeizeMicSuccess expired to execute", null);
        this.f10987d.b();
        return false;
    }
}
