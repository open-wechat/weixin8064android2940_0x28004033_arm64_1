package gj1;

import android.database.Cursor;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import rg0.j1;

@cv4.b
/* loaded from: classes6.dex */
public class d extends w implements hj1.l {
    public void aa(hj1.r rVar, hj1.p pVar) {
        s sVar = (s) ((hj1.m) n0.c(hj1.m.class));
        sVar.requireAccountInitialized();
        sVar.f247311d.getClass();
        j1.d().g(new iy2.b(rVar, pVar));
    }

    public List da() {
        s sVar = (s) ((hj1.m) n0.c(hj1.m.class));
        sVar.requireAccountInitialized();
        jj1.a aVar = sVar.f247311d.f270500a;
        Cursor cursorA = null;
        if (aVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            try {
                cursorA = aVar.f280375d.a("select * from ActiveInfo where useTime >= ?", new String[]{String.valueOf(x8.x() - 86400000)}, 2);
                if (cursorA != null && cursorA.moveToFirst()) {
                    do {
                        hj1.a aVar2 = new hj1.a();
                        aVar2.convertFrom(cursorA);
                        arrayList.add(aVar2);
                    } while (cursorA.moveToNext());
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.Tinker.ActiveInfoStorage", e16, "getDayActiveFeature failed.", new Object[0]);
                if (cursorA != null) {
                }
            }
            if (cursorA != null) {
                cursorA.close();
            }
            return arrayList;
        } catch (Throwable th6) {
            if (cursorA != null) {
                cursorA.close();
            }
            throw th6;
        }
    }

    public void fa(int i16) {
        s sVar = (s) ((hj1.m) n0.c(hj1.m.class));
        sVar.requireAccountInitialized();
        if (sVar.f247311d != null) {
            s sVar2 = (s) ((hj1.m) n0.c(hj1.m.class));
            sVar2.requireAccountInitialized();
            sVar2.f247311d.a(i16, false, 0);
        }
    }

    public void ga(int i16, int i17) {
        s sVar = (s) ((hj1.m) n0.c(hj1.m.class));
        sVar.requireAccountInitialized();
        if (sVar.f247311d != null) {
            s sVar2 = (s) ((hj1.m) n0.c(hj1.m.class));
            sVar2.requireAccountInitialized();
            sVar2.f247311d.a(i16, true, i17);
        }
    }
}
