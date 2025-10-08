package u81;

/* loaded from: classes8.dex */
public interface g extends bv4.m {
    static /* synthetic */ void x1(g gVar, boolean z16, String str, String str2, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doReport");
        }
        if ((i17 & 1) != 0) {
            z16 = false;
        }
        if ((i17 & 2) != 0) {
            str = "";
        }
        if ((i17 & 4) != 0) {
            str2 = "";
        }
        ((com.tencent.mm.plugin.appbrand.report.g1) gVar).fa(z16, str, str2, i16);
    }
}
