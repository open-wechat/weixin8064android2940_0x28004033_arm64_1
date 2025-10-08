package q24;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class z implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f332734d;

    public z(a0 a0Var) {
        this.f332734d = a0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        try {
            a0.a(this.f332734d);
        } catch (Exception e16) {
            m2.n("MicroMsg.VoiceRemindService", e16, "", new Object[0]);
        }
        return false;
    }
}
