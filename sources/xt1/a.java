package xt1;

import aj.g;
import com.tencent.mm.R;
import com.tencent.mm.network.g2;
import com.tencent.mm.network.h2;
import com.tencent.mm.network.m;
import com.tencent.mm.network.n;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.v0;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.w9;
import rg0.j1;
import rj.v;
import tq4.lf;

/* loaded from: classes8.dex */
public abstract class a {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static yu0.b a(java.lang.String r25, com.tencent.mm.network.m r26) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xt1.a.a(java.lang.String, com.tencent.mm.network.m):yu0.b");
    }

    public static g2 b(String str, m mVar) {
        String str2;
        h2 h2VarE = n.e(str, null);
        h2VarE.f67903s = g.CTRL_INDEX;
        h2VarE.f67904t = true;
        g0.INSTANCE.idkeyStat(1195L, 96L, 1L, false);
        if (a3.q() && j1.a()) {
            str2 = String.format("https://" + w9.a(R.string.fyt) + "/?version=%d&uin=%s&nettype=%d&signal=%d", Integer.valueOf(lf.f366626g), v.a(j1.b().h()), Integer.valueOf(w4.k(a3.f181960a)), Integer.valueOf(v0.f182545a.c()));
        } else {
            str2 = "";
        }
        h2VarE.f67893i = "GET";
        h2VarE.e("referer", str2);
        h2VarE.f67889e = 15000;
        h2VarE.f67890f = 20000;
        return h2VarE;
    }
}
