package f6;

import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
public class b implements Executor {

    /* renamed from: d */
    public final /* synthetic */ c f226057d;

    public b(c cVar) {
        this.f226057d = cVar;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f226057d.f226059b.post(runnable);
    }
}
