package qb2;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class r {
    public r(kotlin.jvm.internal.i iVar) {
    }

    public final void a(ArrayList list, String tag, boolean z16) {
        String string;
        kotlin.jvm.internal.o.g(list, "list");
        kotlin.jvm.internal.o.g(tag, "tag");
        StringBuilder sb6 = new StringBuilder(tag.concat(":"));
        int i16 = 0;
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            ee eeVar = (ee) obj;
            sb6.append("[\u7b2c" + i16 + "\u9996:");
            if (z16) {
                string = eeVar.f334311a + ", " + eeVar.f334312b + ", " + eeVar.f334319i + ']';
            } else {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(eeVar);
                sb7.append(']');
                string = sb7.toString();
            }
            sb6.append(string);
            i16 = i17;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicData", sb6.toString(), null);
    }
}
