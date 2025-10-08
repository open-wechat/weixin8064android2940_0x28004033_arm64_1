package vi4;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.rc6;
import wq4.sf3;
import wq4.tf3;

/* loaded from: classes6.dex */
public final class x implements androidx.lifecycle.y {

    /* renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.b0 f382913d = new androidx.lifecycle.b0(this);

    /* renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.j0 f382914e = new androidx.lifecycle.j0();

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f382915f = new HashSet();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f382916g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f382917h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public int f382918i;

    public final void a() {
        while (true) {
            LinkedList linkedList = this.f382917h;
            if (linkedList.size() >= 8) {
                return;
            }
            LinkedList linkedList2 = this.f382916g;
            if (linkedList2.isEmpty()) {
                return;
            }
            a0 a0Var = (a0) ph5.n0.V(linkedList2);
            if (linkedList2.size() > 0) {
                linkedList2.remove(0);
            }
            linkedList.add(a0Var);
            int i16 = this.f382918i + 1;
            this.f382918i = i16;
            if (i16 > 2000) {
                linkedList2.clear();
                m2.e("MicroMsg.WebTransCgiLogic", "cgi num over limit! %d", 2000);
                return;
            }
            try {
                LinkedList linkedList3 = new LinkedList();
                Iterator it = a0Var.f382816a.iterator();
                while (it.hasNext()) {
                    z zVar = (z) it.next();
                    rc6 rc6Var = new rc6();
                    rc6Var.f408959d = 1;
                    rc6Var.f408960e = zVar.f382930b;
                    rc6Var.f408962g = 17;
                    linkedList3.add(rc6Var);
                }
                sf3 sf3Var = new sf3();
                sf3Var.f409850e = linkedList3;
                sf3Var.f409849d = linkedList3.size();
                sf3Var.f409851f = k2.c(a3.f181960a);
                m2.j("MicroMsg.WebTransCgiLogic", "request.msgCount = " + sf3Var.f409849d + ", request.TargetLang = " + sf3Var.f409851f, null);
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66574a = sf3Var;
                lVar.f66575b = new tf3();
                lVar.f66576c = "/cgi-bin/micromsg-bin/gettranstext";
                lVar.f66577d = 631;
                lVar.f66578e = 0;
                lVar.f66579f = 0;
                com.tencent.mm.modelbase.o oVarA = lVar.a();
                int iHashCode = sf3Var.hashCode();
                this.f382915f.add(Integer.valueOf(iHashCode));
                m2.j("MicroMsg.WebTransCgiLogic", "translate: reqStringList size = " + linkedList3.size() + " hashcode = " + iHashCode, null);
                ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new v(this, a0Var, iHashCode));
            } catch (Exception unused) {
                m2.e("MicroMsg.WebTransCgiLogic", "translate: do cgi failed\uff01\uff01\uff01", null);
                linkedList.remove(a0Var);
            }
        }
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f382913d;
    }
}
