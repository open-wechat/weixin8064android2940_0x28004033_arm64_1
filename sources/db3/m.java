package db3;

/* loaded from: classes7.dex */
public final class m implements jb3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.mv.ui.uic.d0 f209794a;

    public m(com.tencent.mm.plugin.mv.ui.uic.d0 d0Var) {
        this.f209794a = d0Var;
    }

    @Override // jb3.a
    public void a(Long l16, String str, long j16) {
        jb3.a aVar = this.f209794a.f142278d;
        if (aVar != null) {
            aVar.a(l16, str, j16);
        }
    }

    @Override // jb3.a
    public void b(Long l16, String str, long j16) {
        jb3.a aVar = this.f209794a.f142278d;
        if (aVar != null) {
            aVar.b(l16, str, j16);
        }
    }

    @Override // jb3.a
    public void c(long j16, String nonceId) {
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        jb3.a aVar = this.f209794a.f142278d;
        if (aVar != null) {
            aVar.c(j16, nonceId);
        }
    }
}
