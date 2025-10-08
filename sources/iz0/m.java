package iz0;

import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes4.dex */
public class m implements f65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f275178a;

    public m(n nVar) {
        this.f275178a = nVar;
    }

    @Override // f65.e
    public String a() {
        return "Vending.LOGIC";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.f fVar = (h65.f) obj;
        l lVar = this.f275178a.f275179a;
        String str = (String) fVar.a(0);
        long jLongValue = ((Long) fVar.a(1)).longValue();
        int iIntValue = ((Integer) fVar.a(2)).intValue();
        String str2 = (String) fVar.a(3);
        String str3 = (String) fVar.a(4);
        String str4 = (String) fVar.a(5);
        if (lVar.f275177e) {
            m2.e("MicroMsg.AAPayLogic", "aaPay, isPaying!", null);
        } else {
            jz0.j jVar = new jz0.j(str, jLongValue, iIntValue, str2, str3, str4);
            j1.i();
            j1.n().f345592b.g(jVar);
            lVar.f275176d = e65.u.c();
            lVar.f275177e = true;
        }
        return null;
    }
}
