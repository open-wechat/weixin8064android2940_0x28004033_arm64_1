package xl3;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: a */
    public static final d f424706a = new d();

    /* renamed from: b */
    public static final Map f424707b = Collections.synchronizedMap(new HashMap());

    public static final cm3.i a(long j16) {
        cm3.i iVar;
        Map cacheRingtoneItem = f424707b;
        kotlin.jvm.internal.o.f(cacheRingtoneItem, "cacheRingtoneItem");
        synchronized (cacheRingtoneItem) {
            iVar = (cm3.i) cacheRingtoneItem.get(Long.valueOf(j16));
        }
        return iVar;
    }

    public static final void c(long j16, cm3.i info) {
        kotlin.jvm.internal.o.g(info, "info");
        Map cacheRingtoneItem = f424707b;
        kotlin.jvm.internal.o.f(cacheRingtoneItem, "cacheRingtoneItem");
        synchronized (cacheRingtoneItem) {
            kotlin.jvm.internal.o.f(cacheRingtoneItem, "cacheRingtoneItem");
            cacheRingtoneItem.put(Long.valueOf(j16), info);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(cm3.i r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xl3.d.b(cm3.i, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
