package wi5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import kk5.d3;
import ti5.c2;
import ti5.e2;
import ti5.x1;

/* loaded from: classes14.dex */
public abstract class q extends w implements e2 {

    /* renamed from: h, reason: collision with root package name */
    public final d3 f392399h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f392400i;

    /* renamed from: m, reason: collision with root package name */
    public final int f392401m;

    /* renamed from: n, reason: collision with root package name */
    public final jk5.x f392402n;

    /* renamed from: o, reason: collision with root package name */
    public final jk5.x f392403o;

    /* renamed from: p, reason: collision with root package name */
    public final jk5.c0 f392404p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(jk5.c0 c0Var, ti5.m mVar, ui5.k kVar, sj5.g gVar, d3 d3Var, boolean z16, int i16, x1 x1Var, c2 c2Var) {
        super(mVar, kVar, gVar, x1Var);
        if (c0Var == null) {
            v(0);
            throw null;
        }
        if (mVar == null) {
            v(1);
            throw null;
        }
        if (kVar == null) {
            v(2);
            throw null;
        }
        if (gVar == null) {
            v(3);
            throw null;
        }
        if (d3Var == null) {
            v(4);
            throw null;
        }
        if (x1Var == null) {
            v(5);
            throw null;
        }
        if (c2Var == null) {
            v(6);
            throw null;
        }
        this.f392399h = d3Var;
        this.f392400i = z16;
        this.f392401m = i16;
        m mVar2 = new m(this, c0Var, c2Var);
        jk5.u uVar = (jk5.u) c0Var;
        this.f392402n = uVar.b(mVar2);
        this.f392403o = uVar.b(new o(this, gVar));
        this.f392404p = uVar;
    }

    public static /* synthetic */ void v(int i16) {
        String str;
        int i17;
        switch (i16) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i16) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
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
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = oa.b.SOURCE;
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i16) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i16) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i16) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // ti5.m
    public Object D(ti5.o oVar, Object obj) {
        return oVar.g(this, obj);
    }

    @Override // ti5.e2
    public jk5.c0 Z() {
        jk5.c0 c0Var = this.f392404p;
        if (c0Var != null) {
            return c0Var;
        }
        v(14);
        throw null;
    }

    @Override // wi5.w, wi5.v, ti5.m
    public ti5.j a() {
        return this;
    }

    @Override // ti5.e2, ti5.j
    public final kk5.c2 g() {
        kk5.c2 c2Var = (kk5.c2) ((jk5.o) this.f392402n).invoke();
        if (c2Var != null) {
            return c2Var;
        }
        v(9);
        throw null;
    }

    @Override // ti5.e2
    public int getIndex() {
        return this.f392401m;
    }

    @Override // ti5.e2
    public List getUpperBounds() {
        List listA = ((p) g()).a();
        if (listA != null) {
            return listA;
        }
        v(8);
        throw null;
    }

    @Override // wi5.w
    /* renamed from: i0 */
    public ti5.p a() {
        return this;
    }

    @Override // ti5.j
    public kk5.z0 k() {
        kk5.z0 z0Var = (kk5.z0) ((jk5.o) this.f392403o).invoke();
        if (z0Var != null) {
            return z0Var;
        }
        v(10);
        throw null;
    }

    @Override // ti5.e2
    public boolean p() {
        return this.f392400i;
    }

    @Override // ti5.e2
    public d3 r() {
        d3 d3Var = this.f392399h;
        if (d3Var != null) {
            return d3Var;
        }
        v(7);
        throw null;
    }

    public List s0(List list) {
        if (list == null) {
            v(12);
            throw null;
        }
        if (list != null) {
            return list;
        }
        v(13);
        throw null;
    }

    public abstract List u0();

    @Override // ti5.e2
    public boolean z() {
        return false;
    }

    @Override // wi5.w, wi5.v, ti5.m
    public ti5.m a() {
        return this;
    }

    @Override // wi5.w, wi5.v, ti5.m
    public e2 a() {
        return this;
    }
}
