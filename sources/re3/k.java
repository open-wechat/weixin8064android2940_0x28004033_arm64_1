package re3;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import rd5.n;

/* loaded from: classes11.dex */
public final class k implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f344650a;

    public k(l lVar) {
        this.f344650a = lVar;
    }

    @Override // rd5.n
    public void a(Thread thread, String name, long j16) {
        o.g(thread, "thread");
        o.g(name, "name");
        m2.j("ThreadPool.Profiler", "[onInterrupt] name=" + name + " id=" + j16, null);
    }

    @Override // rd5.n
    public void b(Thread thread, String name, long j16) {
        o.g(thread, "thread");
        o.g(name, "name");
        m2.j("ThreadPool.Profiler", "[onThreadExit] name=" + name + " id=" + j16, null);
        this.f344650a.f344652e.decrementAndGet();
    }

    @Override // rd5.n
    public void c(Thread thread, String name, long j16) {
        o.g(thread, "thread");
        o.g(name, "name");
        m2.j("ThreadPool.Profiler", "[onThreadStart] name=" + name + " id=" + j16, null);
        this.f344650a.f344652e.incrementAndGet();
    }
}
