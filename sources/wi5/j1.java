package wi5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ti5.v1;
import ti5.x1;

/* loaded from: classes14.dex */
public class j1 extends j0 implements v1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(ti5.m mVar, v1 v1Var, ui5.k kVar, sj5.g gVar, ti5.c cVar, x1 x1Var) {
        super(mVar, v1Var, kVar, gVar, cVar, x1Var);
        if (mVar == null) {
            v(0);
            throw null;
        }
        if (kVar == null) {
            v(1);
            throw null;
        }
        if (gVar == null) {
            v(2);
            throw null;
        }
        if (cVar == null) {
            v(3);
            throw null;
        }
        if (x1Var != null) {
        } else {
            v(4);
            throw null;
        }
    }

    public static j1 E0(ti5.m mVar, ui5.k kVar, sj5.g gVar, ti5.c cVar, x1 x1Var) {
        if (mVar == null) {
            v(5);
            throw null;
        }
        if (kVar == null) {
            v(6);
            throw null;
        }
        if (gVar == null) {
            v(7);
            throw null;
        }
        if (cVar == null) {
            v(8);
            throw null;
        }
        if (x1Var != null) {
            return new j1(mVar, null, kVar, gVar, cVar, x1Var);
        }
        v(9);
        throw null;
    }

    public static /* synthetic */ void v(int i16) {
        String str = (i16 == 13 || i16 == 18 || i16 == 23 || i16 == 24 || i16 == 29 || i16 == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 13 || i16 == 18 || i16 == 23 || i16 == 24 || i16 == 29 || i16 == 30) ? 2 : 3];
        switch (i16) {
            case 1:
            case 6:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            case 3:
            case 8:
            case 26:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case 28:
                objArr[0] = oa.b.SOURCE;
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i16 == 13 || i16 == 18 || i16 == 23) {
            objArr[1] = "initialize";
        } else if (i16 == 24) {
            objArr[1] = "getOriginal";
        } else if (i16 == 29) {
            objArr[1] = "copy";
        } else if (i16 != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i16) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i16 != 13 && i16 != 18 && i16 != 23 && i16 != 24 && i16 != 29 && i16 != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // ti5.d
    /* renamed from: D0, reason: merged with bridge method [inline-methods] */
    public v1 l0(ti5.m mVar, ti5.t0 t0Var, ti5.g0 g0Var, ti5.c cVar, boolean z16) {
        v1 v1Var = (v1) s0(mVar, t0Var, g0Var, cVar, z16);
        if (v1Var != null) {
            return v1Var;
        }
        v(29);
        throw null;
    }

    @Override // wi5.w
    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public v1 a() {
        v1 v1Var = (v1) super.a();
        if (v1Var != null) {
            return v1Var;
        }
        v(24);
        throw null;
    }

    @Override // wi5.j0
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public j1 x0(ti5.r1 r1Var, ti5.r1 r1Var2, List list, List list2, List list3, kk5.o0 o0Var, ti5.t0 t0Var, ti5.g0 g0Var) {
        if (list == null) {
            v(14);
            throw null;
        }
        if (list2 == null) {
            v(15);
            throw null;
        }
        if (list3 == null) {
            v(16);
            throw null;
        }
        if (g0Var == null) {
            v(17);
            throw null;
        }
        j1 j1VarH0 = H0(r1Var, r1Var2, list, list2, list3, o0Var, t0Var, g0Var, null);
        if (j1VarH0 != null) {
            return j1VarH0;
        }
        v(18);
        throw null;
    }

    public j1 H0(ti5.r1 r1Var, ti5.r1 r1Var2, List list, List list2, List list3, kk5.o0 o0Var, ti5.t0 t0Var, ti5.g0 g0Var, Map map) {
        if (list == null) {
            v(19);
            throw null;
        }
        if (list2 == null) {
            v(20);
            throw null;
        }
        if (list3 == null) {
            v(21);
            throw null;
        }
        if (g0Var == null) {
            v(22);
            throw null;
        }
        super.x0(r1Var, r1Var2, list, list2, list3, o0Var, t0Var, g0Var);
        if (map != null && !map.isEmpty()) {
            this.f392352J = new LinkedHashMap(map);
        }
        return this;
    }

    @Override // wi5.j0, ti5.n0
    public ti5.m0 M() {
        return super.M();
    }

    @Override // wi5.j0
    public j0 u0(ti5.m mVar, ti5.n0 n0Var, ti5.c cVar, sj5.g gVar, ui5.k kVar, x1 x1Var) {
        if (mVar == null) {
            v(25);
            throw null;
        }
        if (cVar == null) {
            v(26);
            throw null;
        }
        if (kVar == null) {
            v(27);
            throw null;
        }
        if (x1Var == null) {
            v(28);
            throw null;
        }
        v1 v1Var = (v1) n0Var;
        if (gVar == null) {
            gVar = getName();
        }
        return new j1(mVar, v1Var, kVar, gVar, cVar, x1Var);
    }
}
