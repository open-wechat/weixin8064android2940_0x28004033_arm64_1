package rg;

/* loaded from: classes11.dex */
public final class s2 extends b3 {
    public s2() {
        super("wild", 2);
    }

    @Override // rg.b3
    public int a(f3 threadIdCard) {
        kotlin.jvm.internal.o.g(threadIdCard, "threadIdCard");
        String str = threadIdCard.f345280a;
        if (kotlin.jvm.internal.o.b(str, "Thread-?") || kotlin.jvm.internal.o.b(str, "pool-?-thread-?") || kotlin.jvm.internal.o.b(str, "Timer-?")) {
            return this.f345246b;
        }
        return 0;
    }
}
