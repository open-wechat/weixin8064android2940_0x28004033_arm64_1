package com.tencent.mm.plugin.finder.storage;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class r20 {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f120316a = oh5.h.a(p20.f120207d);

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f120317b = oh5.h.a(q20.f120258d);

    /* renamed from: c, reason: collision with root package name */
    public boolean f120318c;

    public r20() {
        b();
    }

    public static final String a(r20 r20Var, String str) {
        if (!((Boolean) ((oh5.n) r20Var.f120316a).getValue()).booleanValue()) {
            return str + " size=" + r20Var.c().size();
        }
        StringBuilder sb6 = new StringBuilder(str);
        Iterator it = r20Var.c().entrySet().iterator();
        while (it.hasNext()) {
            sb6.append(((Map.Entry) it.next()).getValue());
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final synchronized void b() {
        if (!this.f120318c) {
            try {
                ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).aa(new o20(this));
                this.f120318c = true;
            } catch (IllegalStateException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderConfigInitExptData", "addFinderInitCallback err, " + e16.getMessage(), null);
            } catch (nt0.c e17) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderConfigInitExptData", "addFinderInitCallback err, " + e17.getMessage(), null);
            }
        }
    }

    public final ConcurrentHashMap c() {
        return (ConcurrentHashMap) ((oh5.n) this.f120317b).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0060 A[PHI: r0
  0x0060: PHI (r0v35 java.lang.String) = (r0v8 java.lang.String), (r0v38 java.lang.String) binds: [B:45:0x00af, B:18:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(int r9, java.lang.String r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.storage.r20.d(int, java.lang.String, java.lang.Object):java.lang.Object");
    }
}
