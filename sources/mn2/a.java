package mn2;

import cc4.s0;

/* loaded from: classes10.dex */
public final class a implements s0 {
    @Override // cc4.s0
    public l65.k a(cc4.a trackInfo, Object obj) {
        kotlin.jvm.internal.o.g(trackInfo, "trackInfo");
        if (!(trackInfo instanceof k)) {
            throw new IllegalStateException("trackInfo is not TPTrackThumbInfo".toString());
        }
        if (obj instanceof y64.h) {
            return new j((k) trackInfo, (y64.h) obj);
        }
        throw new IllegalStateException("not set resourceLoader".toString());
    }
}
