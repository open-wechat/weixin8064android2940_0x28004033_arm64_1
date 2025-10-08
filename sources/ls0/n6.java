package ls0;

/* loaded from: classes6.dex */
public final class n6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f299864d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l7 f299865e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(String str, l7 l7Var) {
        super(1);
        this.f299864d = str;
        this.f299865e = l7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "recreateWithMusicID: " + this.f299864d + " try cancel", null);
        l7 l7Var = this.f299865e;
        l7Var.f299798f = kotlinx.coroutines.l.d(l7Var.f299797e, null, null, new m6(l7Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
