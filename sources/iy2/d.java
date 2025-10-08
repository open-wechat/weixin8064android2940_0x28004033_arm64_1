package iy2;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import hj1.p;
import hj1.q;
import hj1.r;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.mr4;
import wq4.nr4;
import wq4.or4;
import wq4.pr4;
import wq4.rf5;
import wq4.rr4;

/* loaded from: classes9.dex */
public class d extends a {

    /* renamed from: p */
    public final p f275099p;

    /* renamed from: q */
    public final List f275100q;

    public d(List list, p pVar) {
        this.f275100q = list;
        this.f275099p = pVar;
        this.f275093n = 2;
        this.f275089g = "";
        this.f275088f = "";
        this.f275091i = "";
        this.f275094o = 0;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r rVar = (r) it.next();
            nr4 nr4Var = new nr4();
            nr4Var.f405948d = rVar.f262111b;
            nr4Var.f405949e = rVar.f262112c;
            nr4Var.f405952h = "liteappconfig_" + rVar.f262110a;
            nr4Var.f405954m = 2;
            nr4Var.f405955n = rVar.f262113d;
            nr4Var.f405953i = new LinkedList();
            LinkedList linkedList = new LinkedList();
            nr4Var.f405950f = linkedList;
            linkedList.addAll(f.c());
            LinkedList linkedList2 = nr4Var.f405950f;
            mr4 mr4Var = new mr4();
            mr4Var.f405113d = "package_id";
            mr4Var.f405114e = "wechat-android";
            linkedList2.add(mr4Var);
            this.f275092m.add(nr4Var);
        }
        g0.INSTANCE.y(1821, 2);
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Tinker.NetSceneCheckLiteAppUpdate", "errType:%d errCode:%d errMsg:%s ", Integer.valueOf(i17), Integer.valueOf(i18), str);
        ArrayList arrayList = new ArrayList();
        List<r> list = this.f275100q;
        if (i17 == 0 && i18 == 0) {
            Iterator it = ((or4) ((o) v0Var).f66621b.f66604a).f406755h.iterator();
            while (it.hasNext()) {
                or4 or4Var = (or4) it.next();
                rr4 rr4Var = or4Var.f406751d;
                q qVar = new q();
                if (rr4Var != null) {
                    rf5 rf5Var = rr4Var.f409240i;
                    if (rf5Var != null) {
                        qVar.f262092e = rf5Var.f409024d;
                        qVar.f262091d = rf5Var.f409026f;
                        qVar.f262095h = rf5Var.f409031n;
                    } else {
                        LinkedList linkedList = rr4Var.f409244p;
                        if (linkedList != null && linkedList.size() > 0) {
                            rf5 rf5Var2 = (rf5) linkedList.getFirst();
                            qVar.f262092e = rf5Var2.f409024d;
                            qVar.f262091d = rf5Var2.f409026f;
                            qVar.f262095h = rf5Var2.f409031n;
                        }
                    }
                    qVar.f262089b = Integer.valueOf(rr4Var.f409236e);
                    qVar.f262090c = Integer.valueOf(rr4Var.f409238g);
                    qVar.f262093f = rr4Var.f409235d;
                    LinkedList linkedList2 = rr4Var.f409242n;
                    if (linkedList2 != null) {
                        Iterator it5 = linkedList2.iterator();
                        while (it5.hasNext()) {
                            pr4 pr4Var = (pr4) it5.next();
                            if ("signature_key".equals(pr4Var.f407586d)) {
                                qVar.f262094g = pr4Var.f407587e;
                            }
                        }
                    }
                }
                qVar.f262088a = or4Var.f406752e;
                qVar.f262096i = or4Var.f406756i;
                arrayList.add(qVar);
            }
        } else {
            for (r rVar : list) {
                q qVar2 = new q();
                qVar2.f262088a = rVar.f262110a;
                qVar2.f262096i = -1;
                arrayList.add(qVar2);
            }
        }
        if (list.size() > arrayList.size()) {
            HashSet hashSet = new HashSet();
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                hashSet.add(((q) it6.next()).f262088a);
            }
            for (r rVar2 : list) {
                if (!hashSet.contains(rVar2.f262110a)) {
                    q qVar3 = new q();
                    qVar3.f262088a = rVar2.f262110a;
                    qVar3.f262096i = -1;
                    arrayList.add(qVar3);
                }
            }
        }
        this.f275099p.b(arrayList);
        this.f275087e.onSceneEnd(i17, i18, str, this);
    }
}
