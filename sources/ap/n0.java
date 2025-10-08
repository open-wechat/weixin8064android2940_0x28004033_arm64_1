package ap;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import nt0.kc;
import wq4.y04;

/* loaded from: classes2.dex */
public abstract class n0 {
    public static final y04 a(i iVar, int i16) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        bp.a aVar = iVar.f8372f;
        aVar.getClass();
        String str = "kFinderExitFeedInfoKey" + i16;
        y04 y04Var = new y04();
        r4 r4Var = aVar.f17275a;
        byte[] bArrJ = r4Var != null ? r4Var.j(str) : null;
        if (bArrJ == null) {
            y04Var = null;
        } else {
            try {
                y04Var.parseFrom(bArrJ);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (y04Var == null || y04Var.getLong(1) <= kc.e()) {
            y04Var = null;
        }
        StringBuilder sb6 = new StringBuilder("getExitFeedInfoWithCommentScene:");
        sb6.append(i16);
        sb6.append(", tid:");
        sb6.append(y04Var != null ? y04Var.getString(0) : null);
        sb6.append(", expiredTime:");
        sb6.append(y04Var != null ? Long.valueOf(y04Var.getLong(1)) : null);
        m2.j("Finder.FinderMMKVManager", sb6.toString(), null);
        return y04Var;
    }

    public static final boolean b(i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        r4 r4Var = iVar.f8372f.f17276b;
        if (r4Var != null) {
            return r4Var.i("KEY_FINDER_SAVE_EDITED_MEDIA_SWITCH", true);
        }
        return true;
    }
}
