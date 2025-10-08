package wi5;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import ti5.x1;

/* loaded from: classes14.dex */
public class g1 extends d1 implements ti5.p1 {

    /* renamed from: s, reason: collision with root package name */
    public kk5.o0 f392318s;

    /* renamed from: t, reason: collision with root package name */
    public final ti5.p1 f392319t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g1(ti5.o1 o1Var, ui5.k kVar, ti5.t0 t0Var, ti5.g0 g0Var, boolean z16, boolean z17, boolean z18, ti5.c cVar, ti5.p1 p1Var, x1 x1Var) {
        g1 g1Var;
        g1 g1Var2;
        super(t0Var, g0Var, o1Var, kVar, sj5.g.m("<get-" + o1Var.getName() + ">"), z16, z17, z18, cVar, x1Var);
        if (o1Var == null) {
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
        if (cVar == null) {
            v(4);
            throw null;
        }
        if (x1Var == null) {
            v(5);
            throw null;
        }
        if (p1Var != 0) {
            g1Var2 = this;
            g1Var = p1Var;
        } else {
            g1Var = this;
            g1Var2 = g1Var;
        }
        g1Var2.f392319t = g1Var;
    }

    public static /* synthetic */ void v(int i16) {
        String str = (i16 == 6 || i16 == 7 || i16 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 6 || i16 == 7 || i16 == 8) ? 2 : 3];
        switch (i16) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = oa.b.SOURCE;
                break;
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i16 == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i16 == 7) {
            objArr[1] = "getValueParameters";
        } else if (i16 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i16 != 6 && i16 != 7 && i16 != 8) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i16 != 6 && i16 != 7 && i16 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // ti5.m
    public Object D(ti5.o oVar, Object obj) {
        return oVar.b(this, obj);
    }

    @Override // ti5.b
    public List V() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        v(7);
        throw null;
    }

    @Override // ti5.b
    public kk5.o0 getReturnType() {
        return this.f392318s;
    }

    @Override // ti5.d, ti5.b
    public Collection i() {
        return u0(true);
    }

    @Override // wi5.w
    /* renamed from: v0, reason: merged with bridge method [inline-methods] */
    public ti5.p1 a() {
        ti5.p1 p1Var = this.f392319t;
        if (p1Var != null) {
            return p1Var;
        }
        v(8);
        throw null;
    }

    public void w0(kk5.o0 o0Var) {
        if (o0Var == null) {
            o0Var = s0().getType();
        }
        this.f392318s = o0Var;
    }
}
