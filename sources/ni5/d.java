package ni5;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final d f311637d = new d();

    public d() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Class it = (Class) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return new ConcurrentHashMap();
    }
}
