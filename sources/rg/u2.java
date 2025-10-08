package rg;

import fl0.a5;

/* loaded from: classes11.dex */
public final class u2 extends w2 {

    /* renamed from: f, reason: collision with root package name */
    public final String f345410f;

    /* renamed from: g, reason: collision with root package name */
    public final String f345411g;

    /* renamed from: h, reason: collision with root package name */
    public final int f345412h;

    /* JADX WARN: Illegal instructions before constructor call */
    public u2(String className, String str, int i16, int i17, kotlin.jvm.internal.i iVar) {
        str = (i17 & 2) != 0 ? null : str;
        i16 = (i17 & 4) != 0 ? 1 : i16;
        kotlin.jvm.internal.o.g(className, "className");
        super("java", i16);
        this.f345410f = className;
        this.f345411g = str;
        this.f345412h = i16;
    }

    @Override // rg.b3
    public int a(f3 threadIdCard) {
        oh5.l lVarFa;
        kotlin.jvm.internal.o.g(threadIdCard, "threadIdCard");
        com.tencent.mm.feature.performance.api.a aVar = (com.tencent.mm.feature.performance.api.a) bv4.n0.c(com.tencent.mm.feature.performance.api.a.class);
        if (aVar == null || (lVarFa = ((a5) aVar).fa(threadIdCard.f345281b)) == null || !kotlin.jvm.internal.o.b(this.f345410f, lVarFa.f319907d)) {
            return 0;
        }
        String str = this.f345411g;
        if (str == null || kotlin.jvm.internal.o.b(str, lVarFa.f319908e)) {
            return this.f345412h;
        }
        return 0;
    }
}
