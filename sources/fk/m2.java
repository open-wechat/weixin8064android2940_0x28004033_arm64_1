package fk;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class m2 {

    /* renamed from: c, reason: collision with root package name */
    public static m2 f230047c;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f230049b = new AtomicInteger(0);

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f230048a = new ConcurrentHashMap(100);

    public static m2 a() {
        if (f230047c == null) {
            synchronized (m2.class) {
                if (f230047c == null) {
                    f230047c = new m2();
                }
            }
        }
        return f230047c;
    }
}
