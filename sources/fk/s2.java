package fk;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes8.dex */
public class s2 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ q0 f230107d;

    /* renamed from: e */
    public final /* synthetic */ t2 f230108e;

    public s2(t2 t2Var, w2 w2Var, q0 q0Var) {
        this.f230108e = t2Var;
        this.f230107d = q0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        t2 t2Var = this.f230108e;
        t2Var.f230118p = jElapsedRealtimeNanos;
        ((a) this.f230107d.f230072b).h(t2Var, false);
        return false;
    }
}
