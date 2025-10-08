package si;

import com.tencent.matrix.trace.core.AppMethodBeat;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;

/* loaded from: classes11.dex */
public abstract class e {
    public static int a(LinkedList linkedList, pi.a aVar) {
        if (AppMethodBeat.isDev) {
            Objects.toString(aVar);
        }
        pi.a aVar2 = !linkedList.isEmpty() ? (pi.a) linkedList.peek() : null;
        if (aVar2 != null && aVar2.f327454a == aVar.f327454a) {
            int i16 = aVar2.f327456c;
            int i17 = aVar.f327456c;
            if (i16 == i17 && i17 != 0) {
                int i18 = aVar.f327455b;
                if (i18 == 5000) {
                    i18 = aVar2.f327455b;
                }
                aVar.f327455b = i18;
                aVar2.f327457d++;
                int i19 = (int) (aVar2.f327455b + i18);
                aVar2.f327455b = i19;
                return i19;
            }
        }
        linkedList.push(aVar);
        return aVar.f327455b;
    }

    public static String b(List list, long j16) {
        StringBuilder sb6 = new StringBuilder();
        long j17 = (long) (j16 * 0.3f);
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            pi.a aVar = (pi.a) it.next();
            if (aVar.f327455b >= j17) {
                linkedList.add(aVar);
            }
        }
        Collections.sort(linkedList, new b());
        if (linkedList.isEmpty() && !list.isEmpty()) {
            linkedList.add((pi.a) list.get(0));
        } else if (linkedList.size() > 1 && ((pi.a) linkedList.peek()).f327454a == 1048574) {
            linkedList.removeFirst();
        }
        Iterator it5 = linkedList.iterator();
        if (it5.hasNext()) {
            sb6.append(((pi.a) it5.next()).f327454a + "|");
        }
        return sb6.toString();
    }

    public static long c(LinkedList linkedList, StringBuilder sb6, StringBuilder sb7) {
        sb7.append("|*\t\tTraceStack:");
        sb7.append("\n");
        sb7.append("|*\t\t[id count cost]");
        sb7.append("\n");
        Iterator it = linkedList.iterator();
        long j16 = 0;
        while (it.hasNext()) {
            pi.a aVar = (pi.a) it.next();
            sb6.append(aVar.toString());
            sb6.append('\n');
            sb7.append("|*\t\t");
            StringBuffer stringBuffer = new StringBuffer();
            for (int i16 = 0; i16 < aVar.f327456c; i16++) {
                stringBuffer.append('.');
            }
            sb7.append(stringBuffer.toString() + aVar.f327454a + " " + aVar.f327457d + " " + aVar.f327455b);
            sb7.append('\n');
            int i17 = aVar.f327455b;
            if (j16 < i17) {
                j16 = i17;
            }
        }
        return j16;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0025 A[PHI: r3 r7
  0x0025: PHI (r3v38 boolean) = (r3v1 boolean), (r3v14 boolean), (r3v35 boolean) binds: [B:143:0x0023, B:165:0x0063, B:155:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x0025: PHI (r7v20 int) = (r7v1 int), (r7v17 int), (r7v1 int) binds: [B:143:0x0023, B:165:0x0063, B:155:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0047 A[PHI: r3
  0x0047: PHI (r3v14 boolean) = (r3v1 boolean), (r3v35 boolean) binds: [B:146:0x002b, B:155:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(long[] r26, java.util.LinkedList r27, boolean r28, long r29) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: si.e.d(long[], java.util.LinkedList, boolean, long):void");
    }

    public static void e(d dVar, LinkedList linkedList) {
        for (int i16 = 0; i16 < dVar.f356501c.size(); i16++) {
            d dVar2 = (d) dVar.f356501c.get(i16);
            if (dVar2 != null) {
                pi.a aVar = dVar2.f356499a;
                if (aVar != null) {
                    linkedList.add(aVar);
                }
                if (!dVar2.f356501c.isEmpty()) {
                    e(dVar2, linkedList);
                }
            }
        }
    }

    public static void f(List list, int i16, c cVar) {
        if (i16 < 0) {
            list.clear();
            return;
        }
        int size = list.size();
        int i17 = 1;
        while (size > i16) {
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                if (cVar.b(((pi.a) listIterator.previous()).f327455b, i17)) {
                    listIterator.remove();
                    size--;
                    if (size <= i16) {
                        return;
                    }
                }
            }
            size = list.size();
            i17++;
            if (cVar.a() < i17) {
                break;
            }
        }
        int size2 = list.size();
        if (size2 > i16) {
            cVar.c(list, size2);
        }
    }
}
