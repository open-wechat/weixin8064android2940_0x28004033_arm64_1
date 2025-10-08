package lj5;

/* loaded from: classes14.dex */
public abstract class l0 {
    public static final q0 a(k0 k0Var, sj5.b classId, rj5.g jvmMetadataVersion) {
        kotlin.jvm.internal.o.g(k0Var, "<this>");
        kotlin.jvm.internal.o.g(classId, "classId");
        kotlin.jvm.internal.o.g(jvmMetadataVersion, "jvmMetadataVersion");
        j0 j0VarA = ((yi5.h) k0Var).a(classId, jvmMetadataVersion);
        if (j0VarA == null) {
            return null;
        }
        i0 i0Var = j0VarA instanceof i0 ? (i0) j0VarA : null;
        if (i0Var != null) {
            return i0Var.f298445a;
        }
        return null;
    }
}
