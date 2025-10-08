package ui3;

import android.os.Bundle;
import ki3.r2;

/* loaded from: classes3.dex */
public interface z {
    static /* synthetic */ void p(z zVar, y yVar, Bundle bundle, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: statusChange");
        }
        if ((i16 & 2) != 0) {
            bundle = null;
        }
        zVar.l(yVar, bundle);
    }

    void l(y yVar, Bundle bundle);

    default void m(r2 plugin) {
        kotlin.jvm.internal.o.g(plugin, "plugin");
    }
}
