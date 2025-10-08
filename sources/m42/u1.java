package m42;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final u1 f302398d = new u1();

    public u1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        kotlin.jvm.internal.o.f(listSynchronizedList, "synchronizedList(...)");
        return new a2(listSynchronizedList, x1.G);
    }
}
