package n34;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import nk0.x;
import nk0.z;
import ok0.r;

/* loaded from: classes8.dex */
public final class a extends b0 {
    @Override // l23.c0
    public String f() {
        return "reportFrameSetStatus";
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        String strOptString = data.optString("frameSetId");
        o.d(strOptString);
        if (strOptString.length() == 0) {
            r().invoke(h(1, "frameSetId empty!"));
        }
        int iOptInt = data.optInt("status");
        m2.j("MBJsApiReportFrameSetStatus", "frameSetId:" + strOptString + " status:" + iOptInt, null);
        if (iOptInt == 0) {
            p34.a aVar = p34.a.f324097a;
            m2.j("MagicLiveCardReporter", "markFrameSetAvailable frameSetId:".concat(strOptString), null);
            if (!(strOptString.length() == 0)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                p34.a.f324099c.put(strOptString, Long.valueOf(jCurrentTimeMillis));
                x xVarDa = ((z) ((r) n0.c(r.class))).da(strOptString);
                String str = xVarDa != null ? xVarDa.f312494a : null;
                if (str != null) {
                    if (str.length() > 0) {
                        aVar.a(str, 2L, jCurrentTimeMillis, 0L);
                    }
                }
            }
        }
        r().invoke(k());
    }
}
