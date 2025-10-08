package jm3;

import android.os.Bundle;
import androidx.lifecycle.j0;

/* loaded from: classes9.dex */
public interface g {
    static void a(g gVar, e status, Bundle bundle, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: statusChange");
        }
        d dVar = (d) gVar;
        dVar.getClass();
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        j0 j0Var = dVar.f281264i;
        if (iOrdinal == 0) {
            j0Var.postValue(e.f281267d);
        } else if (iOrdinal == 1) {
            j0Var.postValue(e.f281268e);
        } else {
            if (iOrdinal != 2) {
                return;
            }
            j0Var.postValue(e.f281269f);
        }
    }
}
