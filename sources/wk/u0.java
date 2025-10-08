package wk;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class u0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f392671d;

    public u0(q0 q0Var) {
        this.f392671d = q0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        q0 q0Var = this.f392671d;
        m2.j("MicroMsg.SceneVoiceService", "onTimerExpired[%s]", q0Var.toString());
        q0.b(q0Var);
        return false;
    }

    public String toString() {
        return super.toString() + "|scenePusher";
    }
}
