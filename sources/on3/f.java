package on3;

import bv4.n0;
import java.util.HashMap;
import rd5.t0;
import xv.z;

/* loaded from: classes10.dex */
public final class f extends u {

    /* renamed from: a, reason: collision with root package name */
    public static final f f321121a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f321122b = new HashMap();

    @Override // on3.k
    public void a(long j16) {
        String str = (String) f321122b.remove(Long.valueOf(j16));
        if (str != null) {
            ((wv.l) ((z) n0.c(z.class))).ma(str);
        }
    }

    @Override // on3.k
    public void b(j requestWrapper, xm3.q resultCallback) {
        kotlin.jvm.internal.o.g(requestWrapper, "requestWrapper");
        kotlin.jvm.internal.o.g(resultCallback, "resultCallback");
        ((t0) t0.f344539d).g(new e(requestWrapper, resultCallback));
    }
}
