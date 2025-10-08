package gc5;

/* loaded from: classes13.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ long f237379d;

    /* renamed from: e */
    public final /* synthetic */ v f237380e;

    /* renamed from: f */
    public final /* synthetic */ long f237381f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(long j16, v vVar, long j17) {
        super(0);
        this.f237379d = j16;
        this.f237380e = vVar;
        this.f237381f = j17;
    }

    @Override // di5.a
    public Object invoke() {
        hc5.b bVar;
        v vVar = this.f237380e;
        com.tencent.wechat.aff.iam_scan.f0 f0Var = vVar.f237443d;
        long j16 = this.f237379d;
        if ((f0Var != null && j16 == f0Var.f202820d) && (bVar = vVar.f237452m) != null) {
            bVar.c(j16, this.f237381f);
        }
        return oh5.f0.f319900a;
    }
}
