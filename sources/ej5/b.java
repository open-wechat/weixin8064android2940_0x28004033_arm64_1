package ej5;

import java.util.List;
import kk5.o0;
import oh5.l;
import ph5.p0;
import ti5.m;
import ti5.n0;
import ti5.r1;
import ti5.x1;
import wi5.r;

/* loaded from: classes14.dex */
public class b extends r implements a {
    public Boolean L;
    public Boolean M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ti5.g gVar, b bVar, ui5.k kVar, boolean z16, ti5.c cVar, x1 x1Var) {
        super(gVar, bVar, kVar, z16, cVar, x1Var);
        if (gVar == null) {
            v(0);
            throw null;
        }
        if (kVar == null) {
            v(1);
            throw null;
        }
        if (cVar == null) {
            v(2);
            throw null;
        }
        if (x1Var == null) {
            v(3);
            throw null;
        }
        this.L = null;
        this.M = null;
    }

    public static b J0(ti5.g gVar, ui5.k kVar, boolean z16, x1 x1Var) {
        if (gVar == null) {
            v(4);
            throw null;
        }
        if (kVar == null) {
            v(5);
            throw null;
        }
        if (x1Var != null) {
            return new b(gVar, null, kVar, z16, ti5.c.DECLARATION, x1Var);
        }
        v(6);
        throw null;
    }

    public static /* synthetic */ void v(int i16) {
        String str = (i16 == 11 || i16 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 11 || i16 == 18) ? 2 : 3];
        switch (i16) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = oa.b.SOURCE;
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i16 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i16 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i16) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i16 != 11 && i16 != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // wi5.j0
    public void A0(boolean z16) {
        this.L = Boolean.valueOf(z16);
    }

    @Override // wi5.j0
    public void B0(boolean z16) {
        this.M = Boolean.valueOf(z16);
    }

    @Override // ej5.a
    public a C(o0 o0Var, List list, o0 o0Var2, l lVar) {
        r1 r1VarH = null;
        if (list == null) {
            v(16);
            throw null;
        }
        if (o0Var2 == null) {
            v(17);
            throw null;
        }
        b bVarD0 = D0(e(), null, j(), null, getAnnotations(), getSource());
        if (o0Var != null) {
            int i16 = ui5.k.Z0;
            r1VarH = wj5.h.h(bVarD0, o0Var, ui5.i.f373303a);
        }
        bVarD0.x0(r1VarH, this.f392358p, p0.f327427d, getTypeParameters(), k.a(list, V(), bVarD0), o0Var2, f(), getVisibility());
        if (lVar != null) {
            bVarD0.z0((ti5.a) lVar.f319907d, lVar.f319908e);
        }
        return bVarD0;
    }

    @Override // wi5.r, wi5.j0
    /* renamed from: K0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public b u0(m mVar, n0 n0Var, ti5.c cVar, sj5.g gVar, ui5.k kVar, x1 x1Var) {
        if (mVar == null) {
            v(7);
            throw null;
        }
        if (cVar == null) {
            v(8);
            throw null;
        }
        if (kVar == null) {
            v(9);
            throw null;
        }
        if (x1Var == null) {
            v(10);
            throw null;
        }
        if (cVar == ti5.c.DECLARATION || cVar == ti5.c.SYNTHESIZED) {
            b bVar = new b((ti5.g) mVar, (b) n0Var, kVar, this.K, cVar, x1Var);
            bVar.A0(this.L.booleanValue());
            bVar.B0(h0());
            return bVar;
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + mVar + "\nkind: " + cVar);
    }

    @Override // wi5.j0, ti5.b
    public boolean h0() {
        return this.M.booleanValue();
    }
}
