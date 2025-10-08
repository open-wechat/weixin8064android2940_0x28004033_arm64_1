package rh;

import kotlin.jvm.internal.o;
import vi.j;

/* loaded from: classes11.dex */
public final class c extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f345920b;

    public c(d dVar) {
        this.f345920b = dVar;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        this.f345920b.f345922e = 0;
        d dVar = this.f345920b;
        Object obj = dVar.f345926i.f345919b.get(dVar.f345922e);
        o.f(obj, "config.delayMillis[delayIndex]");
        long jLongValue = ((Number) obj).longValue();
        this.f345920b.f345921d.removeCallbacksAndMessages(null);
        d dVar2 = this.f345920b;
        if (dVar2.f345927m) {
            i.f345935c.d(dVar2.f345925h);
            j.c("Matrix.TrimMemoryNotifier", "[" + this.f345920b.f345923f + "] trim immediately", new Object[0]);
        }
        d dVar3 = this.f345920b;
        dVar3.f345921d.postDelayed(dVar3, jLongValue);
        j.c("Matrix.TrimMemoryNotifier", "...[" + this.f345920b.f345923f + "] trim delay[" + (this.f345920b.f345922e + 1) + '/' + this.f345920b.f345926i.f345919b.size() + "] " + jLongValue, new Object[0]);
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        d dVar = this.f345920b;
        dVar.f345921d.removeCallbacks(dVar);
        this.f345920b.f345922e = 0;
    }
}
