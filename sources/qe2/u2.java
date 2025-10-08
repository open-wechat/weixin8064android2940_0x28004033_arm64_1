package qe2;

/* loaded from: classes3.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2 f336272d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xd2.x f336273e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(z2 z2Var, xd2.x xVar) {
        super(0);
        this.f336272d = z2Var;
        this.f336273e = xVar;
    }

    @Override // di5.a
    public Object invoke() {
        xd2.x xVar = this.f336273e;
        z2 z2Var = this.f336272d;
        z2Var.f336339m = xVar;
        z2Var.S3(null);
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLotterySlice", "replaceLocalLotteryInfo:" + z2Var.f336339m, null);
        return oh5.f0.f319900a;
    }
}
