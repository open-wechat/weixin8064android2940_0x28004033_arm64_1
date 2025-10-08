package ub;

import io.flutter.embedding.android.KeyboardMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import tb.r;
import tb.t;
import tb.v;
import wb.s;

/* loaded from: classes11.dex */
public class m {

    /* renamed from: a */
    public final vb.a f371750a;

    /* renamed from: c */
    public h f371752c;

    /* renamed from: e */
    public int[] f371754e;

    /* renamed from: b */
    public final ArrayList f371751b = new ArrayList();

    /* renamed from: d */
    public final wb.l f371753d = new wb.l();

    /* renamed from: f */
    public long f371755f = KeyboardMap.kValueMask;

    static {
        new ArrayList();
    }

    public m(vb.a aVar) {
        this.f371750a = aVar;
        j(0, "default");
    }

    public final void a(k kVar) {
        ArrayList arrayList = this.f371752c.f371716d;
        arrayList.size();
        kVar.getClass();
        arrayList.add(kVar);
        kVar.f371729f = this.f371752c;
    }

    public final e b(long j16) {
        int i16 = 0;
        while (true) {
            ArrayList arrayList = this.f371751b;
            if (i16 >= arrayList.size()) {
                return null;
            }
            e eVar = (e) ((h) arrayList.get(i16)).f371718f.o(j16);
            if (eVar != null) {
                return eVar;
            }
            i16++;
        }
    }

    public final e c(String str) {
        int i16 = 0;
        while (true) {
            ArrayList arrayList = this.f371751b;
            if (i16 >= arrayList.size()) {
                return null;
            }
            tb.a aVar = (tb.a) ((h) arrayList.get(i16)).f371719g;
            Collection arrayList2 = (Collection) aVar.f362937g.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList(((v) aVar).f362943i);
            }
            List list = (List) aVar.c(str, arrayList2);
            e eVar = list.size() == 1 ? (e) list.iterator().next() : null;
            if (eVar != null) {
                return eVar;
            }
            i16++;
        }
    }

    public final j d(long j16) {
        int i16 = 0;
        while (true) {
            ArrayList arrayList = this.f371751b;
            if (i16 >= arrayList.size()) {
                return b(j16);
            }
            j jVar = (j) ((h) arrayList.get(i16)).f371720h.o(j16);
            if (jVar != null) {
                return jVar;
            }
            i16++;
        }
    }

    public final o e(int i16) {
        return (o) this.f371752c.f371715c.get(i16);
    }

    public final o f(int i16, int i17) {
        o oVar = (o) this.f371752c.f371715c.get(i16);
        if (oVar == null) {
            return oVar;
        }
        o oVar2 = new o();
        o oVar3 = oVar.f371760a;
        if (oVar3 != null) {
            oVar2.f371760a = oVar3;
        } else {
            oVar2.f371760a = oVar;
        }
        return oVar2;
    }

    public final p g(int i16) {
        return (p) this.f371752c.f371717e.get(i16);
    }

    public void h() {
        e eVarC = c("java.lang.Class");
        int i16 = eVarC != null ? eVarC.f371707p : 0;
        Iterator it = this.f371751b.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            r rVar = (r) hVar.f371719g;
            Collection tVar = rVar.f362941e;
            if (tVar == null) {
                tVar = new t(rVar);
                rVar.f362941e = tVar;
            }
            Iterator it5 = ((t) tVar).iterator();
            while (true) {
                tb.f fVar = (tb.f) it5;
                if (!fVar.hasNext()) {
                    break;
                }
                e eVar = (e) fVar.next();
                e eVarO = eVar.o();
                if (eVarO != null) {
                    ((HashSet) eVarO.f371709r).add(eVar);
                }
                int i17 = i16;
                for (f fVar2 : eVar.f371706o) {
                    i17 += this.f371754e[fVar2.f371710a.f371768d];
                }
                eVar.f371730g = i17;
            }
            wb.q qVar = hVar.f371720h;
            ArrayList arrayList = new ArrayList(qVar.f390277d);
            Object[] objArr = qVar.f390300i;
            int length = objArr.length;
            while (true) {
                int i18 = length - 1;
                if (length <= 0) {
                    break;
                }
                if (wb.q.s(objArr, i18)) {
                    Object obj = objArr[i18];
                    if (obj == s.f390304o) {
                        obj = null;
                    }
                    arrayList.add((j) obj);
                }
                length = i18;
            }
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                j jVar = (j) it6.next();
                e eVarI = jVar.i();
                if (eVarI != null) {
                    if (jVar instanceof c) {
                        jVar.f371730g = eVarI.f371707p;
                    }
                    wb.n nVar = eVarI.f371708q;
                    int i19 = hVar.f371713a;
                    d dVar = (d) nVar.get(i19);
                    if (dVar == null) {
                        dVar = new d();
                        nVar.s(i19, dVar);
                    }
                    ((ArrayList) dVar.f371701a).add(jVar);
                    jVar.j();
                }
            }
        }
    }

    public void i() {
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        while (true) {
            ArrayList arrayList2 = this.f371751b;
            if (i16 >= arrayList2.size()) {
                break;
            }
            tb.a aVar = (tb.a) ((h) arrayList2.get(i16)).f371719g;
            Collection arrayList3 = (Collection) aVar.f362937g.get("java.lang.ref.Reference");
            if (arrayList3 == null) {
                arrayList3 = new ArrayList(((v) aVar).f362943i);
            }
            arrayList.addAll((List) aVar.c("java.lang.ref.Reference", arrayList3));
            i16++;
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            eVar.getClass();
            ArrayList arrayList5 = new ArrayList();
            Stack stack = new Stack();
            stack.push(eVar);
            while (!stack.isEmpty()) {
                e eVar2 = (e) stack.pop();
                arrayList5.add(eVar2);
                Iterator it5 = ((HashSet) eVar2.f371709r).iterator();
                while (it5.hasNext()) {
                    stack.push((e) it5.next());
                }
            }
            arrayList4.addAll(arrayList5);
        }
        Iterator it6 = arrayList4.iterator();
        while (it6.hasNext()) {
            e eVar3 = (e) it6.next();
            eVar3.getClass();
            this.f371753d.add(eVar3);
        }
    }

    public h j(int i16, String str) {
        ArrayList arrayList;
        h hVar;
        int i17 = 0;
        while (true) {
            arrayList = this.f371751b;
            if (i17 >= arrayList.size()) {
                hVar = null;
                break;
            }
            if (((h) arrayList.get(i17)).f371713a == i16) {
                hVar = (h) arrayList.get(i17);
                break;
            }
            i17++;
        }
        if (hVar == null) {
            hVar = new h(i16, str);
            hVar.f371721i = this;
            arrayList.add(hVar);
        }
        this.f371752c = hVar;
        return hVar;
    }

    public final void k(int i16) {
        int iMax = -1;
        for (int i17 = 0; i17 < q.values().length; i17++) {
            iMax = Math.max(q.values()[i17].f371768d, iMax);
        }
        int[] iArr = new int[iMax + 1];
        this.f371754e = iArr;
        Arrays.fill(iArr, -1);
        for (int i18 = 0; i18 < q.values().length; i18++) {
            this.f371754e[q.values()[i18].f371768d] = q.values()[i18].f371769e;
        }
        int[] iArr2 = this.f371754e;
        q qVar = q.OBJECT;
        iArr2[2] = i16;
        this.f371755f = (-1) >>> ((8 - i16) << 3);
    }
}
