package uj1;

/* loaded from: classes9.dex */
public interface r {
    static /* synthetic */ void b(r rVar, boolean z16, xj1.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDone");
        }
        if ((i16 & 2) != 0) {
            aVar = null;
        }
        rVar.a(z16, aVar);
    }

    void a(boolean z16, xj1.a aVar);

    void c();
}
