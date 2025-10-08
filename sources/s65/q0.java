package s65;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes14.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final q0 f352586d = new q0();

    public q0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Iterator it = a1.f352336c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            r0.a(r0.f352606a, ((b1) entry.getValue()).f352350a, (b1) entry.getValue());
            if (((b1) entry.getValue()).f352359j || ((b1) entry.getValue()).f352358i) {
                it.remove();
            }
        }
        r0 r0Var = r0.f352606a;
        r0.f352610e = a1.f352336c.size();
        r0.f352608c = System.nanoTime();
        return oh5.f0.f319900a;
    }
}
