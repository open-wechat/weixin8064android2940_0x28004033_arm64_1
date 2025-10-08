package sg1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class n1 {
    public n1(kotlin.jvm.internal.i iVar) {
    }

    public final void a() {
        bd0.p1 p1Var;
        m2.j("MM.Mig.RoamMigrationService", "[detachFltInstanceIfNoTask] task status=" + i0.f355834a.d(), null);
        bv4.m mVarC = bv4.n0.c(tt.v.class);
        kotlin.jvm.internal.o.e(mVarC, "null cannot be cast to non-null type com.tencent.mm.plugin.backup.migration.MigrationService");
        s1 s1Var = (s1) mVarC;
        synchronized (s1Var) {
            p1Var = s1Var.f355941d;
            s1Var.f355941d = null;
        }
        if (p1Var != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.a(kotlinx.coroutines.internal.b0.f293133a), null, null, new o1(p1Var, s1Var, null), 3, null);
        }
    }
}
