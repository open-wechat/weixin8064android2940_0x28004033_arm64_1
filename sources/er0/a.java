package er0;

import com.tencent.maas.moviecomposing.segments.GeographicInfo;
import com.tencent.mm.modelgeo.Addr;
import wk5.i0;

/* loaded from: classes.dex */
public abstract class a {
    public static final GeographicInfo a(Addr addr) {
        String str;
        String str2 = addr != null ? addr.f66775f : null;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = addr != null ? addr.f66774e : null;
        if (str3 == null) {
            str3 = "";
        }
        String strR = (addr == null || (str = addr.f66776g) == null) ? "" : i0.r(str, "\u5e02", "", false);
        String strC = addr != null ? addr.c() : null;
        if (strC == null) {
            strC = "";
        }
        return new GeographicInfo(str2, str3, strR, "", strC, addr != null ? addr.f66773d : null);
    }
}
