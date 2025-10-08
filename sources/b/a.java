package b;

import hb5.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kb5.f;
import l.v;
import s.n;
import x.e;

/* loaded from: classes11.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f10498d;

    public a(b bVar) {
        this.f10498d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        b bVar = this.f10498d;
        try {
            String strB = b.c().b();
            String str = c.f10506a[0];
            n nVar = new n("34745", "Sh63l8wv", "347982594");
            v vVar = new v();
            vVar.f(strB);
            vVar.c("DesHttp");
            vVar.g(str);
            vVar.d(nVar);
            vVar.b(j.f260489a);
            vVar.a(2000);
            vVar.f294817l = true;
            vVar.f294812g = false;
            f fVarI = l.j.i(vVar.e());
            e.c("HDNSGetDomainIP", fVarI);
            if (fVarI.f288287e.d()) {
                ArrayList arrayList = new ArrayList();
                List listAsList = Arrays.asList(fVarI.f288286d.f288283d);
                ArrayList arrayListA = bVar.a();
                arrayList.addAll(listAsList);
                arrayList.addAll(arrayListA);
                bVar.f10502c = arrayList;
                g.b.b("dns servers Ips: " + bVar.f10502c, new Object[0]);
                bVar.f10503d = 0;
                bVar.f10500a.set(0);
            }
        } catch (Exception e16) {
            g.b.a(5, e16, "getServerIpsTask failed", new Object[0]);
        }
    }
}
