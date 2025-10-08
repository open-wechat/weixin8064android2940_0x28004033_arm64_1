package ff2;

import android.os.Looper;
import com.tencent.mm.autogen.events.MemberStatusEvent;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import dl.sj;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.o;
import nt0.kc;
import wq4.jn0;
import wq4.ke2;
import wq4.nn0;

/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f228669a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f228670b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final Set f228671c = new HashSet();

    static {
        rh.i.f345935c.c(new c());
    }

    public final boolean a(ke2 objectInfo) {
        o.g(objectInfo, "objectInfo");
        m2.j("Finder.FinderMemberStatusManager", "checkFeed preview %d, status %d", Integer.valueOf(objectInfo.getInteger(0)), Integer.valueOf(objectInfo.getInteger(1)));
        return objectInfo.getInteger(0) == 1 || d(Integer.valueOf(objectInfo.getInteger(1)));
    }

    public final synchronized d b(String name) {
        o.g(name, "name");
        Map map = f228670b;
        d dVar = (d) ((HashMap) map).get(name);
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(dVar != null ? dVar.f228665c : -1);
        m2.j("Finder.FinderMemberStatusManager", "checkMember %d", objArr);
        if (dVar == null) {
            e(name);
        } else {
            if (dVar.f228663a) {
                if (kc.c() / 1000 <= dVar.f228666d || dVar.f228665c == 2) {
                    return dVar;
                }
                ((HashMap) map).remove(name);
                e(name);
                return null;
            }
            int i16 = dVar.f228667e;
            if (i16 >= 2) {
                m2.j("Finder.FinderMemberStatusManager", "ignore repeat", null);
                return dVar;
            }
            dVar.f228667e = i16 + 1;
            e(name);
        }
        return null;
    }

    public final synchronized d c(String name) {
        d dVar;
        o.g(name, "name");
        dVar = (d) ((HashMap) f228670b).get(name);
        boolean z16 = false;
        if (dVar != null) {
            if (dVar.f228663a) {
                z16 = true;
            }
        }
        if (!z16) {
            dVar = null;
        }
        return dVar;
    }

    public final boolean d(Integer num) {
        return (num != null && num.intValue() == 1) || (num != null && num.intValue() == 2);
    }

    public final synchronized void e(String name) {
        o.g(name, "name");
        if (((Number) a20.f118939a.J0().p()).intValue() == 0) {
            m2.j("Finder.FinderMemberStatusManager", "request disable", null);
            return;
        }
        Set set = f228671c;
        if (((HashSet) set).contains(name)) {
            m2.j("Finder.FinderMemberStatusManager", "request pending request", null);
        } else {
            ((HashSet) set).add(name);
            m2.j("Finder.FinderMemberStatusManager", "do request", null);
            new if2.c(null, name, 0, 4, null).j().H(new e(name));
        }
    }

    public final synchronized void f(String finderUsername, com.tencent.mm.modelbase.f cgiBack) {
        o.g(finderUsername, "finderUsername");
        o.g(cgiBack, "cgiBack");
        if (((Number) a20.f118939a.J0().p()).intValue() != 0) {
            jn0 jn0Var = (jn0) cgiBack.f66523d;
            if (d(jn0Var != null ? Integer.valueOf(jn0Var.f402549g) : null)) {
                m2.j("Finder.FinderMemberStatusManager", "updateMemberStatus %s", finderUsername);
                long jC = (kc.c() / 1000) + 86400;
                boolean z16 = cgiBack.b() && cgiBack.f66523d != null;
                com.tencent.mm.protobuf.f fVar = cgiBack.f66523d;
                jn0 jn0Var2 = (jn0) fVar;
                int i16 = jn0Var2 != null ? jn0Var2.f402546d : -1;
                jn0 jn0Var3 = (jn0) fVar;
                int i17 = jn0Var3 != null ? jn0Var3.f402549g : -1;
                ((HashMap) f228670b).put(finderUsername, new d(z16, i16, i17, jC, 0, 16, null));
                MemberStatusEvent memberStatusEvent = new MemberStatusEvent();
                sj sjVar = memberStatusEvent.f51841g;
                sjVar.f214100a = z16;
                sjVar.f214102c = i17;
                sjVar.f214101b = finderUsername;
                memberStatusEvent.b(Looper.getMainLooper());
            }
        }
    }

    public final synchronized void g(String finderUsername, com.tencent.mm.modelbase.f cgiBack) {
        o.g(finderUsername, "finderUsername");
        o.g(cgiBack, "cgiBack");
        if (((Number) a20.f118939a.J0().p()).intValue() == 0) {
            return;
        }
        nn0 nn0Var = (nn0) cgiBack.f66523d;
        long j16 = nn0Var != null ? nn0Var.f405820f : 0L;
        long jC = kc.c() / 1000;
        boolean z16 = cgiBack.b() && cgiBack.f66523d != null;
        com.tencent.mm.protobuf.f fVar = cgiBack.f66523d;
        nn0 nn0Var2 = (nn0) fVar;
        int i16 = nn0Var2 != null ? nn0Var2.f405818d : -1;
        nn0 nn0Var3 = (nn0) fVar;
        int i17 = nn0Var3 != null ? nn0Var3.f405819e : -1;
        boolean z17 = z16;
        d dVar = new d(z16, i16, i17, (j16 <= 0 || j16 - jC <= 120) ? 86400 + jC : j16, 0, 16, null);
        m2.j("Finder.FinderMemberStatusManager", "success %b updateStatus %s status %d curTime %d validTime %d", Boolean.valueOf(z17), finderUsername, Integer.valueOf(i17), Long.valueOf(jC), Long.valueOf(j16));
        if (!z17) {
            d dVar2 = (d) ((HashMap) f228670b).get(finderUsername);
            int i18 = dVar2 != null ? dVar2.f228667e : 0;
            dVar.f228667e = i18;
            if (i18 > 2) {
                dVar.f228666d = 120L;
            }
        }
        ((HashMap) f228670b).put(finderUsername, dVar);
        MemberStatusEvent memberStatusEvent = new MemberStatusEvent();
        sj sjVar = memberStatusEvent.f51841g;
        sjVar.f214100a = z17;
        sjVar.f214102c = i17;
        sjVar.f214101b = finderUsername;
        memberStatusEvent.b(Looper.getMainLooper());
    }

    public final boolean h(int i16) {
        m2.j("Finder.FinderMemberStatusManager", "checkScene %d", Integer.valueOf(i16));
        return i16 == 17 || i16 == 18 || i16 == 20;
    }
}
