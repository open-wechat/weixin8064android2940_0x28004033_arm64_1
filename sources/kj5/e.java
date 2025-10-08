package kj5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public abstract class e {
    public final void a(Object obj, List list, di5.l lVar) {
        list.add(obj);
        Iterable iterable = (Iterable) lVar.invoke(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next(), list, lVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00da  */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kj5.o b(nk5.n r8) {
        /*
            r7 = this;
            lk5.w r0 = lk5.w.f298643a
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.o.g(r8, r1)
            boolean r2 = r8 instanceof gj5.o1
            r3 = 0
            if (r2 != 0) goto Ld
            return r3
        Ld:
            java.util.List r8 = lk5.b.x(r0, r8)
            boolean r2 = r8.isEmpty()
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L1a
            goto L32
        L1a:
            java.util.Iterator r2 = r8.iterator()
        L1e:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L32
            java.lang.Object r6 = r2.next()
            nk5.i r6 = (nk5.i) r6
            boolean r6 = lk5.b.H(r0, r6)
            if (r6 != 0) goto L1e
            r2 = r4
            goto L33
        L32:
            r2 = r5
        L33:
            if (r2 == 0) goto L36
            return r3
        L36:
            boolean r2 = r8.isEmpty()
            if (r2 == 0) goto L3d
            goto L5a
        L3d:
            java.util.Iterator r2 = r8.iterator()
        L41:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L5a
            java.lang.Object r6 = r2.next()
            nk5.i r6 = (nk5.i) r6
            kj5.n r6 = r7.c(r6)
            if (r6 == 0) goto L55
            r6 = r5
            goto L56
        L55:
            r6 = r4
        L56:
            if (r6 == 0) goto L41
            r2 = r5
            goto L5b
        L5a:
            r2 = r4
        L5b:
            if (r2 == 0) goto L5f
            r2 = r8
            goto Laf
        L5f:
            boolean r2 = r8.isEmpty()
            if (r2 == 0) goto L66
            goto L88
        L66:
            java.util.Iterator r2 = r8.iterator()
        L6a:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L88
            java.lang.Object r6 = r2.next()
            nk5.i r6 = (nk5.i) r6
            kotlin.jvm.internal.o.g(r6, r1)
            kk5.o0 r6 = (kk5.o0) r6
            kk5.o0 r6 = kk5.b3.a(r6)
            if (r6 == 0) goto L83
            r6 = r5
            goto L84
        L83:
            r6 = r4
        L84:
            if (r6 == 0) goto L6a
            r2 = r5
            goto L89
        L88:
            r2 = r4
        L89:
            if (r2 == 0) goto Lde
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r3 = r8.iterator()
        L94:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto Laf
            java.lang.Object r6 = r3.next()
            nk5.i r6 = (nk5.i) r6
            kotlin.jvm.internal.o.g(r6, r1)
            kk5.o0 r6 = (kk5.o0) r6
            kk5.o0 r6 = kk5.b3.a(r6)
            if (r6 == 0) goto L94
            r2.add(r6)
            goto L94
        Laf:
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto Lb6
            goto Lce
        Lb6:
            java.util.Iterator r1 = r2.iterator()
        Lba:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Lce
            java.lang.Object r3 = r1.next()
            nk5.i r3 = (nk5.i) r3
            boolean r3 = lk5.b.N(r0, r3)
            if (r3 != 0) goto Lba
            r0 = r4
            goto Lcf
        Lce:
            r0 = r5
        Lcf:
            if (r0 == 0) goto Ld4
            kj5.n r0 = kj5.n.f290764e
            goto Ld6
        Ld4:
            kj5.n r0 = kj5.n.f290765f
        Ld6:
            kj5.o r3 = new kj5.o
            if (r2 == r8) goto Ldb
            r4 = r5
        Ldb:
            r3.<init>(r0, r4)
        Lde:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kj5.e.b(nk5.n):kj5.o");
    }

    public final n c(nk5.i iVar) {
        lk5.w wVar = lk5.w.f298643a;
        if (lk5.b.L(wVar, wVar.c0(iVar))) {
            return n.f290764e;
        }
        if (lk5.b.L(wVar, wVar.h(iVar))) {
            return null;
        }
        return n.f290765f;
    }

    public final List d(nk5.i iVar) {
        lk5.w wVar = lk5.w.f298643a;
        fj5.l lVar = ((c1) this).f290718c;
        cj5.l0 l0Var = (cj5.l0) lVar.f229903d.getValue();
        cj5.e eVar = lVar.f229900a.f229882q;
        kotlin.jvm.internal.o.g(iVar, "<this>");
        a aVar = new a(iVar, eVar.b(l0Var, ((kk5.o0) iVar).getAnnotations()), null);
        d dVar = new d(this, wVar);
        ArrayList arrayList = new ArrayList(1);
        a(aVar, arrayList, dVar);
        return arrayList;
    }
}
