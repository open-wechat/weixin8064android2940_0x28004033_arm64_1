package ej5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import kk5.o0;
import kk5.z2;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.p0;
import qi5.b0;
import ti5.g0;
import ti5.l2;
import ti5.m;
import ti5.o1;
import ti5.t0;
import ti5.x1;
import wi5.d1;
import wi5.f1;
import wi5.g1;
import wi5.h1;
import wi5.w;

/* loaded from: classes14.dex */
public class i extends f1 implements a {
    public final boolean H;
    public final l I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m mVar, ui5.k kVar, t0 t0Var, g0 g0Var, boolean z16, sj5.g gVar, x1 x1Var, o1 o1Var, ti5.c cVar, boolean z17, l lVar) {
        super(mVar, o1Var, kVar, t0Var, g0Var, z16, gVar, cVar, x1Var, false, false, false, false, false, false);
        if (mVar == null) {
            v(0);
            throw null;
        }
        if (kVar == null) {
            v(1);
            throw null;
        }
        if (t0Var == null) {
            v(2);
            throw null;
        }
        if (g0Var == null) {
            v(3);
            throw null;
        }
        if (gVar == null) {
            v(4);
            throw null;
        }
        if (x1Var == null) {
            v(5);
            throw null;
        }
        if (cVar == null) {
            v(6);
            throw null;
        }
        this.H = z17;
        this.I = lVar;
    }

    public static i B0(m mVar, ui5.k kVar, t0 t0Var, g0 g0Var, boolean z16, sj5.g gVar, x1 x1Var, boolean z17) {
        if (mVar == null) {
            v(7);
            throw null;
        }
        if (kVar == null) {
            v(8);
            throw null;
        }
        if (t0Var == null) {
            v(9);
            throw null;
        }
        if (g0Var == null) {
            v(10);
            throw null;
        }
        if (gVar == null) {
            v(11);
            throw null;
        }
        if (x1Var != null) {
            return new i(mVar, kVar, t0Var, g0Var, z16, gVar, x1Var, null, ti5.c.DECLARATION, z17, null);
        }
        v(12);
        throw null;
    }

    public static /* synthetic */ void v(int i16) {
        String str = i16 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i16 != 21 ? 3 : 2];
        switch (i16) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = oa.b.SOURCE;
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i16 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i16) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i16 == 21) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // ej5.a
    public a C(o0 o0Var, List list, o0 o0Var2, l lVar) {
        g1 g1Var;
        h1 h1Var;
        if (list == null) {
            v(19);
            throw null;
        }
        if (o0Var2 == null) {
            v(20);
            throw null;
        }
        o1 o1VarA = a() == this ? null : a();
        i iVar = new i(e(), getAnnotations(), f(), getVisibility(), this.f392435i, getName(), getSource(), o1VarA, j(), this.H, lVar);
        g1 g1Var2 = this.D;
        if (g1Var2 != null) {
            g1Var = g1Var;
            g1 g1Var3 = new g1(iVar, g1Var2.getAnnotations(), g1Var2.f(), g1Var2.getVisibility(), g1Var2.f392277h, g1Var2.f392278i, g1Var2.f392281o, j(), o1VarA == null ? null : o1VarA.c(), g1Var2.getSource());
            g1Var.f392284r = g1Var2.f392284r;
            g1Var.w0(o0Var2);
        } else {
            g1Var = null;
        }
        ui5.a aVar = this.E;
        if (aVar != null) {
            d1 d1Var = (d1) aVar;
            h1 h1Var2 = new h1(iVar, ((ui5.b) aVar).getAnnotations(), d1Var.f(), d1Var.getVisibility(), d1Var.f392277h, d1Var.f392278i, d1Var.f392281o, j(), o1VarA == null ? null : o1VarA.b(), ((w) aVar).getSource());
            h1Var2.f392284r = h1Var2.f392284r;
            l2 l2Var = (l2) ((h1) aVar).V().get(0);
            if (l2Var == null) {
                h1.v(6);
                throw null;
            }
            h1Var2.f392322s = l2Var;
            h1Var = h1Var2;
        } else {
            h1Var = null;
        }
        iVar.y0(g1Var, h1Var, this.F, this.G);
        di5.a aVar2 = this.f392437n;
        if (aVar2 != null) {
            iVar.s0(this.f392436m, aVar2);
        }
        iVar.K(i());
        iVar.A0(o0Var2, getTypeParameters(), this.A, o0Var == null ? null : wj5.h.h(this, o0Var, ui5.i.f373303a), p0.f327427d);
        return iVar;
    }

    @Override // wi5.f1, ti5.m2
    public boolean E() {
        o0 type = getType();
        if (!this.H) {
            return false;
        }
        o.g(type, "type");
        if (!(((qi5.o.H(type) || b0.a(type)) && !z2.f(type)) || qi5.o.J(type))) {
            return false;
        }
        ui5.k kVar = kj5.g1.f290736a;
        lk5.w wVar = lk5.w.f298643a;
        sj5.c ENHANCED_NULLABILITY_ANNOTATION = cj5.p0.f24338p;
        o.f(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        return !wVar.t0(type, ENHANCED_NULLABILITY_ANNOTATION) || qi5.o.J(type);
    }

    @Override // wi5.t1, ti5.b
    public boolean h0() {
        return false;
    }

    @Override // wi5.f1, ti5.b
    public Object w(ti5.a aVar) {
        l lVar = this.I;
        if (lVar == null || !((ti5.a) lVar.f319907d).equals(aVar)) {
            return null;
        }
        return lVar.f319908e;
    }

    @Override // wi5.f1
    public f1 w0(m mVar, t0 t0Var, g0 g0Var, o1 o1Var, ti5.c cVar, sj5.g gVar, x1 x1Var) {
        if (mVar == null) {
            v(13);
            throw null;
        }
        if (t0Var == null) {
            v(14);
            throw null;
        }
        if (g0Var == null) {
            v(15);
            throw null;
        }
        if (cVar == null) {
            v(16);
            throw null;
        }
        if (gVar == null) {
            v(17);
            throw null;
        }
        if (x1Var != null) {
            return new i(mVar, getAnnotations(), t0Var, g0Var, this.f392435i, gVar, x1Var, o1Var, cVar, this.H, this.I);
        }
        v(18);
        throw null;
    }

    @Override // wi5.f1
    public void z0(o0 o0Var) {
        if (o0Var != null) {
            return;
        }
        v(22);
        throw null;
    }
}
