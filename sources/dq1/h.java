package dq1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes8.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f215457d;

    /* renamed from: e */
    public final /* synthetic */ f f215458e;

    public h(i iVar, e eVar, f fVar) {
        this.f215457d = eVar;
        this.f215458e = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        e eVar = this.f215457d;
        ((hq1.a) eVar).getClass();
        boolean z17 = r4.M("weakglobal_fix").getBoolean("SYSTEM_CRASH_PROTECT_WEAK_GLOBAL_REF_START_BOOLEAN", false);
        boolean z18 = r4.M("weakglobal_fix").getBoolean("SYSTEM_CRASH_PROTECT_WEAK_GLOBAL_REF_END_BOOLEAN", false);
        m2.j("MicroMsg.WeakGlobalRefFix", "start " + z17, null);
        m2.j("MicroMsg.WeakGlobalRefFix", "end " + z18, null);
        if (z17 == z18) {
            if (z18) {
                g0.INSTANCE.idkeyStat(1113L, 2L, 1L, false);
            }
            z16 = false;
        } else {
            if (r4.M("weakglobal_fix").getInt("SYSTEM_CRASH_PROTECT_WEAKGLOBALREF_HOOK_RESULT", 0) == -5) {
                g0.INSTANCE.idkeyStat(1113L, 0L, 1L, false);
            } else {
                g0.INSTANCE.idkeyStat(1113L, 1L, 1L, false);
            }
            z16 = true;
        }
        f fVar = this.f215458e;
        if (z16) {
            m2.j("MicroMsg.SystemCrashFixPatch", fVar.getClass().getCanonicalName() + " has failed before", null);
            return;
        }
        m2.j("MicroMsg.SystemCrashFixPatch", fVar.getClass().getCanonicalName() + " : start", null);
        ((hq1.a) eVar).getClass();
        r4 r4VarM = r4.M("weakglobal_fix");
        r4VarM.putBoolean("SYSTEM_CRASH_PROTECT_WEAK_GLOBAL_REF_END_BOOLEAN", false);
        r4VarM.putBoolean("SYSTEM_CRASH_PROTECT_WEAK_GLOBAL_REF_START_BOOLEAN", true);
        r4VarM.putInt("SYSTEM_CRASH_PROTECT_WEAKGLOBALREF_HOOK_RESULT", 0);
        ((hq1.a) eVar).b();
        ((hq1.a) eVar).getClass();
        r4.M("weakglobal_fix").putBoolean("SYSTEM_CRASH_PROTECT_WEAK_GLOBAL_REF_END_BOOLEAN", true);
        m2.j("MicroMsg.SystemCrashFixPatch", fVar.getClass().getCanonicalName() + " : true", null);
    }
}
