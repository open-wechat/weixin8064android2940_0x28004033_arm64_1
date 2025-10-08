package qh2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;

/* loaded from: classes9.dex */
public final class s {

    /* renamed from: b */
    public static long f337092b;

    /* renamed from: c */
    public static long f337093c;

    /* renamed from: d */
    public static boolean f337094d;

    /* renamed from: e */
    public static boolean f337095e;

    /* renamed from: f */
    public static boolean f337096f;

    /* renamed from: i */
    public static long f337099i;

    /* renamed from: j */
    public static long f337100j;

    /* renamed from: a */
    public static final s f337091a = new s();

    /* renamed from: g */
    public static final ConcurrentHashMap f337097g = new ConcurrentHashMap();

    /* renamed from: h */
    public static final HashSet f337098h = new HashSet();

    public final boolean a() {
        return ((w6) n0.c(w6.class)).ke().I0(g12.g.f235098a.b() ? "FinderLiveEntrance" : "NearbyEntrance") != null;
    }

    public final q b(int i16) {
        return (q) f337097g.get(Integer.valueOf(i16));
    }

    public final void c(boolean z16, boolean z17) {
        f337094d = z16;
        f337092b = kc.c();
        f337095e = !z17 && a();
        m2.j("FinderNearbyLiveLoadingReporter", "saveClickEnterTime isFromClick : " + z16 + " isFromRedClick: " + f337095e + " isFromNearby: " + z17, null);
    }

    public final void d(int i16, int i17, String tabName) {
        long jC;
        kotlin.jvm.internal.o.g(tabName, "tabName");
        m2.j("FinderNearbyLiveLoadingReporter", "checkPullType: " + i16, null);
        boolean z16 = (i16 == 1 || i16 == 0) ? false : true;
        ConcurrentHashMap concurrentHashMap = f337097g;
        if (z16) {
            concurrentHashMap.remove(Integer.valueOf(i17));
            return;
        }
        if (!concurrentHashMap.containsKey(Integer.valueOf(i17))) {
            q qVar = new q();
            qVar.f337081j = i17;
            qVar.f337080i = i16;
            qVar.f337082k = tabName;
            concurrentHashMap.put(Integer.valueOf(i17), qVar);
        }
        m2.j("FinderNearbyLiveLoadingReporter", "tickReportStart pullTypeParams: " + i16 + " tabType: " + i17 + " tabName: " + tabName, null);
        q qVarB = b(i17);
        if (qVarB != null) {
            if (i16 == 0) {
                jC = f337092b;
            } else {
                f337094d = false;
                f337095e = false;
                jC = kc.c();
            }
            qVarB.f337072a = jC;
        }
    }
}
