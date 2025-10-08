package com.tencent.matrix.lifecycle;

/* loaded from: classes11.dex */
public final class q {

    /* renamed from: a */
    public final com.tencent.matrix.lifecycle.supervisor.j0 f34188a;

    /* renamed from: b */
    public final boolean f34189b;

    /* renamed from: c */
    public final boolean f34190c;

    /* renamed from: d */
    public final p f34191d;

    /* renamed from: e */
    public final boolean f34192e;

    public q(com.tencent.matrix.lifecycle.supervisor.j0 supervisorConfig, boolean z16, boolean z17, p lifecycleThreadConfig, boolean z18) {
        kotlin.jvm.internal.o.g(supervisorConfig, "supervisorConfig");
        kotlin.jvm.internal.o.g(lifecycleThreadConfig, "lifecycleThreadConfig");
        this.f34188a = supervisorConfig;
        this.f34189b = z16;
        this.f34190c = z17;
        this.f34191d = lifecycleThreadConfig;
        this.f34192e = z18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.o.b(this.f34188a, qVar.f34188a) && this.f34189b == qVar.f34189b && this.f34190c == qVar.f34190c && kotlin.jvm.internal.o.b(this.f34191d, qVar.f34191d) && this.f34192e == qVar.f34192e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        com.tencent.matrix.lifecycle.supervisor.j0 j0Var = this.f34188a;
        int iHashCode = (j0Var != null ? j0Var.hashCode() : 0) * 31;
        boolean z16 = this.f34189b;
        int i16 = z16;
        if (z16 != 0) {
            i16 = 1;
        }
        int i17 = (iHashCode + i16) * 31;
        boolean z17 = this.f34190c;
        int i18 = z17;
        if (z17 != 0) {
            i18 = 1;
        }
        int i19 = (i17 + i18) * 31;
        p pVar = this.f34191d;
        int iHashCode2 = (i19 + (pVar != null ? pVar.hashCode() : 0)) * 31;
        boolean z18 = this.f34192e;
        return iHashCode2 + (z18 ? 1 : z18 ? 1 : 0);
    }

    public String toString() {
        return "MatrixLifecycleConfig(supervisorConfig=" + this.f34188a + ", enableFgServiceMonitor=" + this.f34189b + ", enableOverlayWindowMonitor=" + this.f34190c + ", lifecycleThreadConfig=" + this.f34191d + ", enableLifecycleLogger=" + this.f34192e + ")";
    }
}
