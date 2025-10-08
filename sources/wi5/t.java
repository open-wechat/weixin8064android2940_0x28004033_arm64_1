package wi5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kk5.c2;
import ti5.j2;
import ti5.x1;

/* loaded from: classes14.dex */
public class t extends s {

    /* renamed from: n, reason: collision with root package name */
    public final ti5.t0 f392423n;

    /* renamed from: o, reason: collision with root package name */
    public final ti5.h f392424o;

    /* renamed from: p, reason: collision with root package name */
    public final c2 f392425p;

    /* renamed from: q, reason: collision with root package name */
    public dk5.s f392426q;

    /* renamed from: r, reason: collision with root package name */
    public Set f392427r;

    /* renamed from: s, reason: collision with root package name */
    public ti5.f f392428s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(ti5.m mVar, sj5.g gVar, ti5.t0 t0Var, ti5.h hVar, Collection collection, x1 x1Var, boolean z16, jk5.c0 c0Var) {
        super(c0Var, mVar, gVar, x1Var, z16);
        if (mVar == null) {
            i0(0);
            throw null;
        }
        if (gVar == null) {
            i0(1);
            throw null;
        }
        if (t0Var == null) {
            i0(2);
            throw null;
        }
        if (hVar == null) {
            i0(3);
            throw null;
        }
        if (collection == null) {
            i0(4);
            throw null;
        }
        if (x1Var == null) {
            i0(5);
            throw null;
        }
        if (c0Var == null) {
            i0(6);
            throw null;
        }
        this.f392423n = t0Var;
        this.f392424o = hVar;
        this.f392425p = new kk5.q(this, Collections.emptyList(), collection, c0Var);
    }

    public static /* synthetic */ void i0(int i16) {
        String str;
        int i17;
        switch (i16) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i16) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                i17 = 2;
                break;
            case 12:
            default:
                i17 = 3;
                break;
        }
        Object[] objArr = new Object[i17];
        switch (i16) {
            case 1:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "supertypes";
                break;
            case 5:
                objArr[0] = oa.b.SOURCE;
                break;
            case 6:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 8:
                objArr[0] = "constructors";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 12:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i16) {
            case 9:
                objArr[1] = "getAnnotations";
                break;
            case 10:
                objArr[1] = "getTypeConstructor";
                break;
            case 11:
                objArr[1] = "getConstructors";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 14:
                objArr[1] = "getStaticScope";
                break;
            case 15:
                objArr[1] = "getKind";
                break;
            case 16:
                objArr[1] = "getModality";
                break;
            case 17:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i16) {
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case 12:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i16) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // wi5.s0
    public dk5.s N(lk5.l lVar) {
        if (lVar == null) {
            i0(12);
            throw null;
        }
        dk5.s sVar = this.f392426q;
        if (sVar != null) {
            return sVar;
        }
        i0(13);
        throw null;
    }

    @Override // ti5.g
    public Collection P() {
        Set set = this.f392427r;
        if (set != null) {
            return set;
        }
        i0(11);
        throw null;
    }

    @Override // ti5.g
    public Collection R() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        i0(19);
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
        ti5.t0 t0Var = this.f392423n;
        if (t0Var != null) {
            return t0Var;
        }
        i0(16);
        throw null;
    }

    @Override // ti5.g
    public boolean f0() {
        return false;
    }

    @Override // ti5.j
    public c2 g() {
        c2 c2Var = this.f392425p;
        if (c2Var != null) {
            return c2Var;
        }
        i0(10);
        throw null;
    }

    @Override // ti5.g
    public boolean g0() {
        return false;
    }

    @Override // ui5.a
    public ui5.k getAnnotations() {
        int i16 = ui5.k.Z0;
        return ui5.i.f373303a;
    }

    @Override // ti5.g, ti5.q, ti5.r0
    public ti5.g0 getVisibility() {
        ti5.g0 g0Var = ti5.f0.f364869e;
        if (g0Var != null) {
            return g0Var;
        }
        i0(17);
        throw null;
    }

    @Override // ti5.g
    public boolean isInline() {
        return false;
    }

    @Override // ti5.g
    public ti5.h j() {
        ti5.h hVar = this.f392424o;
        if (hVar != null) {
            return hVar;
        }
        i0(15);
        throw null;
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
        i0(18);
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
        return this.f392428s;
    }

    @Override // ti5.g
    public boolean t0() {
        return false;
    }

    public String toString() {
        return "class " + getName();
    }

    public final void u0(dk5.s sVar, Set set, ti5.f fVar) {
        if (sVar == null) {
            i0(7);
            throw null;
        }
        if (set == null) {
            i0(8);
            throw null;
        }
        this.f392426q = sVar;
        this.f392427r = set;
        this.f392428s = fVar;
    }
}
