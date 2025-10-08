package bl;

import com.tencent.mm.sdk.platformtools.m2;
import de5.h;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import wk.h0;

/* loaded from: classes13.dex */
public final class e implements h, de5.d {

    /* renamed from: d, reason: collision with root package name */
    public Future f16894d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f16895e;

    public e(f fVar, d dVar) {
        this.f16895e = fVar;
    }

    @Override // de5.d
    public void f(Future future) {
        this.f16894d = future;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "SilkWriter_run";
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar;
        boolean z16;
        int i16;
        m2.j("MicroMsg.SilkWriter", "Silk Thread start run", null);
        while (true) {
            synchronized (this.f16895e) {
                fVar = this.f16895e;
                z16 = fVar.f16898b;
            }
            ((ArrayBlockingQueue) fVar.f16897a).size();
            if (z16 && this.f16895e.f16897a.isEmpty()) {
                return;
            }
            try {
                h0 h0Var = (h0) ((ArrayBlockingQueue) this.f16895e.f16897a).poll(200L, TimeUnit.MILLISECONDS);
                if (h0Var == null) {
                    m2.j("MicroMsg.SilkWriter", "poll byte null file:" + this.f16895e.f16899c, null);
                } else {
                    int size = ((ArrayBlockingQueue) this.f16895e.f16897a).size();
                    if (size > 10 || z16) {
                        m2.s("MicroMsg.SilkWriter", "speed up silkcodec queue:" + size + " stop:" + z16, null);
                        i16 = 0;
                    } else {
                        i16 = 1;
                    }
                    a aVar = f.f16896o;
                    this.f16895e.a(h0Var, (aVar.f16889a < 10 || aVar.f16890b <= 240) ? i16 : 0);
                }
            } catch (InterruptedException unused) {
                m2.j("MicroMsg.SilkWriter", "ThreadAmr poll null", null);
            }
        }
    }
}
