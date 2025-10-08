package aj0;

import android.os.Bundle;

/* loaded from: classes.dex */
public interface c {
    static /* synthetic */ void e(c cVar, b bVar, Bundle bundle, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: statusChange");
        }
        if ((i16 & 2) != 0) {
            bundle = null;
        }
        cVar.statusChange(bVar, bundle);
    }

    int getLiveRole();

    default boolean isLiving() {
        return true;
    }

    void registerPlugin(a aVar);

    void statusChange(b bVar, Bundle bundle);
}
