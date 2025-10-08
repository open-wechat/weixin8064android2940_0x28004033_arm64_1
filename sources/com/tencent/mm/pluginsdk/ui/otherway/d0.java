package com.tencent.mm.pluginsdk.ui.otherway;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.fi6;
import wq4.o85;
import wq4.us5;

/* loaded from: classes6.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final d0 f180499a = new d0();

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.content.Context r8, android.content.Intent r9, java.util.HashSet r10, java.util.ArrayList r11) {
        /*
            r7 = this;
            android.content.pm.PackageManager r0 = r8.getPackageManager()
            r1 = 131072(0x20000, float:1.83671E-40)
            java.util.List r0 = r0.queryIntentActivities(r9, r1)
            kotlin.jvm.internal.o.d(r0)
            java.util.Iterator r0 = r0.iterator()
        L11:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L68
            java.lang.Object r1 = r0.next()
            android.content.pm.ResolveInfo r1 = (android.content.pm.ResolveInfo) r1
            android.content.pm.ActivityInfo r2 = r1.activityInfo
            java.lang.String r2 = r2.packageName
            boolean r3 = r10.contains(r2)
            if (r3 != 0) goto L11
            com.tencent.mm.pluginsdk.ui.otherway.v r3 = new com.tencent.mm.pluginsdk.ui.otherway.v
            r3.<init>()
            r3.f180591d = r1
            android.content.pm.ActivityInfo r4 = r1.activityInfo
            android.content.pm.ApplicationInfo r4 = r4.applicationInfo
            r5 = 1
            if (r4 == 0) goto L4b
            android.content.pm.PackageManager r6 = r8.getPackageManager()
            java.lang.CharSequence r4 = r6.getApplicationLabel(r4)
            kotlin.jvm.internal.o.d(r4)
            boolean r6 = wk5.n0.K(r4)
            r6 = r6 ^ r5
            if (r6 == 0) goto L48
            goto L49
        L48:
            r4 = 0
        L49:
            if (r4 != 0) goto L59
        L4b:
            android.content.pm.ActivityInfo r1 = r1.activityInfo
            android.content.pm.PackageManager r4 = r8.getPackageManager()
            java.lang.CharSequence r1 = r1.loadLabel(r4)
            java.lang.String r4 = r1.toString()
        L59:
            r3.f180592e = r4
            r3.f180596i = r5
            r3.f180598n = r5
            r3.f180599o = r9
            r11.add(r3)
            r10.add(r2)
            goto L11
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.otherway.d0.a(android.content.Context, android.content.Intent, java.util.HashSet, java.util.ArrayList):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList b(android.content.Context r7, dj.b0 r8, int r9, android.content.Intent r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.otherway.d0.b(android.content.Context, dj.b0, int, android.content.Intent, java.lang.String):java.util.ArrayList");
    }

    public final long c(u info, HashMap recentUseAppTime) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(recentUseAppTime, "recentUseAppTime");
        Long l16 = (Long) recentUseAppTime.get(info.b());
        if (l16 != null) {
            return l16.longValue();
        }
        int iH = info.h();
        if (iH != 2) {
            if (iH == 3) {
                return 2L;
            }
            if (iH == 4) {
                return 1L;
            }
            if (iH != 5) {
                return iH != 7 ? 0L : 6L;
            }
        }
        return 4L;
    }

    public final ArrayList d(ArrayList dataList, String str) {
        Object next;
        kotlin.jvm.internal.o.g(dataList, "dataList");
        if (str == null || str.length() == 0) {
            return new ArrayList();
        }
        r4 r4VarI = r4.I("recent_use_app_mmkv", 2, null);
        us5 us5Var = new us5();
        byte[] bArrJ = r4VarI.j("shortcut:" + str);
        if (bArrJ != null) {
            us5Var.parseFrom(bArrJ);
        }
        LinkedList<String> appList = us5Var.f411930d;
        kotlin.jvm.internal.o.f(appList, "appList");
        ArrayList arrayList = new ArrayList();
        for (String str2 : appList) {
            Iterator it = dataList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((u) next).b(), str2)) {
                    break;
                }
            }
            u uVar = (u) next;
            if (uVar != null) {
                arrayList.add(uVar);
            }
        }
        return arrayList;
    }

    public final void e(ArrayList dataList, String str) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        r4 r4VarI = r4.I("recent_use_app_mmkv", 2, null);
        o85 o85Var = new o85();
        byte[] bArrJ = r4VarI.j(str);
        if (bArrJ != null) {
            o85Var.parseFrom(bArrJ);
        }
        LinkedList<fi6> linkedList = o85Var.f406379d;
        if (linkedList != null) {
            for (fi6 fi6Var : linkedList) {
                map2.put(fi6Var.f399108d, Long.valueOf(fi6Var.f399109e));
            }
        }
        StringBuilder sb6 = new StringBuilder("mimeType: ");
        sb6.append(str);
        sb6.append(", getRecentUseApp: ");
        ArrayList arrayList = new ArrayList(map2.size());
        for (Map.Entry entry : map2.entrySet()) {
            arrayList.add(((String) entry.getKey()) + "->" + ((Number) entry.getValue()).longValue());
        }
        sb6.append(ph5.n0.e0(arrayList, ", ", null, null, 0, null, null, 62, null));
        m2.j("MicroMsg.OpenByOtherMMKV", sb6.toString(), null);
        map.putAll(map2);
        ph5.g0.t(dataList, new a0(new c0(new b0(new z()), map)));
    }
}
