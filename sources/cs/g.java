package cs;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import nt0.kc;

@cv4.b
/* loaded from: classes7.dex */
public class g extends bv4.w implements ds.n0 {
    public boolean aa(String key) {
        r4 r4Var = com.tencent.mm.pluginsdk.ui.tools.p0.f181379a;
        kotlin.jvm.internal.o.g(key, "key");
        try {
            r4 r4Var2 = com.tencent.mm.pluginsdk.ui.tools.p0.f181379a;
            long j16 = r4Var2 != null ? r4Var2.getLong(key, 0L) : 0L;
            boolean z16 = j16 <= 0 || kc.c() - j16 > 86400000;
            m2.j("MicroMsg.BizHalfScreenChattingUtil", "isAutoGenerateQuote : " + z16, null);
            return z16;
        } catch (Exception e16) {
            m2.n("MicroMsg.BizHalfScreenChattingUtil", e16, "isAutoGenerateQuote", new Object[0]);
            return false;
        }
    }

    public void da(String key, String imagePath) {
        r4 r4Var = com.tencent.mm.pluginsdk.ui.tools.p0.f181379a;
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(imagePath, "imagePath");
        try {
            r4 r4Var2 = com.tencent.mm.pluginsdk.ui.tools.p0.f181379a;
            if (r4Var2 != null) {
                r4Var2.putString(key, imagePath);
            }
            m2.j("MicroMsg.BizHalfScreenChattingUtil", "saveBizArticleQuoteThumbPath  k:" + key + "  v:" + imagePath, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.BizHalfScreenChattingUtil", e16, "saveBizArticleQuoteThumbPath", new Object[0]);
        }
    }
}
