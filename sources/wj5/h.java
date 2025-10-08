package wj5;

import java.util.Collections;
import java.util.List;
import kk5.c2;
import kk5.d3;
import kk5.n2;
import kk5.o0;
import kk5.r0;
import ti5.g0;
import ti5.l0;
import ti5.n0;
import ti5.o1;
import ti5.r1;
import ti5.t0;
import ti5.u0;
import ti5.v0;
import ti5.v1;
import ti5.x1;
import wi5.f1;
import wi5.g1;
import wi5.h1;
import wi5.i1;
import wi5.j1;
import wi5.s1;

/* loaded from: classes14.dex */
public abstract class h {
    public static /* synthetic */ void a(int i16) {
        String str = (i16 == 12 || i16 == 23 || i16 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 12 || i16 == 23 || i16 == 25) ? 2 : 3];
        switch (i16) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 31:
            case 33:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = oa.b.SOURCE;
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i16 == 12) {
            objArr[1] = "createSetter";
        } else if (i16 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i16 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i16) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i16 != 12 && i16 != 23 && i16 != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static r1 b(ti5.b bVar, o0 o0Var, sj5.g gVar, ui5.k kVar, int i16) {
        if (bVar == null) {
            a(32);
            throw null;
        }
        if (kVar == null) {
            a(33);
            throw null;
        }
        if (o0Var == null) {
            return null;
        }
        ek5.c cVar = new ek5.c(bVar, o0Var, gVar, null);
        wk5.t tVar = sj5.h.f356879a;
        return new i1(bVar, cVar, kVar, sj5.g.k(sj5.h.f356880b + '_' + i16));
    }

    public static g1 c(o1 o1Var, ui5.k kVar) {
        if (o1Var == null) {
            a(13);
            throw null;
        }
        if (kVar == null) {
            a(14);
            throw null;
        }
        if (o1Var == null) {
            a(15);
            throw null;
        }
        if (kVar != null) {
            return i(o1Var, kVar, true, false, false, o1Var.getSource());
        }
        a(16);
        throw null;
    }

    public static h1 d(o1 o1Var, ui5.k kVar, ui5.k kVar2) {
        if (o1Var == null) {
            a(0);
            throw null;
        }
        if (kVar == null) {
            a(1);
            throw null;
        }
        if (kVar2 == null) {
            a(2);
            throw null;
        }
        x1 source = o1Var.getSource();
        if (kVar == null) {
            a(4);
            throw null;
        }
        if (kVar2 == null) {
            a(5);
            throw null;
        }
        if (source != null) {
            return j(o1Var, kVar, kVar2, true, false, false, o1Var.getVisibility(), source);
        }
        a(6);
        throw null;
    }

    public static o1 e(ti5.g gVar) {
        if (gVar == null) {
            a(26);
            throw null;
        }
        v0 v0VarD = i.d(gVar);
        u0 u0Var = f0.f392519a;
        kotlin.jvm.internal.o.g(v0VarD, "<this>");
        ti5.g gVarA = l0.a(v0VarD, sj5.j.f356908u);
        if (gVarA == null) {
            return null;
        }
        int i16 = ui5.k.Z0;
        ui5.k kVar = ui5.i.f373303a;
        t0 t0Var = t0.f364909e;
        g0 g0Var = ti5.f0.f364869e;
        sj5.g gVar2 = qi5.x.f337557b;
        ti5.c cVar = ti5.c.SYNTHESIZED;
        f1 f1VarV0 = f1.v0(gVar, kVar, t0Var, g0Var, false, gVar2, cVar, gVar.getSource(), false, false, false, false, false, false);
        g1 g1Var = new g1(f1VarV0, kVar, t0Var, g0Var, false, false, false, cVar, null, gVar.getSource());
        f1VarV0.y0(g1Var, null, null, null);
        kk5.r1.f291205e.getClass();
        kk5.r1 attributes = kk5.r1.f291206f;
        c2 constructor = gVarA.g();
        List arguments = Collections.singletonList(new n2(gVar.k()));
        kotlin.jvm.internal.o.g(attributes, "attributes");
        kotlin.jvm.internal.o.g(constructor, "constructor");
        kotlin.jvm.internal.o.g(arguments, "arguments");
        f1VarV0.A0(r0.d(attributes, constructor, arguments, false, null), Collections.emptyList(), null, null, Collections.emptyList());
        g1Var.w0(f1VarV0.getReturnType());
        return f1VarV0;
    }

    public static v1 f(ti5.g gVar) {
        if (gVar == null) {
            a(24);
            throw null;
        }
        int i16 = ui5.k.Z0;
        ui5.k kVar = ui5.i.f373303a;
        j1 j1VarE0 = j1.E0(gVar, kVar, qi5.x.f337558c, ti5.c.SYNTHESIZED, gVar.getSource());
        j1 j1VarX0 = j1VarE0.x0(null, null, Collections.emptyList(), Collections.emptyList(), Collections.singletonList(new s1(j1VarE0, null, 0, kVar, sj5.g.k("value"), ak5.f.e(gVar).v(), false, false, false, null, gVar.getSource())), gVar.k(), t0.f364909e, ti5.f0.f364869e);
        if (j1VarX0 != null) {
            return j1VarX0;
        }
        a(25);
        throw null;
    }

    public static v1 g(ti5.g gVar) {
        if (gVar == null) {
            a(22);
            throw null;
        }
        int i16 = ui5.k.Z0;
        j1 j1VarX0 = j1.E0(gVar, ui5.i.f373303a, qi5.x.f337556a, ti5.c.SYNTHESIZED, gVar.getSource()).x0(null, null, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), ak5.f.e(gVar).h(d3.f291134f, gVar.k()), t0.f364909e, ti5.f0.f364869e);
        if (j1VarX0 != null) {
            return j1VarX0;
        }
        a(23);
        throw null;
    }

    public static r1 h(ti5.b bVar, o0 o0Var, ui5.k kVar) {
        if (bVar == null) {
            a(30);
            throw null;
        }
        if (kVar == null) {
            a(31);
            throw null;
        }
        if (o0Var == null) {
            return null;
        }
        return new i1(bVar, new ek5.d(bVar, o0Var, null), kVar);
    }

    public static g1 i(o1 o1Var, ui5.k kVar, boolean z16, boolean z17, boolean z18, x1 x1Var) {
        if (o1Var == null) {
            a(17);
            throw null;
        }
        if (kVar == null) {
            a(18);
            throw null;
        }
        if (x1Var != null) {
            return new g1(o1Var, kVar, o1Var.f(), o1Var.getVisibility(), z16, z17, z18, ti5.c.DECLARATION, null, x1Var);
        }
        a(19);
        throw null;
    }

    public static h1 j(o1 o1Var, ui5.k kVar, ui5.k kVar2, boolean z16, boolean z17, boolean z18, g0 g0Var, x1 x1Var) {
        if (o1Var == null) {
            a(7);
            throw null;
        }
        if (kVar == null) {
            a(8);
            throw null;
        }
        if (kVar2 == null) {
            a(9);
            throw null;
        }
        if (g0Var == null) {
            a(10);
            throw null;
        }
        if (x1Var == null) {
            a(11);
            throw null;
        }
        h1 h1Var = new h1(o1Var, kVar, o1Var.f(), g0Var, z16, z17, z18, ti5.c.DECLARATION, null, x1Var);
        h1Var.f392322s = h1.v0(h1Var, o1Var.getType(), kVar2);
        return h1Var;
    }

    public static boolean k(n0 n0Var) {
        if (n0Var == null) {
            a(29);
            throw null;
        }
        if (n0Var.j() == ti5.c.SYNTHESIZED) {
            ti5.m mVarE = n0Var.e();
            int i16 = i.f392520a;
            if (i.o(mVarE, ti5.h.f364886f)) {
                return true;
            }
        }
        return false;
    }
}
