package wj5;

import java.util.Collections;
import java.util.List;
import ti5.g0;
import ti5.x1;

/* loaded from: classes14.dex */
public class g extends wi5.r {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ti5.g gVar, x1 x1Var, boolean z16) {
        g0 g0Var;
        super(gVar, null, ui5.i.f373303a, true, ti5.c.DECLARATION, x1Var);
        if (gVar == null) {
            v(0);
            throw null;
        }
        if (x1Var == null) {
            v(1);
            throw null;
        }
        int i16 = ui5.k.Z0;
        List listEmptyList = Collections.emptyList();
        int i17 = i.f392520a;
        ti5.h hVarJ = gVar.j();
        if (hVarJ == ti5.h.f364886f || hVarJ.h()) {
            g0Var = ti5.f0.f364865a;
            if (g0Var == null) {
                i.a(49);
                throw null;
            }
        } else if (i.r(gVar)) {
            if (z16) {
                g0Var = ti5.f0.f364867c;
                if (g0Var == null) {
                    i.a(50);
                    throw null;
                }
            } else {
                g0Var = ti5.f0.f364865a;
                if (g0Var == null) {
                    i.a(51);
                    throw null;
                }
            }
        } else if (i.l(gVar)) {
            g0Var = ti5.f0.f364874j;
            if (g0Var == null) {
                i.a(52);
                throw null;
            }
        } else {
            g0Var = ti5.f0.f364869e;
            if (g0Var == null) {
                i.a(53);
                throw null;
            }
        }
        G0(listEmptyList, g0Var);
    }

    public static /* synthetic */ void v(int i16) {
        Object[] objArr = new Object[3];
        if (i16 != 1) {
            objArr[0] = "containingClass";
        } else {
            objArr[0] = oa.b.SOURCE;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory$DefaultClassConstructorDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }
}
