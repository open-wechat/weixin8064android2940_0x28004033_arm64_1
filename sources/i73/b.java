package i73;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final b f268035d = new b();

    public b() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("SendMsg-");
        AtomicInteger atomicInteger = c.f268036h;
        sb6.append(c.f268036h.incrementAndGet());
        return sb6.toString();
    }
}
