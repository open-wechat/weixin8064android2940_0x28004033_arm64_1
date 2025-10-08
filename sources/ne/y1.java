package ne;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes8.dex */
public final class y1 {
    public y1(kotlin.jvm.internal.i iVar) {
    }

    public final z1 a(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        List listA0 = wk5.n0.a0(str, new char[]{'.'}, false, 0, 6, null);
        try {
            if (listA0.size() == 2 || listA0.size() == 3) {
                return new z1(((Integer.parseInt(wk5.n0.q0((String) listA0.get(1)).toString()) << 8) + (Integer.parseInt(wk5.n0.q0((String) listA0.get(0)).toString()) << 16) + Integer.parseInt(wk5.n0.q0((String) (2 <= ph5.c0.h(listA0) ? listA0.get(2) : "0")).toString())) | 2097152);
            }
            return null;
        } catch (NumberFormatException e16) {
            m2.e("Luggage.WxaRuntimeSkylineConfig", "toWxClientVersion(), parse " + str + " get exception:" + e16, null);
            return null;
        }
    }
}
