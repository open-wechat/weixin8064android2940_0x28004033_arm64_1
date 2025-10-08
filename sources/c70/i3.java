package c70;

/* loaded from: classes8.dex */
public interface i3 extends bv4.m {
    static void y5(i3 i3Var, String str, long j16, String str2, String str3, String str4, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: noteProcessCall");
        }
        if ((i16 & 2) != 0) {
            j16 = System.currentTimeMillis();
        }
        long j17 = j16;
        if ((i16 & 4) != 0) {
            str2 = com.tencent.mm.app.z.f51272c;
            kotlin.jvm.internal.o.f(str2, "getProcessName(...)");
        }
        String str5 = str2;
        if ((i16 & 16) != 0) {
            str4 = null;
        }
        ((com.tencent.mm.feature.performance.q) i3Var).ma(str, j17, str5, str3, str4);
    }
}
