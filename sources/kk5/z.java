package kk5;

import java.util.List;

/* loaded from: classes14.dex */
public abstract class z {
    public static /* synthetic */ void a(int i16) {
        String str = i16 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i16 != 4 ? 3 : 2];
        switch (i16) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i16 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i16 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i16 == 4) {
            throw new IllegalStateException(str2);
        }
    }

    public static v2 b(List list, q2 q2Var, ti5.m mVar, List list2) {
        if (list == null) {
            a(0);
            throw null;
        }
        if (q2Var == null) {
            a(1);
            throw null;
        }
        if (mVar == null) {
            a(2);
            throw null;
        }
        if (list2 == null) {
            a(3);
            throw null;
        }
        v2 v2VarC = c(list, q2Var, mVar, list2, null);
        if (v2VarC != null) {
            return v2VarC;
        }
        throw new AssertionError("Substitution failed");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static kk5.v2 c(java.util.List r19, kk5.q2 r20, ti5.m r21, java.util.List r22, boolean[] r23) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kk5.z.c(java.util.List, kk5.q2, ti5.m, java.util.List, boolean[]):kk5.v2");
    }
}
