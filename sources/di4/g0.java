package di4;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class g0 implements ci4.j {

    /* renamed from: a, reason: collision with root package name */
    public final fi4.i f211754a;

    public g0(fi4.i data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f211754a = data;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    @Override // ci4.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a() {
        /*
            r4 = this;
            fi4.i r0 = r4.f211754a
            ki4.d0 r0 = (ki4.d0) r0
            boolean r1 = r0.f290367e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L3b
            java.util.List r0 = r0.f290365c
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L1a
            r1 = r0
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L1a
            goto L36
        L1a:
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r0 = r0.iterator()
        L20:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L36
            java.lang.Object r1 = r0.next()
            fi4.j r1 = (fi4.j) r1
            ki4.e0 r1 = (ki4.e0) r1
            boolean r1 = r1.c()
            if (r1 == 0) goto L20
            r0 = r2
            goto L37
        L36:
            r0 = r3
        L37:
            if (r0 == 0) goto L3b
            r0 = r2
            goto L3c
        L3b:
            r0 = r3
        L3c:
            if (r0 == 0) goto L4a
            java.util.List r0 = r4.getItems()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            int r3 = r0 + 1
        L4a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: di4.g0.a():int");
    }

    @Override // ci4.j
    public List getItems() {
        ArrayList arrayList = new ArrayList();
        fi4.i iVar = this.f211754a;
        arrayList.add(new ei4.a(iVar));
        List list = ((ki4.d0) iVar).f290365c;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((ki4.e0) ((fi4.j) obj)).c()) {
                arrayList2.add(obj);
            }
        }
        arrayList.add(new f0(iVar, arrayList2, ((ArrayList) ((ki4.d0) iVar).f290365c).size() > 4));
        return arrayList;
    }
}
