package ri5;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ph5.c0;

/* loaded from: classes14.dex */
public final class o {

    /* renamed from: b, reason: collision with root package name */
    public static final o f346435b = new o(c0.i(i.f346427c, l.f346430c, j.f346428c, k.f346429c));

    /* renamed from: a, reason: collision with root package name */
    public final Map f346436a;

    public o(List kinds) {
        kotlin.jvm.internal.o.g(kinds, "kinds");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : kinds) {
            sj5.c cVar = ((m) obj).f346431a;
            Object arrayList = linkedHashMap.get(cVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(cVar, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f346436a = linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x001c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ri5.n a(sj5.c r11, java.lang.String r12) {
        /*
            r10 = this;
            java.lang.String r0 = "packageFqName"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.String r0 = "className"
            kotlin.jvm.internal.o.g(r12, r0)
            java.util.Map r0 = r10.f346436a
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r11 = r0.get(r11)
            java.util.List r11 = (java.util.List) r11
            r0 = 0
            if (r11 != 0) goto L18
            return r0
        L18:
            java.util.Iterator r11 = r11.iterator()
        L1c:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L7e
            java.lang.Object r1 = r11.next()
            ri5.m r1 = (ri5.m) r1
            java.lang.String r2 = r1.f346432b
            r3 = 0
            boolean r2 = wk5.i0.w(r12, r2, r3)
            if (r2 == 0) goto L1c
            java.lang.String r2 = r1.f346432b
            int r2 = r2.length()
            java.lang.String r2 = r12.substring(r2)
            java.lang.String r4 = "substring(...)"
            kotlin.jvm.internal.o.f(r2, r4)
            int r4 = r2.length()
            r5 = 1
            if (r4 != 0) goto L49
            r4 = r5
            goto L4a
        L49:
            r4 = r3
        L4a:
            if (r4 == 0) goto L4e
        L4c:
            r2 = r0
            goto L72
        L4e:
            int r4 = r2.length()
            r6 = r3
            r7 = r6
        L54:
            if (r6 >= r4) goto L6e
            char r8 = r2.charAt(r6)
            int r8 = r8 + (-48)
            if (r8 < 0) goto L64
            r9 = 10
            if (r8 >= r9) goto L64
            r9 = r5
            goto L65
        L64:
            r9 = r3
        L65:
            if (r9 != 0) goto L68
            goto L4c
        L68:
            int r7 = r7 * 10
            int r7 = r7 + r8
            int r6 = r6 + 1
            goto L54
        L6e:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)
        L72:
            if (r2 == 0) goto L1c
            int r11 = r2.intValue()
            ri5.n r12 = new ri5.n
            r12.<init>(r1, r11)
            return r12
        L7e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ri5.o.a(sj5.c, java.lang.String):ri5.n");
    }
}
