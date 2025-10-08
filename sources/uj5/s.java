package uj5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public abstract class s extends v implements i0 {

    /* renamed from: d */
    public final n f373513d;

    public s() {
        this.f373513d = new n();
    }

    public boolean d() {
        int i16 = 0;
        while (true) {
            n nVar = this.f373513d;
            w0 w0Var = nVar.f373494a;
            if (i16 >= w0Var.f373535e.size()) {
                Iterator it = w0Var.c().iterator();
                while (it.hasNext()) {
                    if (!nVar.f((Map.Entry) it.next())) {
                        return false;
                    }
                }
                return true;
            }
            if (!nVar.f((Map.Entry) w0Var.f373535e.get(i16))) {
                return false;
            }
            i16++;
        }
    }

    public int e() {
        w0 w0Var;
        int i16 = 0;
        int iD = 0;
        while (true) {
            w0Var = this.f373513d.f373494a;
            if (i16 >= w0Var.f373535e.size()) {
                break;
            }
            Map.Entry entry = (Map.Entry) w0Var.f373535e.get(i16);
            iD += n.d((m) entry.getKey(), entry.getValue());
            i16++;
        }
        for (Map.Entry entry2 : w0Var.c()) {
            iD += n.d((m) entry2.getKey(), entry2.getValue());
        }
        return iD;
    }

    public final Object f(u uVar) {
        k(uVar);
        n nVar = this.f373513d;
        t tVar = uVar.f373526d;
        Object objE = nVar.e(tVar);
        if (objE == null) {
            return uVar.f373524b;
        }
        if (!tVar.f373518f) {
            return uVar.a(objE);
        }
        if (tVar.f373517e.f373460d != h1.ENUM) {
            return objE;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) objE).iterator();
        while (it.hasNext()) {
            arrayList.add(uVar.a(it.next()));
        }
        return arrayList;
    }

    public final boolean g(u uVar) {
        k(uVar);
        n nVar = this.f373513d;
        nVar.getClass();
        t tVar = uVar.f373526d;
        if (tVar.f373518f) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return nVar.f373494a.get(tVar) != null;
    }

    public void h() {
        this.f373513d.g();
    }

    public r i() {
        return new r(this, false, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean j(uj5.h r9, uj5.j r10, uj5.l r11, int r12) throws uj5.z {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uj5.s.j(uj5.h, uj5.j, uj5.l, int):boolean");
    }

    public final void k(u uVar) {
        if (uVar.f373523a != getDefaultInstanceForType()) {
            throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
        }
    }

    public s(q qVar) {
        qVar.f373508e.g();
        qVar.f373509f = false;
        this.f373513d = qVar.f373508e;
    }
}
