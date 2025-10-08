package be5;

import ae5.h;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public abstract class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f14840a = new HashMap();

    @Override // be5.b
    public void a(h hVar) {
    }

    @Override // be5.b
    public void c(h hVar) {
        int i16;
        AtomicInteger atomicInteger = hVar.f2762b.f2760c;
        do {
            i16 = atomicInteger.get();
        } while (!atomicInteger.compareAndSet(i16, i16 - 1));
        if (hVar.f2762b.f2760c.intValue() <= 0) {
            HashMap map = f14840a;
            synchronized (map) {
                map.remove(hVar.f2762b.f2759b);
            }
        }
    }
}
