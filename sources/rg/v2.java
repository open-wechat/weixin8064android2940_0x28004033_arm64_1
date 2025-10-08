package rg;

import com.tencent.tinker.loader.shareutil.ShareConstants;
import fl0.a5;

/* loaded from: classes11.dex */
public final class v2 extends w2 {

    /* renamed from: f, reason: collision with root package name */
    public final String f345416f;

    /* renamed from: g, reason: collision with root package name */
    public final int f345417g;

    /* JADX WARN: Illegal instructions before constructor call */
    public v2(String soName, String str, int i16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 4) != 0 ? 1 : i16;
        kotlin.jvm.internal.o.g(soName, "soName");
        super("native", i16);
        this.f345416f = soName;
        this.f345417g = i16;
    }

    @Override // rg.b3
    public int a(f3 threadIdCard) {
        oh5.l lVarGa;
        kotlin.jvm.internal.o.g(threadIdCard, "threadIdCard");
        com.tencent.mm.feature.performance.api.a aVar = (com.tencent.mm.feature.performance.api.a) bv4.n0.c(com.tencent.mm.feature.performance.api.a.class);
        if (aVar == null || (lVarGa = ((a5) aVar).ga(threadIdCard.f345281b)) == null) {
            return 0;
        }
        if (kotlin.jvm.internal.o.b(this.f345416f, ShareConstants.SO_PATH + ((String) lVarGa.f319907d) + ".so")) {
            return this.f345417g;
        }
        return 0;
    }
}
