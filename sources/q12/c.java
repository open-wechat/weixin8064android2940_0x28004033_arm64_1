package q12;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class c extends b {
    public static final AtomicLong O1 = new AtomicLong(1);
    public final long N1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String finderUsername) {
        super(finderUsername);
        o.g(finderUsername, "finderUsername");
        this.N1 = O1.get();
        b bVarR0 = k12.b.f285577e.r0(finderUsername, true);
        convertFrom(new k((bVarR0 == null ? new b(finderUsername) : bVarR0).convertTo(), b.M1, null, 4, null));
    }
}
