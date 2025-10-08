package lk2;

import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kk2.k;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.e;
import l23.x;
import yb5.h;

/* loaded from: classes3.dex */
public final class c extends b0 {
    @Override // l23.c0
    public String f() {
        return "notifyPrepareResourceResult";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 data) {
        h hVar;
        o.g(data, "data");
        int iOptInt = data.optInt("result", -2);
        int iOptInt2 = data.optInt("callbackId", -1);
        h[] hVarArrValues = h.values();
        int length = hVarArrValues.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                hVar = null;
                break;
            }
            hVar = hVarArrValues[i16];
            if (hVar.f433689d == iOptInt) {
                break;
            } else {
                i16++;
            }
        }
        if (hVar == null || iOptInt2 < 0) {
            int i17 = uk.b.f373543a;
            m2.e("MRJsApiNotifyPrepareResourceResult", "notify prepare resource result with invalid params: " + data, null);
            r().invoke(i(x.f295370d));
            return;
        }
        e eVar = this.f295323a;
        o.d(eVar);
        kk2.x xVar = ((k) eVar).f290863d;
        xVar.getClass();
        m2.j("MagicRewardFeatureService", "notifyPrepareResourceResult: " + hVar + " with id " + iOptInt2, null);
        SparseArray sparseArray = xVar.f290890o;
        l lVar = (l) sparseArray.get(iOptInt2);
        if (lVar != null) {
            lVar.invoke(hVar);
        }
        sparseArray.remove(iOptInt2);
        r().invoke(k());
    }
}
