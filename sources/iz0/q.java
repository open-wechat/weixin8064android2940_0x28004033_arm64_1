package iz0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes4.dex */
public class q implements f65.e {

    /* renamed from: a */
    public final /* synthetic */ s f275183a;

    public q(s sVar) {
        this.f275183a = sVar;
    }

    @Override // f65.e
    public String a() {
        return "Vending.LOGIC";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.d dVar = (h65.d) obj;
        p pVar = this.f275183a.f275185a;
        String str = (String) dVar.a(0);
        int iIntValue = ((Integer) dVar.a(1)).intValue();
        String str2 = (String) dVar.a(2);
        long jLongValue = ((Long) dVar.a(3)).longValue();
        pVar.getClass();
        pVar.f275181d = e65.u.b();
        pVar.f275182e = jLongValue;
        if (x8.K0(str)) {
            pVar.f275181d.a(Boolean.FALSE);
            return null;
        }
        jz0.e eVar = new jz0.e(str, iIntValue, str2);
        j1.i();
        j1.n().f345592b.g(eVar);
        m2.j("MicroMsg.CloseAALogic", "closeAA, billNo: %s, scene: %s", str, Integer.valueOf(iIntValue));
        pVar.f275181d = e65.u.c();
        return null;
    }
}
