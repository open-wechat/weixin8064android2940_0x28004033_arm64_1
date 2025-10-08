package wi5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kk5.v2;
import ti5.x1;

/* loaded from: classes14.dex */
public abstract class d1 extends w implements ti5.n1 {

    /* renamed from: h */
    public boolean f392277h;

    /* renamed from: i */
    public final boolean f392278i;

    /* renamed from: m */
    public final ti5.t0 f392279m;

    /* renamed from: n */
    public final ti5.o1 f392280n;

    /* renamed from: o */
    public final boolean f392281o;

    /* renamed from: p */
    public final ti5.c f392282p;

    /* renamed from: q */
    public ti5.g0 f392283q;

    /* renamed from: r */
    public ti5.n0 f392284r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(ti5.t0 t0Var, ti5.g0 g0Var, ti5.o1 o1Var, ui5.k kVar, sj5.g gVar, boolean z16, boolean z17, boolean z18, ti5.c cVar, x1 x1Var) {
        super(o1Var.e(), kVar, gVar, x1Var);
        if (t0Var == null) {
            v(0);
            throw null;
        }
        if (g0Var == null) {
            v(1);
            throw null;
        }
        if (o1Var == null) {
            v(2);
            throw null;
        }
        if (kVar == null) {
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
        this.f392284r = null;
        this.f392279m = t0Var;
        this.f392283q = g0Var;
        this.f392280n = o1Var;
        this.f392277h = z16;
        this.f392278i = z17;
        this.f392281o = z18;
        this.f392282p = cVar;
    }

    public static /* synthetic */ void v(int i16) {
        String str;
        int i17;
        switch (i16) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 7:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i16) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i17 = 2;
                break;
            case 7:
            default:
                i17 = 3;
                break;
        }
        Object[] objArr = new Object[i17];
        switch (i16) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            case 5:
                objArr[0] = oa.b.SOURCE;
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i16) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 7:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case 10:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i16) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i16) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                throw new IllegalStateException(str2);
            case 7:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // ti5.d
    public void K(Collection collection) {
        if (collection != null) {
            return;
        }
        v(16);
        throw null;
    }

    @Override // ti5.n0
    public boolean L() {
        return false;
    }

    @Override // ti5.b
    public ti5.r1 Y() {
        return s0().Y();
    }

    @Override // ti5.b
    public ti5.r1 a0() {
        return s0().a0();
    }

    @Override // ti5.n0, ti5.a2
    public ti5.n0 d(v2 v2Var) {
        if (v2Var != null) {
            return this;
        }
        v(7);
        throw null;
    }

    @Override // ti5.r0
    public boolean d0() {
        return false;
    }

    @Override // ti5.r0
    public ti5.t0 f() {
        ti5.t0 t0Var = this.f392279m;
        if (t0Var != null) {
            return t0Var;
        }
        v(10);
        throw null;
    }

    @Override // ti5.b
    public List getTypeParameters() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        v(9);
        throw null;
    }

    @Override // ti5.q, ti5.r0
    public ti5.g0 getVisibility() {
        ti5.g0 g0Var = this.f392283q;
        if (g0Var != null) {
            return g0Var;
        }
        v(11);
        throw null;
    }

    @Override // ti5.b
    public boolean h0() {
        return false;
    }

    @Override // ti5.r0
    public boolean isExternal() {
        return this.f392278i;
    }

    @Override // ti5.n0
    public boolean isInfix() {
        return false;
    }

    @Override // ti5.n0
    public boolean isInline() {
        return this.f392281o;
    }

    @Override // ti5.n0
    public boolean isOperator() {
        return false;
    }

    @Override // ti5.n0
    public boolean isSuspend() {
        return false;
    }

    @Override // ti5.d
    public ti5.c j() {
        ti5.c cVar = this.f392282p;
        if (cVar != null) {
            return cVar;
        }
        v(6);
        throw null;
    }

    @Override // ti5.r0
    public boolean k0() {
        return false;
    }

    @Override // ti5.d
    public ti5.d l0(ti5.m mVar, ti5.t0 t0Var, ti5.g0 g0Var, ti5.c cVar, boolean z16) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @Override // ti5.n0
    public ti5.n0 o0() {
        return this.f392284r;
    }

    @Override // ti5.b
    public List p0() {
        List listP0 = s0().p0();
        if (listP0 != null) {
            return listP0;
        }
        v(14);
        throw null;
    }

    @Override // ti5.n0
    public boolean r0() {
        return false;
    }

    @Override // ti5.n0
    public boolean s() {
        return false;
    }

    public ti5.o1 s0() {
        ti5.o1 o1Var = this.f392280n;
        if (o1Var != null) {
            return o1Var;
        }
        v(13);
        throw null;
    }

    public Collection u0(boolean z16) {
        ArrayList arrayList = new ArrayList(0);
        for (ti5.o1 o1Var : s0().i()) {
            ti5.n0 n0VarC = z16 ? o1Var.c() : o1Var.b();
            if (n0VarC != null) {
                arrayList.add(n0VarC);
            }
        }
        return arrayList;
    }

    @Override // ti5.b
    public Object w(ti5.a aVar) {
        return null;
    }

    @Override // ti5.a2
    public /* bridge */ /* synthetic */ ti5.n d(v2 v2Var) {
        d(v2Var);
        return this;
    }
}
