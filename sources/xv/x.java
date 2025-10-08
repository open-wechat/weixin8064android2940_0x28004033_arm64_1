package xv;

import hu0.f0;
import hu0.j0;
import java.lang.ref.WeakReference;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y3;

/* loaded from: classes7.dex */
public interface x extends bv4.m {
    static Object V7(x xVar, dm.l lVar, long j16, WeakReference weakReference, Continuation continuation, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startSyncCdnDownload");
        }
        if ((i16 & 2) != 0) {
            j16 = 3600000;
        }
        if ((i16 & 4) != 0) {
            weakReference = null;
        }
        ((wv.f) xVar).getClass();
        return y3.c(j16, new f0(lVar, weakReference, null), continuation);
    }

    static Object qe(x xVar, dm.l lVar, long j16, WeakReference weakReference, Continuation continuation, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startSyncCdnUpload");
        }
        if ((i16 & 2) != 0) {
            j16 = 3600000;
        }
        if ((i16 & 4) != 0) {
            weakReference = null;
        }
        ((wv.f) xVar).getClass();
        return y3.c(j16, new j0(lVar, weakReference, null), continuation);
    }
}
