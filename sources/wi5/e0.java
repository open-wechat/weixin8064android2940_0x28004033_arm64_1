package wi5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kk5.c2;
import ti5.j2;
import ti5.x1;

/* loaded from: classes14.dex */
public class e0 extends s {

    /* renamed from: n */
    public final c2 f392289n;

    /* renamed from: o */
    public final dk5.s f392290o;

    /* renamed from: p */
    public final jk5.x f392291p;

    /* renamed from: q */
    public final ui5.k f392292q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(jk5.c0 c0Var, ti5.g gVar, kk5.o0 o0Var, sj5.g gVar2, jk5.x xVar, ui5.k kVar, x1 x1Var) {
        super(c0Var, gVar, gVar2, x1Var, false);
        if (c0Var == null) {
            i0(6);
            throw null;
        }
        if (gVar == null) {
            i0(7);
            throw null;
        }
        if (o0Var == null) {
            i0(8);
            throw null;
        }
        if (gVar2 == null) {
            i0(9);
            throw null;
        }
        if (xVar == null) {
            i0(10);
            throw null;
        }
        if (kVar == null) {
            i0(11);
            throw null;
        }
        if (x1Var == null) {
            i0(12);
            throw null;
        }
        this.f392292q = kVar;
        this.f392289n = new kk5.q(this, Collections.emptyList(), Collections.singleton(o0Var), c0Var);
        this.f392290o = new d0(this, c0Var);
        this.f392291p = xVar;
    }

    public static /* synthetic */ void i0(int i16) {
        String str;
        int i17;
        switch (i16) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i16) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                i17 = 2;
                break;
            default:
                i17 = 3;
                break;
        }
        Object[] objArr = new Object[i17];
        switch (i16) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            case 3:
            case 10:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case 11:
                objArr[0] = "annotations";
                break;
            case 5:
            case 12:
                objArr[0] = oa.b.SOURCE;
                break;
            case 6:
            default:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i16) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 23:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i16) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i16) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static e0 u0(jk5.c0 c0Var, ti5.g gVar, sj5.g gVar2, jk5.x xVar, ui5.k kVar, x1 x1Var) {
        if (c0Var == null) {
            i0(0);
            throw null;
        }
        if (gVar == null) {
            i0(1);
            throw null;
        }
        if (gVar2 == null) {
            i0(2);
            throw null;
        }
        if (xVar == null) {
            i0(3);
            throw null;
        }
        if (kVar == null) {
            i0(4);
            throw null;
        }
        if (x1Var != null) {
            return new e0(c0Var, gVar, gVar.k(), gVar2, xVar, kVar, x1Var);
        }
        i0(5);
        throw null;
    }

    @Override // wi5.s0
    public dk5.s N(lk5.l lVar) {
        if (lVar == null) {
            i0(13);
            throw null;
        }
        dk5.s sVar = this.f392290o;
        if (sVar != null) {
            return sVar;
        }
        i0(14);
        throw null;
    }

    @Override // ti5.g
    public Collection P() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        i0(16);
        throw null;
    }

    @Override // ti5.g
    public Collection R() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        i0(23);
        throw null;
    }

    @Override // ti5.g
    public j2 b0() {
        return null;
    }

    @Override // ti5.r0
    public boolean d0() {
        return false;
    }

    @Override // ti5.g, ti5.r0
    public ti5.t0 f() {
        return ti5.t0.f364909e;
    }

    @Override // ti5.g
    public boolean f0() {
        return false;
    }

    @Override // ti5.j
    public c2 g() {
        c2 c2Var = this.f392289n;
        if (c2Var != null) {
            return c2Var;
        }
        i0(17);
        throw null;
    }

    @Override // ti5.g
    public boolean g0() {
        return false;
    }

    @Override // ui5.a
    public ui5.k getAnnotations() {
        ui5.k kVar = this.f392292q;
        if (kVar != null) {
            return kVar;
        }
        i0(21);
        throw null;
    }

    @Override // ti5.g, ti5.q, ti5.r0
    public ti5.g0 getVisibility() {
        ti5.g0 g0Var = ti5.f0.f364869e;
        if (g0Var != null) {
            return g0Var;
        }
        i0(20);
        throw null;
    }

    @Override // ti5.g
    public boolean isInline() {
        return false;
    }

    @Override // ti5.g
    public ti5.h j() {
        return ti5.h.f364887g;
    }

    @Override // ti5.g
    public boolean j0() {
        return false;
    }

    @Override // ti5.r0
    public boolean k0() {
        return false;
    }

    @Override // ti5.g, ti5.k
    public List l() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        i0(22);
        throw null;
    }

    @Override // ti5.g
    public dk5.s m0() {
        return dk5.r.f212256b;
    }

    @Override // ti5.k
    public boolean q() {
        return false;
    }

    @Override // ti5.g
    public ti5.f t() {
        return null;
    }

    @Override // ti5.g
    public boolean t0() {
        return false;
    }

    public String toString() {
        return "enum entry " + getName();
    }
}
