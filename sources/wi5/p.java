package wi5;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import ti5.c2;
import ti5.e2;

/* loaded from: classes14.dex */
public class p extends kk5.l {

    /* renamed from: c */
    public final c2 f392395c;

    /* renamed from: d */
    public final /* synthetic */ q f392396d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, jk5.c0 c0Var, c2 c2Var) {
        super(c0Var);
        if (c0Var == null) {
            k(0);
            throw null;
        }
        this.f392396d = qVar;
        this.f392395c = c2Var;
    }

    public static /* synthetic */ void k(int i16) {
        String str = (i16 == 1 || i16 == 2 || i16 == 3 || i16 == 4 || i16 == 5 || i16 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 1 || i16 == 2 || i16 == 3 || i16 == 4 || i16 == 5 || i16 == 8) ? 2 : 3];
        switch (i16) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                break;
            case 6:
                objArr[0] = "type";
                break;
            case 7:
                objArr[0] = "supertypes";
                break;
            case 9:
                objArr[0] = "classifier";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i16 == 1) {
            objArr[1] = "computeSupertypes";
        } else if (i16 == 2) {
            objArr[1] = "getParameters";
        } else if (i16 == 3) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i16 == 4) {
            objArr[1] = "getBuiltIns";
        } else if (i16 == 5) {
            objArr[1] = "getSupertypeLoopChecker";
        } else if (i16 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
        } else {
            objArr[1] = "processSupertypesWithoutCycles";
        }
        switch (i16) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
                break;
            case 6:
                objArr[2] = "reportSupertypeLoopError";
                break;
            case 7:
                objArr[2] = "processSupertypesWithoutCycles";
                break;
            case 9:
                objArr[2] = "isSameClassifier";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i16 != 1 && i16 != 2 && i16 != 3 && i16 != 4 && i16 != 5 && i16 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kk5.r
    public boolean b(ti5.j jVar) {
        if (jVar == null) {
            k(9);
            throw null;
        }
        if (jVar instanceof e2) {
            q a16 = this.f392396d;
            kotlin.jvm.internal.o.g(a16, "a");
            if (wj5.f.f392518a.b(a16, (e2) jVar, true, wj5.e.f392517d)) {
                return true;
            }
        }
        return false;
    }

    @Override // kk5.l
    public Collection c() {
        List listU0 = this.f392396d.u0();
        if (listU0 != null) {
            return listU0;
        }
        k(1);
        throw null;
    }

    @Override // kk5.l
    public kk5.o0 d() {
        return mk5.m.c(mk5.l.f305728m, new String[0]);
    }

    @Override // kk5.l
    public c2 e() {
        c2 c2Var = this.f392395c;
        if (c2Var != null) {
            return c2Var;
        }
        k(5);
        throw null;
    }

    @Override // kk5.l
    public List g(List list) {
        if (list == null) {
            k(7);
            throw null;
        }
        List listS0 = this.f392396d.s0(list);
        if (listS0 != null) {
            return listS0;
        }
        k(8);
        throw null;
    }

    @Override // kk5.c2
    public List getParameters() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        k(2);
        throw null;
    }

    @Override // kk5.c2
    public qi5.o h() {
        qi5.o oVarE = ak5.f.e(this.f392396d);
        if (oVarE != null) {
            return oVarE;
        }
        k(4);
        throw null;
    }

    @Override // kk5.c2
    public ti5.j i() {
        q qVar = this.f392396d;
        if (qVar != null) {
            return qVar;
        }
        k(3);
        throw null;
    }

    @Override // kk5.c2
    public boolean j() {
        return true;
    }

    public String toString() {
        return this.f392396d.getName().f356877d;
    }
}
