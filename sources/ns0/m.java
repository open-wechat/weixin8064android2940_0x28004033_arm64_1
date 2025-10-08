package ns0;

import java.util.concurrent.locks.ReentrantLock;
import oh5.f0;

/* loaded from: classes10.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final m f313982d = new m();

    public m() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        ReentrantLock reentrantLock = t.f313991d;
        reentrantLock.lock();
        try {
            t.a(t.f313988a);
            reentrantLock.unlock();
            return f0.f319900a;
        } catch (Throwable th6) {
            t.f313991d.unlock();
            throw th6;
        }
    }
}
