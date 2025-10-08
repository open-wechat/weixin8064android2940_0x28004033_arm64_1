package sq0;

import ap.i;
import bv4.m;
import bv4.n0;
import f12.o2;
import jb0.v;
import kotlin.jvm.internal.o;
import m00.k0;

/* loaded from: classes6.dex */
public abstract class f {
    public static final void a(boolean z16, String outputFilePath) {
        o.g(outputFilePath, "outputFilePath");
        m mVarC = n0.c(k0.class);
        o.f(mVarC, "getService(...)");
        m mVarC2 = n0.c(i.class);
        o.f(mVarC2, "getService(...)");
        if (!ap.n0.b((i) mVarC2) || z16) {
            return;
        }
        m mVarC3 = n0.c(v.class);
        o.f(mVarC3, "getService(...)");
        ((o2) ((v) mVarC3)).Ia(outputFilePath);
    }
}
