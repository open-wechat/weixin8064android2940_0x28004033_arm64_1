package m42;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final p1 f302372d = new p1();

    public p1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        kotlin.jvm.internal.o.f(listSynchronizedList, "synchronizedList(...)");
        return new a2(listSynchronizedList, x1.E);
    }
}
