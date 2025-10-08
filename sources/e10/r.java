package e10;

import as2.l1;

/* loaded from: classes7.dex */
public interface r {
    static /* synthetic */ void a(r rVar, Runnable runnable, long j16, Object obj, int i16, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postTaskDelay");
        }
        if ((i16 & 4) != 0) {
            obj = null;
        }
        ((l1) rVar).k(runnable, j16, obj);
    }
}
