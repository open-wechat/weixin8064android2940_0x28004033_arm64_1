package ff2;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.n;

/* loaded from: classes2.dex */
public abstract class a {
    public static final boolean a(Long l16) {
        if (l16 == null) {
            return false;
        }
        m2.j("FinderMemberExt", "qa extMask %d", l16);
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((n) a20.f118995da).getValue()).p()).intValue() == 1 && (l16.longValue() & 1) > 0;
    }
}
