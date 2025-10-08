package a84;

import z74.e0;

/* loaded from: classes9.dex */
public interface a {
    static /* synthetic */ void a(a aVar, int i16, String str, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onEventChanged");
        }
        if ((i17 & 2) != 0) {
            str = "";
        }
        ((e0) aVar).b(i16, str);
    }
}
