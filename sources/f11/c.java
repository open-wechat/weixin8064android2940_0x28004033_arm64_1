package f11;

import com.tencent.mm.sdk.platformtools.m2;
import eo.h;
import vn.v1;
import x63.g;

/* loaded from: classes13.dex */
public class c implements t63.a {
    public t63.b a(String str, String str2, int i16, int i17, int i18, int i19, long j16, long j17, int i26, int i27) {
        int i28 = v1.f384941i.f384808j;
        m2.j("MicroMsg.MMSightPresendRemuxerImpl", "get, configRemuxerType: %s", Integer.valueOf(i28));
        if (i28 != -1) {
            if (i28 == 1) {
                return new x63.e(str, str2, i16, i17, i18, i19, j16, j17);
            }
            if (i28 == 2) {
                return new g(str, str2, i16, i17, i18, i19, j16, j17, i26, i27);
            }
        }
        return h.c(19) ? new x63.e(str, str2, i16, i17, i18, i19, j16, j17) : new g(str, str2, i16, i17, i18, i19, j16, j17, i26, i27);
    }
}
