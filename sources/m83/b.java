package m83;

import android.os.Bundle;

/* loaded from: classes13.dex */
public interface b {
    static /* synthetic */ void c(b bVar, a aVar, Bundle bundle, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: statusChange");
        }
        if ((i16 & 2) != 0) {
            bundle = null;
        }
        bVar.e(aVar, bundle);
    }

    int a();

    boolean b();

    boolean d();

    void e(a aVar, Bundle bundle);

    int f();

    boolean getCurrentStatus();
}
