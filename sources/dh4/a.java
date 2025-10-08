package dh4;

import com.tencent.mars.smc.IDKey;
import com.tencent.mm.plugin.appbrand.jsapi.mc;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wear.model.g;
import java.util.ArrayList;
import wq4.uv6;

/* loaded from: classes10.dex */
public abstract class a {
    public static final void a(int i16) {
        g0.INSTANCE.idkeyStat(249L, i16, 1L, false);
    }

    public static final void b(int i16, int i17) {
        uv6 uv6Var = g.fa().f171413c.f229384a;
        if (uv6Var != null) {
            g0.INSTANCE.c(11632, Integer.valueOf(i16), uv6Var.f412015e, uv6Var.f412016f, Integer.valueOf(i17));
        }
    }

    public static final void c(boolean z16) {
        ArrayList arrayList = new ArrayList();
        IDKey iDKey = new IDKey();
        iDKey.SetID(mc.CTRL_INDEX);
        iDKey.SetKey(12);
        iDKey.SetValue(1L);
        arrayList.add(iDKey);
        if (z16) {
            IDKey iDKey2 = new IDKey();
            iDKey2.SetID(mc.CTRL_INDEX);
            iDKey2.SetKey(13);
            iDKey2.SetValue(1L);
            arrayList.add(iDKey2);
        }
        g0.INSTANCE.j(arrayList, false, false);
    }
}
