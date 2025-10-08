package p65;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.tav.player.Callback;
import java.util.ArrayList;
import tb4.e0;

/* loaded from: classes13.dex */
public final class f implements Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f325529a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f325530b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f325531c;

    public f(long j16, long j17, g gVar) {
        this.f325529a = j16;
        this.f325530b = j17;
        this.f325531c = gVar;
    }

    @Override // com.tencent.tav.player.Callback
    public final void call() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f325529a;
        r65.b.c("VideoCompositionPlayer", "seekTo:" + this.f325530b + " completed", new Object[0]);
        c cVar = this.f325531c.f325541j;
        if (cVar != null) {
            ArrayList arrayList = ((e0) cVar).f363085a.f363156q.f14176a;
            if (arrayList.size() < 50) {
                arrayList.add(Long.valueOf(jCurrentTimeMillis));
            }
            g0 g0Var = g0.INSTANCE;
            g0Var.z(1468L, 1L);
            g0Var.B(1468L, 2L, jCurrentTimeMillis);
            if (jCurrentTimeMillis <= 30) {
                g0Var.z(1468L, 4L);
                return;
            }
            if (jCurrentTimeMillis <= 100) {
                g0Var.z(1468L, 5L);
                return;
            }
            if (jCurrentTimeMillis <= 500) {
                g0Var.z(1468L, 6L);
            } else if (jCurrentTimeMillis <= 1000) {
                g0Var.z(1468L, 7L);
            } else {
                g0Var.z(1468L, 8L);
            }
        }
    }
}
