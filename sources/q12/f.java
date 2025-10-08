package q12;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes9.dex */
public final class f extends e implements Cloneable {

    /* renamed from: e */
    public static final AtomicLong f332214e = new AtomicLong(1);

    /* renamed from: d */
    public final long f332215d = f332214e.get();

    public f() {
        parseFrom(k12.b.f285577e.u1().toByteArray());
    }

    public Object clone() {
        e eVar = new e();
        eVar.parseFrom(toByteArray());
        return eVar;
    }
}
