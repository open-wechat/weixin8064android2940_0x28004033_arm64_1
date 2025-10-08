package h21;

import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes8.dex */
public class d4 implements e65.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ConcurrentLinkedQueue f258146a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f258147b;

    public d4(e4 e4Var, ConcurrentLinkedQueue concurrentLinkedQueue, Runnable runnable) {
        this.f258146a = concurrentLinkedQueue;
        this.f258147b = runnable;
    }

    @Override // e65.f
    public void a(Object obj) {
        this.f258146a.addAll((List) obj);
        this.f258147b.run();
    }
}
