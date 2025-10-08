package u64;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.ConcurrentLinkedDeque;

/* loaded from: classes13.dex */
public final /* synthetic */ class d extends kotlin.jvm.internal.m implements di5.l {
    public d(Object obj) {
        super(1, obj, r.class, "onFrameRender", "onFrameRender(J)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Number) obj).longValue();
        r rVar = (r) this.receiver;
        if (rVar.f370349d != null) {
            ConcurrentLinkedDeque concurrentLinkedDeque = rVar.f370356k;
            if (concurrentLinkedDeque.size() > 0 && ((v64.a) concurrentLinkedDeque.getFirst()).f379453j && rVar.f370370y != null) {
                ah0.v.V(new g(rVar));
            }
        }
        if (!rVar.f370371z && rVar.A > 0) {
            StringBuilder sb6 = new StringBuilder("first frame render cost:");
            long j16 = rVar.A;
            boolean z16 = x8.f182599a;
            sb6.append(SystemClock.elapsedRealtime() - j16);
            m2.j(rVar.f370352g, sb6.toString(), null);
            rVar.f370371z = true;
        }
        return oh5.f0.f319900a;
    }
}
