package qd0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.entry.ApplicationLike;

/* loaded from: classes5.dex */
public abstract class b {
    public final int a(ApplicationLike applicationLike) {
        int iB = b(applicationLike);
        if (iB == 0) {
            m2.j("MicroMsg.AbstractFuse", "Fuse '%s' was checked, result: normal.", c());
        } else if (iB == 1) {
            m2.s("MicroMsg.AbstractFuse", "Fuse '%s' was checked, result: skip startup.", c());
        } else {
            if (iB != 2) {
                throw new IllegalStateException("Fuse '" + c() + "' return unknown action: " + iB);
            }
            m2.s("MicroMsg.AbstractFuse", "Fuse '%s' was checked, result: suicide.", c());
        }
        return iB;
    }

    public abstract int b(ApplicationLike applicationLike);

    public abstract String c();
}
