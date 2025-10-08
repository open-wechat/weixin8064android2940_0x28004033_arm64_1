package ju4;

import bm5.h0;
import bm5.k;
import bm5.q;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class a extends q {

    /* renamed from: e, reason: collision with root package name */
    public Exception f284318e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(h0 delegate) {
        super(delegate);
        o.g(delegate, "delegate");
    }

    @Override // bm5.q, bm5.h0
    public long f0(k sink, long j16) throws Exception {
        o.g(sink, "sink");
        try {
            return super.f0(sink, j16);
        } catch (Exception e16) {
            this.f284318e = e16;
            throw e16;
        }
    }
}
