package kj5;

import java.util.Map;
import ti5.x1;

/* loaded from: classes14.dex */
public final class f implements ui5.c {

    /* renamed from: a */
    public static final f f290729a = new f();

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
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters".toString());
    }

    @Override // ui5.c
    public x1 getSource() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters".toString());
    }

    @Override // ui5.c
    public kk5.o0 getType() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters".toString());
    }

    public String toString() {
        return "[EnhancedType]";
    }
}
