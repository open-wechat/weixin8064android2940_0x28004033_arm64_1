package wi5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kk5.c2;
import ti5.j2;
import ti5.x1;

/* loaded from: classes14.dex */
public class y0 extends s {

    /* renamed from: n, reason: collision with root package name */
    public final ti5.h f392452n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f392453o;

    /* renamed from: p, reason: collision with root package name */
    public ti5.t0 f392454p;

    /* renamed from: q, reason: collision with root package name */
    public ti5.g0 f392455q;

    /* renamed from: r, reason: collision with root package name */
    public c2 f392456r;

    /* renamed from: s, reason: collision with root package name */
    public List f392457s;

    /* renamed from: t, reason: collision with root package name */
    public final Collection f392458t;

    /* renamed from: u, reason: collision with root package name */
    public final jk5.c0 f392459u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(ti5.m mVar, ti5.h hVar, boolean z16, boolean z17, sj5.g gVar, x1 x1Var, jk5.c0 c0Var) {
        super(c0Var, mVar, gVar, x1Var, z17);
        if (mVar == null) {
            i0(0);
            throw null;
        }
        if (hVar == null) {
            i0(1);
            throw null;
        }
        if (gVar == null) {
            i0(2);
            throw null;
        }
        if (x1Var == null) {
            i0(3);
            throw null;
        }
        if (c0Var == null) {
            i0(4);
            throw null;
        }
        this.f392458t = new ArrayList();
        this.f392459u = c0Var;
        this.f392452n = hVar;
        this.f392453o = z16;
    }

    public static /* synthetic */ void i0(int i16) {
        String str;
        int i17;
        switch (i16) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i16) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                i17 = 2;
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                i17 = 3;
                break;
        }
        Object[] objArr = new Object[i17];
        switch (i16) {
            case 1:
                objArr[0] = "kind";
                break;
            case 2:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            case 3:
                objArr[0] = oa.b.SOURCE;
                break;
            case 4:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 9:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "supertype";
                break;
            case 14:
                objArr[0] = "typeParameters";
                break;
            case 16:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i16) {
            case 5:
                objArr[1] = "getAnnotations";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 7:
                objArr[1] = "getModality";
                break;
            case 8:
                objArr[1] = "getKind";
                break;
            case 10:
                objArr[1] = "getVisibility";
                break;
            case 11:
                objArr[1] = "getTypeConstructor";
                break;
            case 13:
                objArr[1] = "getConstructors";
                break;
            case 15:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 17:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 18:
                objArr[1] = "getStaticScope";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i16) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 9:
                objArr[2] = "setVisibility";
                break;
            case 12:
                objArr[2] = "addSupertype";
                break;
            case 14:
                objArr[2] = "setTypeParameterDescriptors";
                break;
            case 16:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i16) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // wi5.s0
    public dk5.s N(lk5.l lVar) {
        if (lVar != null) {
            return dk5.r.f212256b;
        }
        i0(16);
        throw null;
    }

    @Override // ti5.g
    public Collection P() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet != null) {
            return setEmptySet;
        }
        i0(13);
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
        ti5.t0 t0Var = this.f392454p;
        if (t0Var != null) {
            return t0Var;
        }
        i0(7);
        throw null;
    }

    @Override // ti5.g
    public boolean f0() {
        return false;
    }

    @Override // ti5.j
    public c2 g() {
        c2 c2Var = this.f392456r;
        if (c2Var != null) {
            return c2Var;
        }
        i0(11);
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
        ti5.g0 g0Var = this.f392455q;
        if (g0Var != null) {
            return g0Var;
        }
        i0(10);
        throw null;
    }

    @Override // ti5.g
    public boolean isInline() {
        return false;
    }

    @Override // ti5.g
    public ti5.h j() {
        ti5.h hVar = this.f392452n;
        if (hVar != null) {
            return hVar;
        }
        i0(8);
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
        List list = this.f392457s;
        if (list != null) {
            return list;
        }
        i0(15);
        throw null;
    }

    @Override // ti5.g
    public dk5.s m0() {
        return dk5.r.f212256b;
    }

    @Override // ti5.k
    public boolean q() {
        return this.f392453o;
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
        return v.N(this);
    }
}
