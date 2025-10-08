package ho1;

import com.tencent.wcdb.support.CancellationSignal;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes10.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f263714d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jo1.f f263715e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f263716f;

    public q(CancellationSignal cancellationSignal, jo1.f fVar, v vVar) {
        this.f263714d = cancellationSignal;
        this.f263715e = fVar;
        this.f263716f = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException {
        v vVar = this.f263716f;
        oh5.f0 f0Var = oh5.f0.f319900a;
        jo1.f fVar = this.f263715e;
        try {
            p53.n1.g(p53.o1.f324448a, this.f263714d, 0, 2, null);
        } finally {
            fVar.a(f0Var);
            v.d(vVar, true, false, 2, null);
        }
    }
}
