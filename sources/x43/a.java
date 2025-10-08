package x43;

import d05.c;
import l43.k;

/* loaded from: classes3.dex */
public interface a extends c {
    static /* synthetic */ void C2(a aVar, k kVar, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forwardToFriends");
        }
        if ((i16 & 2) != 0) {
            str = "";
        }
        aVar.H2(kVar, str);
    }

    void H2(k kVar, String str);
}
