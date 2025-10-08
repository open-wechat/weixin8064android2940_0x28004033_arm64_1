package sh0;

import android.os.Bundle;
import wq4.mz3;

/* loaded from: classes3.dex */
public interface i {
    static /* synthetic */ void a(i iVar, int i16, Bundle bundle, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: callback");
        }
        if ((i17 & 2) != 0) {
            bundle = null;
        }
        iVar.callback(i16, bundle);
    }

    default void b(int i16, mz3 mz3Var) {
    }

    void callback(int i16, Bundle bundle);
}
