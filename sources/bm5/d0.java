package bm5;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes14.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f17036a = new c0(new byte[0], 0, 0, false, false);

    /* renamed from: b, reason: collision with root package name */
    public static final int f17037b;

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicReference[] f17038c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f17037b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i16 = 0; i16 < iHighestOneBit; i16++) {
            atomicReferenceArr[i16] = new AtomicReference();
        }
        f17038c = atomicReferenceArr;
    }

    public static final void a(c0 segment) {
        kotlin.jvm.internal.o.g(segment, "segment");
        boolean z16 = true;
        if (!(segment.f17034f == null && segment.f17035g == null)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (segment.f17032d) {
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.jvm.internal.o.f(threadCurrentThread, "Thread.currentThread()");
        AtomicReference atomicReference = f17038c[(int) (threadCurrentThread.getId() & (f17037b - 1))];
        c0 c0Var = (c0) atomicReference.get();
        if (c0Var == f17036a) {
            return;
        }
        int i16 = c0Var != null ? c0Var.f17031c : 0;
        if (i16 >= 65536) {
            return;
        }
        segment.f17034f = c0Var;
        segment.f17030b = 0;
        segment.f17031c = i16 + 8192;
        while (true) {
            if (atomicReference.compareAndSet(c0Var, segment)) {
                break;
            } else if (atomicReference.get() != c0Var) {
                z16 = false;
                break;
            }
        }
        if (z16) {
            return;
        }
        segment.f17034f = null;
    }

    public static final c0 b() {
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.jvm.internal.o.f(threadCurrentThread, "Thread.currentThread()");
        AtomicReference atomicReference = f17038c[(int) (threadCurrentThread.getId() & (f17037b - 1))];
        c0 c0Var = f17036a;
        c0 c0Var2 = (c0) atomicReference.getAndSet(c0Var);
        if (c0Var2 == c0Var) {
            return new c0();
        }
        if (c0Var2 == null) {
            atomicReference.set(null);
            return new c0();
        }
        atomicReference.set(c0Var2.f17034f);
        c0Var2.f17034f = null;
        c0Var2.f17031c = 0;
        return c0Var2;
    }
}
