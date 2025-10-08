package lk2;

import com.tencent.mm.sdk.platformtools.m2;
import kk2.k;
import kk2.q;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.e;
import l23.x;
import yb5.g;

/* loaded from: classes8.dex */
public final class b extends b0 {
    @Override // l23.c0
    public String f() {
        return "notifyLoadResult";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 data) {
        g gVar;
        o.g(data, "data");
        int iOptInt = data.optInt("result", -2);
        g[] gVarArrValues = g.values();
        int length = gVarArrValues.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                gVar = null;
                break;
            }
            gVar = gVarArrValues[i16];
            if (gVar.f433681d == iOptInt) {
                break;
            } else {
                i16++;
            }
        }
        String strOptString = data.optString("errMsg");
        if (gVar == null) {
            int i17 = uk.b.f373543a;
            m2.e("MRJsApiNotifyLoadResult", "notify load result with invalid params: " + data, null);
            r().invoke(i(x.f295370d));
            return;
        }
        e eVar = this.f295323a;
        o.d(eVar);
        o.d(strOptString);
        kk2.x xVar = ((k) eVar).f290863d;
        xVar.getClass();
        m2.j("MagicRewardFeatureService", "notify load result " + gVar + " with error " + strOptString, null);
        if (gVar != g.f433679e) {
            xVar.ga(new q(gVar, strOptString));
        }
        r().invoke(k());
    }
}
