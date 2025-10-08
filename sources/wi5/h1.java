package wi5;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import ti5.l2;
import ti5.x1;

/* loaded from: classes14.dex */
public class h1 extends d1 implements ti5.q1 {

    /* renamed from: s */
    public l2 f392322s;

    /* renamed from: t */
    public final ti5.q1 f392323t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public h1(ti5.o1 o1Var, ui5.k kVar, ti5.t0 t0Var, ti5.g0 g0Var, boolean z16, boolean z17, boolean z18, ti5.c cVar, ti5.q1 q1Var, x1 x1Var) {
        h1 h1Var;
        h1 h1Var2;
        super(t0Var, g0Var, o1Var, kVar, sj5.g.m("<set-" + o1Var.getName() + ">"), z16, z17, z18, cVar, x1Var);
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
        if (q1Var != 0) {
            h1Var2 = this;
            h1Var = q1Var;
        } else {
            h1Var = this;
            h1Var2 = h1Var;
        }
        h1Var2.f392323t = h1Var;
    }

    public static /* synthetic */ void v(int i16) {
        String str;
        int i17;
        switch (i16) {
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i16) {
            case 10:
            case 11:
            case 12:
            case 13:
                i17 = 2;
                break;
            default:
                i17 = 3;
                break;
        }
        Object[] objArr = new Object[i17];
        switch (i16) {
            case 1:
            case 9:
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
                objArr[0] = "parameter";
                break;
            case 7:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i16) {
            case 10:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i16) {
            case 6:
                objArr[2] = "initialize";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i16) {
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static s1 v0(ti5.q1 q1Var, kk5.o0 o0Var, ui5.k kVar) {
        if (q1Var == null) {
            v(7);
            throw null;
        }
        if (o0Var == null) {
            v(8);
            throw null;
        }
        if (kVar != null) {
            return new s1(q1Var, null, 0, kVar, sj5.i.f356887g, o0Var, false, false, false, null, x1.f364928a);
        }
        v(9);
        throw null;
    }

    @Override // ti5.m
    public Object D(ti5.o oVar, Object obj) {
        return oVar.j(this, obj);
    }

    @Override // ti5.b
    public List V() {
        l2 l2Var = this.f392322s;
        if (l2Var == null) {
            throw new IllegalStateException();
        }
        List listSingletonList = Collections.singletonList(l2Var);
        if (listSingletonList != null) {
            return listSingletonList;
        }
        v(11);
        throw null;
    }

    @Override // ti5.b
    public kk5.o0 getReturnType() {
        kk5.z0 z0VarX = ak5.f.e(this).x();
        if (z0VarX != null) {
            return z0VarX;
        }
        v(12);
        throw null;
    }

    @Override // ti5.d, ti5.b
    public Collection i() {
        Collection collectionU0 = u0(false);
        if (collectionU0 != null) {
            return collectionU0;
        }
        v(10);
        throw null;
    }

    @Override // wi5.w
    /* renamed from: w0 */
    public ti5.q1 a() {
        ti5.q1 q1Var = this.f392323t;
        if (q1Var != null) {
            return q1Var;
        }
        v(13);
        throw null;
    }
}
