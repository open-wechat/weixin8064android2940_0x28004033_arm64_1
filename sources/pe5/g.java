package pe5;

import he5.n0;
import he5.u;
import he5.y;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes15.dex */
public class g extends j {

    /* renamed from: d */
    public final y f326793d;

    /* renamed from: e */
    public final n0 f326794e;

    /* renamed from: f */
    public final u f326795f;

    /* renamed from: g */
    public List f326796g;

    public g(qe5.a aVar, y yVar, y yVar2, re5.i iVar) {
        super(aVar, yVar, iVar);
        this.f326793d = null;
        this.f326794e = null;
        this.f326795f = null;
        this.f326796g = null;
        if (yVar2 != null) {
            this.f326793d = yVar2;
            n0 n0Var = yVar2.f261055a.f261023g;
            this.f326794e = n0Var;
            this.f326795f = yVar2.d(n0Var);
            this.f326796g = new ArrayList(512);
        }
    }

    @Override // pe5.j
    public Comparable a(re5.f fVar, Comparable comparable) {
        int i16;
        int i17;
        int i18;
        int i19;
        he5.i iVar = (he5.i) comparable;
        fVar.getClass();
        int iG = fVar.g(iVar.f260978e);
        int iG2 = fVar.g(iVar.f260980g);
        re5.i iVar2 = (re5.i) fVar;
        me5.b bVar = iVar2.f344688h;
        int i26 = iVar.f260981h;
        int iE = bVar.e(i26);
        if (iE < 0) {
            if (i26 >= 0 && iVar2.f344704x.a(i26)) {
                i26 = -1;
            }
            i16 = i26;
        } else {
            i16 = bVar.f304618e[iE];
        }
        int iF = fVar.f(iVar.f260982i);
        me5.b bVar2 = iVar2.f344692l;
        int i27 = iVar.f260983m;
        int iE2 = bVar2.e(i27);
        if (iE2 < 0) {
            if (i27 >= 0 && iVar2.B.a(i27)) {
                i27 = -1;
            }
            i17 = i27;
        } else {
            i17 = bVar2.f304618e[iE2];
        }
        me5.b bVar3 = iVar2.f344694n;
        int i28 = iVar.f260984n;
        int iE3 = bVar3.e(i28);
        if (iE3 < 0) {
            if (i28 >= 0 && iVar2.D.a(i28)) {
                i28 = -1;
            }
            i18 = i28;
        } else {
            i18 = bVar3.f304618e[iE3];
        }
        me5.b bVar4 = iVar2.f344693m;
        int i29 = iVar.f260985o;
        int iE4 = bVar4.e(i29);
        if (iE4 < 0) {
            i19 = (i29 < 0 || !iVar2.C.a(i29)) ? i29 : -1;
        } else {
            i19 = bVar4.f304618e[iE4];
        }
        return new he5.i(iVar.f261010d, iG, iVar.f260979f, iG2, i16, iF, i17, i18, i19);
    }

    @Override // pe5.j
    public n0 c(y yVar) {
        return yVar.f261055a.f261023g;
    }

    @Override // pe5.j
    public Comparable e(ie5.b bVar) {
        return bVar.h();
    }

    @Override // pe5.j
    public void f() {
        int i16;
        short[] sArr;
        List<he5.i> list = this.f326796g;
        HashMap map = new HashMap(list.size() + 8);
        HashMap map2 = new HashMap(list.size() + 8);
        me5.b bVar = new me5.b(list.size() + 8);
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            he5.i iVar = (he5.i) it.next();
            map.put(Integer.valueOf(iVar.f260978e), iVar);
            int i17 = iVar.f260978e;
            map2.put(Integer.valueOf(i17), new ArrayList(8));
            bVar.g(i17, 0);
        }
        for (he5.i iVar2 : list) {
            boolean zContainsKey = map.containsKey(Integer.valueOf(iVar2.f260980g));
            int i18 = iVar2.f260978e;
            if (zContainsKey) {
                ((List) map2.get(Integer.valueOf(iVar2.f260980g))).add(Integer.valueOf(i18));
                bVar.g(i18, bVar.d(i18) + 1);
            }
            y yVar = this.f326793d;
            yVar.getClass();
            int i19 = iVar2.f260981h;
            if (i19 == 0) {
                sArr = y.f261054e;
            } else {
                int i26 = yVar.f261057c.getInt(i19);
                if (i26 <= 0) {
                    throw new AssertionError("Unexpected interfaces list size: " + i26);
                }
                int i27 = i19 + 4;
                short[] sArr2 = new short[i26];
                for (int i28 = 0; i28 < i26; i28++) {
                    sArr2[i28] = yVar.f261057c.getShort(i27);
                    i27 += 2;
                }
                sArr = sArr2;
            }
            for (short s16 : sArr) {
                if (map.containsKey(Integer.valueOf(s16))) {
                    ((List) map2.get(Integer.valueOf(s16))).add(Integer.valueOf(i18));
                    bVar.g(i18, bVar.d(i18) + 1);
                }
            }
        }
        ArrayDeque arrayDeque = new ArrayDeque(64);
        for (i16 = 0; i16 < bVar.f304619f; i16++) {
            int i29 = bVar.f304617d[i16];
            if (bVar.f304618e[i16] == 0) {
                arrayDeque.offer(Integer.valueOf(i29));
            }
        }
        ArrayList<he5.i> arrayList = new ArrayList();
        while (!arrayDeque.isEmpty()) {
            int iIntValue = ((Integer) arrayDeque.poll()).intValue();
            arrayList.add(map.get(Integer.valueOf(iIntValue)));
            Iterator it5 = ((List) map2.get(Integer.valueOf(iIntValue))).iterator();
            while (it5.hasNext()) {
                int iIntValue2 = ((Integer) it5.next()).intValue();
                int iD = bVar.d(iIntValue2) - 1;
                bVar.g(iIntValue2, iD);
                if (iD == 0) {
                    arrayDeque.offer(Integer.valueOf(iIntValue2));
                }
            }
        }
        if (arrayList.size() != list.size()) {
            throw new IllegalStateException("Illegal dex format, there's at least one loop in class inheritance graph.");
        }
        this.f326796g = arrayList;
        for (he5.i iVar3 : arrayList) {
            u uVar = this.f326795f;
            uVar.A(uVar.f261050f.f261055a.f261023g, true);
            uVar.f269619a.position();
            uVar.w(iVar3.f260978e);
            uVar.w(iVar3.f260979f);
            uVar.w(iVar3.f260980g);
            uVar.w(iVar3.f260981h);
            uVar.w(iVar3.f260982i);
            uVar.w(iVar3.f260983m);
            uVar.w(iVar3.f260984n);
            uVar.w(iVar3.f260985o);
        }
    }

    @Override // pe5.j
    public int i(Comparable comparable) {
        this.f326794e.f261013f++;
        this.f326796g.add((he5.i) comparable);
        return 0;
    }
}
