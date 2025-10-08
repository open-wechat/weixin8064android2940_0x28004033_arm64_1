package b10;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public interface x extends bv4.m {
    static Object cd(x xVar, String str, boolean z16, di5.p pVar, Continuation continuation, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        boolean z17 = z16;
        if ((i16 & 4) != 0) {
            pVar = null;
        }
        ((a10.a) xVar).getClass();
        return rq2.x.f348616a.a(str, "home", "/", z17, pVar, continuation);
    }
}
