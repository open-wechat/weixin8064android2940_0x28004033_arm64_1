package com.tencent.mm.plugin.appbrand.appcache;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class e6 {

    /* renamed from: a, reason: collision with root package name */
    public static final e6 f71130a = new e6();

    public final Object a(List list, di5.l selector) {
        kotlin.jvm.internal.o.g(list, "list");
        kotlin.jvm.internal.o.g(selector, "selector");
        ArrayList arrayList = new ArrayList(list.size());
        for (Object obj : list) {
            arrayList.add(new d6(obj, f71130a.b((String) selector.invoke(obj))));
        }
        ph5.g0.t(arrayList, new c6());
        return ((d6) ph5.n0.g0(arrayList)).f71108a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int[] b(java.lang.String r11) {
        /*
            r10 = this;
            r0 = 0
            int[] r1 = new int[]{r0, r0, r0}
            r2 = 0
            java.lang.String r3 = " -> "
            java.lang.String r4 = "splitVersionArray, "
            java.lang.String r5 = "Luggage.SEMVER"
            if (r11 == 0) goto L19
            int r6 = r11.length()     // Catch: java.lang.Throwable -> L17
            if (r6 != 0) goto L15
            goto L19
        L15:
            r6 = r0
            goto L1a
        L17:
            r0 = move-exception
            goto L69
        L19:
            r6 = 1
        L1a:
            if (r6 == 0) goto L36
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r4)
            r0.append(r11)
            r0.append(r3)
            java.lang.String r11 = java.util.Arrays.toString(r1)
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r11, r2)
            return r1
        L36:
            java.lang.String r6 = "."
            java.lang.String[] r6 = ym5.l.q(r11, r6)     // Catch: java.lang.Throwable -> L17
            r7 = r0
        L3d:
            r8 = 3
            if (r7 >= r8) goto L4f
            int r8 = r6.length     // Catch: java.lang.Throwable -> L17
            int r9 = r7 + 1
            if (r8 < r9) goto L4d
            r8 = r6[r7]     // Catch: java.lang.Throwable -> L17
            int r8 = com.tencent.mm.sdk.platformtools.x8.O(r8, r0)     // Catch: java.lang.Throwable -> L17
            r1[r7] = r8     // Catch: java.lang.Throwable -> L17
        L4d:
            r7 = r9
            goto L3d
        L4f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r4)
            r0.append(r11)
            r0.append(r3)
            java.lang.String r11 = java.util.Arrays.toString(r1)
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r11, r2)
            return r1
        L69:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r4)
            r6.append(r11)
            r6.append(r3)
            java.lang.String r11 = java.util.Arrays.toString(r1)
            r6.append(r11)
            java.lang.String r11 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r11, r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.e6.b(java.lang.String):int[]");
    }
}
