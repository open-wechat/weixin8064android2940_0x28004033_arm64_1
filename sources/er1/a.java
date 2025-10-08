package er1;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes14.dex */
public abstract class a {
    public static List a(cr1.b bVar) {
        if (bVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(bVar.f205513j);
        Iterator it = ((CopyOnWriteArrayList) bVar.f205512i).iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference != null && weakReference.get() != null) {
                arrayList.add((tq1.a) weakReference.get());
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Map b(java.lang.String r7, cr1.b r8) {
        /*
            r0 = 0
            if (r8 != 0) goto L4
            return r0
        L4:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.List r2 = a(r8)
            java.lang.String r3 = "Amoeba.PageDataEntityWrapper"
            if (r2 == 0) goto L75
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r4 = r2.size()
            if (r4 <= 0) goto L75
            java.util.Iterator r8 = r2.iterator()
        L1d:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto Lf5
            java.lang.Object r2 = r8.next()
            tq1.a r2 = (tq1.a) r2
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.util.Map r4 = r2.b(r7)     // Catch: java.lang.Exception -> L33
            goto L49
        L33:
            r2 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "[getPageDynamicParams] getDynamicParams throw Exception : "
            r5.<init>(r6)
            java.lang.String r2 = r2.getMessage()
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r3, r2, r0)
        L49:
            if (r4 == 0) goto L1d
            int r2 = r4.size()
            if (r2 <= 0) goto L1d
            java.util.Set r2 = r4.keySet()
            java.util.Iterator r2 = r2.iterator()
        L59:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L1d
            java.lang.Object r5 = r2.next()
            java.lang.String r5 = (java.lang.String) r5
            boolean r6 = ym5.l.e(r5)
            if (r6 != 0) goto L59
            java.lang.Object r6 = r4.get(r5)
            if (r6 == 0) goto L59
            r1.put(r5, r6)
            goto L59
        L75:
            java.lang.String r2 = "biz_out"
            boolean r2 = ym5.l.c(r7, r2)
            if (r2 == 0) goto L83
            java.util.Map r7 = r8.f205522s
            r1.putAll(r7)
            goto L9f
        L83:
            java.lang.String r2 = "session_out"
            boolean r2 = ym5.l.c(r7, r2)
            if (r2 == 0) goto L92
            java.util.Map r7 = r8.f205523t
            r1.putAll(r7)
            goto L9f
        L92:
            java.lang.String r2 = "page_out"
            boolean r7 = ym5.l.c(r7, r2)
            if (r7 == 0) goto L9f
            java.util.Map r7 = r8.f205524u
            r1.putAll(r7)
        L9f:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r2 = "[getPageDynamicParams] fail, pageName : "
            r7.<init>(r2)
            java.lang.String r2 = r8.f205505b
            r7.append(r2)
            java.lang.String r2 = ", dynamicParam is null"
            r7.append(r2)
            java.lang.String r7 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r3, r7, r0)
            java.lang.String r7 = r8.f205505b
            boolean r8 = wr1.a.a()
            if (r8 != 0) goto Lc0
            goto Lf5
        Lc0:
            boolean r8 = ym5.l.e(r7)
            if (r8 == 0) goto Lc7
            goto Lf5
        Lc7:
            java.util.List r8 = wr1.a.f416787e
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            boolean r0 = r8.contains(r7)
            if (r0 == 0) goto Ld2
            goto Lf5
        Ld2:
            int r0 = r8.size()
            r2 = 10
            if (r0 <= r2) goto Lde
            r0 = 0
            r8.remove(r0)
        Lde:
            r8.add(r7)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.lang.String r0 = "6"
            r8.add(r0)
            r8.add(r7)
            com.tencent.mm.plugin.report.service.g0 r7 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r0 = 24504(0x5fb8, float:3.4337E-41)
            r7.l(r0, r8)
        Lf5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: er1.a.b(java.lang.String, cr1.b):java.util.Map");
    }
}
