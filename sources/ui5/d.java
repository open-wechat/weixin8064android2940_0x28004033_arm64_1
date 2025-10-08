package ui5;

import java.util.Map;
import kk5.o0;
import ti5.x1;

/* loaded from: classes14.dex */
public class d implements c {

    /* renamed from: a, reason: collision with root package name */
    public final o0 f373283a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f373284b;

    /* renamed from: c, reason: collision with root package name */
    public final x1 f373285c;

    public d(o0 o0Var, Map map, x1 x1Var) {
        if (o0Var == null) {
            d(0);
            throw null;
        }
        if (map == null) {
            d(1);
            throw null;
        }
        if (x1Var == null) {
            d(2);
            throw null;
        }
        this.f373283a = o0Var;
        this.f373284b = map;
        this.f373285c = x1Var;
    }

    public static /* synthetic */ void d(int i16) {
        String str = (i16 == 3 || i16 == 4 || i16 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 3 || i16 == 4 || i16 == 5) ? 2 : 3];
        if (i16 == 1) {
            objArr[0] = "valueArguments";
        } else if (i16 == 2) {
            objArr[0] = oa.b.SOURCE;
        } else if (i16 == 3 || i16 == 4 || i16 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i16 == 3) {
            objArr[1] = "getType";
        } else if (i16 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i16 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i16 != 3 && i16 != 4 && i16 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i16 != 3 && i16 != 4 && i16 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // ui5.c
    public sj5.c a() {
        ti5.g gVarD = ak5.f.d(this);
        if (gVarD == null) {
            return null;
        }
        if (mk5.m.f(gVarD)) {
            gVarD = null;
        }
        if (gVarD != null) {
            return ak5.f.c(gVarD);
        }
        return null;
    }

    @Override // ui5.c
    public Map c() {
        Map map = this.f373284b;
        if (map != null) {
            return map;
        }
        d(4);
        throw null;
    }

    @Override // ui5.c
    public x1 getSource() {
        x1 x1Var = this.f373285c;
        if (x1Var != null) {
            return x1Var;
        }
        d(5);
        throw null;
    }

    @Override // ui5.c
    public o0 getType() {
        o0 o0Var = this.f373283a;
        if (o0Var != null) {
            return o0Var;
        }
        d(3);
        throw null;
    }

    public String toString() {
        return vj5.s.f383640a.q(this, null);
    }
}
