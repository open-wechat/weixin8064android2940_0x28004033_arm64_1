package xl3;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;
import yq4.n0;

/* loaded from: classes9.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f424698a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f424699b = Collections.synchronizedMap(new HashMap());

    public static final cm3.i a(long j16) {
        cm3.i iVar;
        Map cacheFriendRingtoneItem = f424699b;
        kotlin.jvm.internal.o.f(cacheFriendRingtoneItem, "cacheFriendRingtoneItem");
        synchronized (cacheFriendRingtoneItem) {
            iVar = (cm3.i) cacheFriendRingtoneItem.get(Long.valueOf(j16));
        }
        return iVar;
    }

    public static final void d(long j16, cm3.i info) {
        kotlin.jvm.internal.o.g(info, "info");
        Map cacheFriendRingtoneItem = f424699b;
        kotlin.jvm.internal.o.f(cacheFriendRingtoneItem, "cacheFriendRingtoneItem");
        synchronized (cacheFriendRingtoneItem) {
            kotlin.jvm.internal.o.f(cacheFriendRingtoneItem, "cacheFriendRingtoneItem");
            cacheFriendRingtoneItem.put(Long.valueOf(j16), info);
        }
        if (info.j()) {
            d.c(info.f25290o, info);
        }
    }

    public final Object b(long j16, cm3.i iVar, Continuation continuation) {
        if (iVar == null) {
            return iVar;
        }
        n0 n0Var = iVar.f25281f;
        if (!(n0Var != null && n0Var.f438784d == 2)) {
            if (n0Var != null && n0Var.f438784d == 1) {
                return iVar;
            }
            return null;
        }
        if (iVar.f25279d != null) {
            return iVar;
        }
        Object objC = f424698a.c(j16, iVar, continuation);
        return objC == uh5.a.f373049d ? objC : (cm3.i) objC;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(long r27, cm3.i r29, kotlin.coroutines.Continuation r30) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xl3.b.c(long, cm3.i, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
