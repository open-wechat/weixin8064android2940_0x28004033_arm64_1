package gd1;

import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import ph5.n0;

/* loaded from: classes13.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final f0 f237546d = new f0();

    public f0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        ReentrantLock reentrantLock = a0.f237518e;
        reentrantLock.lock();
        try {
            Set setKeySet = a0.f237519f.keySet();
            kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
            return n0.Q0(setKeySet);
        } finally {
            reentrantLock.unlock();
        }
    }
}
