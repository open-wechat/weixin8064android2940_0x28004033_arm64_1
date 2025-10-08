package p53;

import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public interface t0 extends bv4.m {
    static /* synthetic */ String E9(t0 t0Var, i8 i8Var, String str, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getVideoThumbFullPath");
        }
        if ((i16 & 1) != 0) {
            i8Var = null;
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        return ((y40.b) t0Var).lb(i8Var, str, z16);
    }

    static /* synthetic */ String G5(t0 t0Var, i8 i8Var, v55.w wVar, String str, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getVideoFullPath");
        }
        if ((i16 & 1) != 0) {
            i8Var = null;
        }
        if ((i16 & 8) != 0) {
            z16 = false;
        }
        return ((y40.b) t0Var).cb(i8Var, wVar, str, z16);
    }

    static String Gg(t0 t0Var, g73.f fVar, String str, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFullThumbPath");
        }
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        return ((y40.b) t0Var).Ra(fVar, str, z16, false);
    }

    static String J5(t0 t0Var, g73.f fVar, v55.w resType, String str, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getVideoFullPathWithSimpleMsg");
        }
        if ((i16 & 1) != 0) {
            fVar = null;
        }
        if ((i16 & 8) != 0) {
            z16 = false;
        }
        y40.b bVar = (y40.b) t0Var;
        bVar.getClass();
        kotlin.jvm.internal.o.g(resType, "resType");
        return bVar.hb(v55.p.f378948i.d(fVar, resType, str), z16);
    }

    static /* synthetic */ String P7(t0 t0Var, i8 i8Var, String str, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFullThumbPath");
        }
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        return ((y40.b) t0Var).Pa(i8Var, str, z16);
    }

    static /* synthetic */ String X9(t0 t0Var, i8 i8Var, v55.w wVar, String str, String str2, String str3, boolean z16, boolean z17, int i16, Object obj) {
        if (obj == null) {
            return ((y40.b) t0Var).Ca(i8Var, wVar, str, str2, str3, (i16 & 32) != 0 ? true : z16, (i16 & 64) != 0 ? false : z17);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFullPath");
    }

    static /* synthetic */ String Z2(t0 t0Var, g73.f fVar, v55.w wVar, String str, String str2, String str3, boolean z16, boolean z17, int i16, Object obj) {
        if (obj == null) {
            return ((y40.b) t0Var).Na(fVar, wVar, str, str2, str3, (i16 & 32) != 0 ? true : z16, (i16 & 64) != 0 ? false : z17);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFullPathWithSimpleMsg");
    }

    static /* synthetic */ String f7(t0 t0Var, g73.f fVar, String str, boolean z16, boolean z17, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFullThumbPath");
        }
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        if ((i16 & 8) != 0) {
            z17 = false;
        }
        return ((y40.b) t0Var).Ra(fVar, str, z16, z17);
    }

    static String re(t0 t0Var, g73.f fVar, String str, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getVideoThumbFullPathWithSimpleMsg");
        }
        if ((i16 & 1) != 0) {
            fVar = null;
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        y40.b bVar = (y40.b) t0Var;
        bVar.getClass();
        return bVar.hb(v55.p.f378948i.d(fVar, v55.w.f378992t, str), z16);
    }
}
