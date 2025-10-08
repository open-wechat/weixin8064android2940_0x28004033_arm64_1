package iz0;

import rg0.j1;

/* loaded from: classes4.dex */
public class d implements f65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f275161a;

    public d(e eVar) {
        this.f275161a = eVar;
    }

    @Override // f65.e
    public String a() {
        return "Vending.LOGIC";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.e eVar = (h65.e) obj;
        c cVar = this.f275161a.f275162a;
        String str = (String) eVar.a(0);
        int iIntValue = ((Integer) eVar.a(1)).intValue();
        String str2 = (String) eVar.a(2);
        String str3 = (String) eVar.a(3);
        int iIntValue2 = ((Integer) eVar.a(4)).intValue();
        cVar.getClass();
        jz0.k kVar = new jz0.k(str, iIntValue, str2, str3, iIntValue2);
        j1.i();
        j1.n().f345592b.g(kVar);
        cVar.f275160d = e65.u.c();
        return null;
    }
}
