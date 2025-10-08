package lb1;

/* loaded from: classes8.dex */
public interface c {
    static /* synthetic */ void a(c cVar, int i16, boolean z16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onMsg");
        }
        if ((i17 & 2) != 0) {
            z16 = false;
        }
        ((m1) cVar).b(i16, z16);
    }
}
