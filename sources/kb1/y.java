package kb1;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public interface y {
    static /* synthetic */ void b(y yVar, int i16, ArrayList arrayList, int i17, boolean z16, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onMsg");
        }
        if ((i18 & 4) != 0) {
            i17 = 0;
        }
        if ((i18 & 8) != 0) {
            z16 = false;
        }
        yVar.a(i16, arrayList, i17, z16);
    }

    void a(int i16, ArrayList arrayList, int i17, boolean z16);
}
