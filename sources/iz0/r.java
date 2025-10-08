package iz0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes4.dex */
public class r implements f65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f275184a;

    public r(s sVar) {
        this.f275184a = sVar;
    }

    @Override // f65.e
    public String a() {
        return "Vending.LOGIC";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.c cVar = (h65.c) obj;
        p pVar = this.f275184a.f275185a;
        String str = (String) cVar.a(0);
        int iIntValue = ((Integer) cVar.a(1)).intValue();
        String str2 = (String) cVar.a(2);
        pVar.getClass();
        pVar.f275181d = e65.u.b();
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
