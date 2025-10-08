package qj3;

import android.os.Bundle;

/* loaded from: classes12.dex */
public interface c {
    static /* synthetic */ void a(c cVar, d dVar, Bundle bundle, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: statusChange");
        }
        if ((i16 & 2) != 0) {
            bundle = null;
        }
        cVar.f(dVar, bundle);
    }

    void f(d dVar, Bundle bundle);
}
