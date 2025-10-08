package gu;

/* loaded from: classes4.dex */
public final class f2 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g2 f255911d;

    public f2(g2 g2Var) {
        this.f255911d = g2Var;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o rr5, com.tencent.mm.modelbase.n1 n1Var) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        kotlin.jvm.internal.o.g(n1Var, "<anonymous parameter 4>");
        com.tencent.mm.sdk.platformtools.m2.j(this.f255911d.f255918d, "reportUserAction callback " + i16 + ", " + i17, null);
        return 0;
    }
}
