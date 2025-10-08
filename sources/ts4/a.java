package ts4;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicInteger f366860a;

    /* renamed from: b, reason: collision with root package name */
    public Runnable f366861b;

    public a(int i16) {
        if (!(i16 > 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this.f366860a = new AtomicInteger(i16);
    }

    public final boolean a() {
        return this.f366860a.getAndSet(-1) > 0;
    }

    public final boolean b() {
        Runnable runnable;
        if (this.f366860a.decrementAndGet() != 0 || (runnable = this.f366861b) == null) {
            return false;
        }
        if (runnable != null) {
            runnable.run();
            return true;
        }
        o.o("callback");
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(int i16, Runnable callback) {
        this(i16);
        o.g(callback, "callback");
        this.f366861b = callback;
    }
}
