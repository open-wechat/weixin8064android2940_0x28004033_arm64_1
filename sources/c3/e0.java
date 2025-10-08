package c3;

import w2.m1;
import w2.n1;

/* loaded from: classes12.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final w2.d f19282a;

    /* renamed from: b, reason: collision with root package name */
    public final long f19283b;

    /* renamed from: c, reason: collision with root package name */
    public final m1 f19284c;

    static {
        s1.b0.a(c0.f19278d, d0.f19279d);
    }

    public e0(w2.d dVar, long j16, m1 m1Var, kotlin.jvm.internal.i iVar) {
        m1 m1Var2;
        this.f19282a = dVar;
        this.f19283b = n1.b(j16, 0, dVar.f388478d.length());
        if (m1Var != null) {
            m1Var2 = new m1(n1.b(m1Var.f388580a, 0, dVar.f388478d.length()));
        } else {
            m1Var2 = null;
        }
        this.f19284c = m1Var2;
    }

    public static e0 a(e0 e0Var, w2.d dVar, long j16, m1 m1Var, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            dVar = e0Var.f19282a;
        }
        w2.d annotatedString = dVar;
        if ((i16 & 2) != 0) {
            j16 = e0Var.f19283b;
        }
        long j17 = j16;
        if ((i16 & 4) != 0) {
            m1Var = e0Var.f19284c;
        }
        e0Var.getClass();
        kotlin.jvm.internal.o.g(annotatedString, "annotatedString");
        return new e0(annotatedString, j17, m1Var, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return m1.a(this.f19283b, e0Var.f19283b) && kotlin.jvm.internal.o.b(this.f19284c, e0Var.f19284c) && kotlin.jvm.internal.o.b(this.f19282a, e0Var.f19282a);
    }

    public int hashCode() {
        int iHashCode = this.f19282a.hashCode() * 31;
        int i16 = m1.f388579c;
        int iHashCode2 = (iHashCode + Long.hashCode(this.f19283b)) * 31;
        m1 m1Var = this.f19284c;
        return iHashCode2 + (m1Var != null ? Long.hashCode(m1Var.f388580a) : 0);
    }

    public String toString() {
        return "TextFieldValue(text='" + ((Object) this.f19282a) + "', selection=" + ((Object) m1.h(this.f19283b)) + ", composition=" + this.f19284c + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e0(w2.d dVar, long j16, m1 m1Var, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 2) != 0) {
            int i17 = m1.f388579c;
            j16 = m1.f388578b;
        }
        this(dVar, j16, (i16 & 4) != 0 ? null : m1Var, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e0(String str, long j16, m1 m1Var, int i16, kotlin.jvm.internal.i iVar) {
        String str2 = (i16 & 1) != 0 ? "" : str;
        if ((i16 & 2) != 0) {
            int i17 = m1.f388579c;
            j16 = m1.f388578b;
        }
        this(new w2.d(str2, null, null, 6, null), j16, (i16 & 4) != 0 ? null : m1Var, null);
    }
}
