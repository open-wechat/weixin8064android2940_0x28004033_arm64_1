package e14;

import android.content.Context;
import android.os.CancellationSignal;
import com.tencent.mm.sdk.platformtools.m2;
import z00.n;
import z00.o;
import z00.p;
import z00.q;

/* loaded from: classes10.dex */
public class m implements q {

    /* renamed from: a */
    public kd5.c f217729a;

    /* renamed from: b */
    public l f217730b;

    /* renamed from: c */
    public k f217731c;

    public void a() {
        m2.j("MicroMsg.SoterManager", "cancel", null);
        kd5.c cVar = this.f217729a;
        if (cVar != null) {
            cVar.a(true);
        }
        l lVar = this.f217730b;
        if (lVar != null) {
            lVar.f217727a = null;
        }
        k kVar = this.f217731c;
        if (kVar != null) {
            kVar.f217725a = null;
        }
    }

    public final void b(p pVar, boolean z16, int i16, pd5.e eVar, int i17) {
        m2.j("MicroMsg.SoterManager", "prepare auth key internal: %s, %s, %s", Boolean.valueOf(z16), Integer.valueOf(i16), Integer.valueOf(i17));
        jd5.b.e(new j(this, pVar, i17, eVar, z16, i16), z16, true, i16, eVar, new f14.i());
    }

    public void c(o oVar, Context context, int i16, int i17, String str, n nVar) {
        m2.j("MicroMsg.SoterManager", "request authorize and sign: %s, %s, %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (this.f217729a == null) {
            this.f217729a = new kd5.c();
        }
        kd5.c cVar = this.f217729a;
        cVar.getClass();
        cVar.f288552a = new CancellationSignal();
        qd5.c cVar2 = new qd5.c(null);
        cVar2.f335706d = i17;
        cVar2.f335703a = i16;
        cVar2.f335705c = context;
        cVar2.f335714l = this.f217729a;
        cVar2.f335704b = str;
        if (nVar != null) {
            cVar2.f335711i = true;
            cVar2.f335707e = nVar.f440921a;
            cVar2.f335708f = nVar.f440922b;
            cVar2.f335709g = null;
            cVar2.f335710h = nVar.f440923c;
        }
        k kVar = this.f217731c;
        if (kVar != null) {
            kVar.f217725a = null;
        }
        k kVar2 = new k(oVar, i17);
        this.f217731c = kVar2;
        cVar2.f335715m = kVar2;
        l lVar = this.f217730b;
        if (lVar != null) {
            lVar.f217727a = null;
        }
        l lVar2 = new l(oVar, i16);
        this.f217730b = lVar2;
        jd5.b.g(lVar2, cVar2);
    }
}
