package h8;

import c8.x;
import g8.o;
import j9.p;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes15.dex */
public final class c extends e {

    /* renamed from: b, reason: collision with root package name */
    public long f259744b;

    public c(o oVar) {
        super(oVar);
        this.f259744b = -9223372036854775807L;
    }

    public static Object b(p pVar, int i16) {
        if (i16 == 0) {
            return Double.valueOf(Double.longBitsToDouble(pVar.h()));
        }
        if (i16 == 1) {
            return Boolean.valueOf(pVar.m() == 1);
        }
        if (i16 == 2) {
            return d(pVar);
        }
        if (i16 != 3) {
            if (i16 == 8) {
                return c(pVar);
            }
            if (i16 != 10) {
                if (i16 != 11) {
                    return null;
                }
                Date date = new Date((long) Double.valueOf(Double.longBitsToDouble(pVar.h())).doubleValue());
                pVar.x(2);
                return date;
            }
            int iP = pVar.p();
            ArrayList arrayList = new ArrayList(iP);
            for (int i17 = 0; i17 < iP; i17++) {
                arrayList.add(b(pVar, pVar.m()));
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strD = d(pVar);
            int iM = pVar.m();
            if (iM == 9) {
                return map;
            }
            map.put(strD, b(pVar, iM));
        }
    }

    public static HashMap c(p pVar) {
        int iP = pVar.p();
        HashMap map = new HashMap(iP);
        for (int i16 = 0; i16 < iP; i16++) {
            map.put(d(pVar), b(pVar, pVar.m()));
        }
        return map;
    }

    public static String d(p pVar) {
        int iR = pVar.r();
        int i16 = pVar.f278622b;
        pVar.x(iR);
        return new String(pVar.f278621a, i16, iR);
    }

    public void a(p pVar, long j16) throws x {
        if (pVar.m() != 2) {
            throw new x();
        }
        if ("onMetaData".equals(d(pVar)) && pVar.m() == 8) {
            HashMap mapC = c(pVar);
            if (mapC.containsKey("duration")) {
                double dDoubleValue = ((Double) mapC.get("duration")).doubleValue();
                if (dDoubleValue > 0.0d) {
                    this.f259744b = (long) (dDoubleValue * 1000000.0d);
                }
            }
        }
    }
}
