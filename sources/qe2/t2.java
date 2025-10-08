package qe2;

/* loaded from: classes3.dex */
public final class t2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f336264d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z2 f336265e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f336266f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(boolean z16, z2 z2Var, String str) {
        super(0);
        this.f336264d = z16;
        this.f336265e = z2Var;
        this.f336266f = str;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f336266f;
        z2 z2Var = this.f336265e;
        boolean z16 = this.f336264d;
        if (z16) {
            z2Var.Q3(str);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLotterySlice", "removeLotteryInfoFromList localLotteryInfo:" + z2Var.f336339m + " remove:" + ah0.v.c0(z2Var.f336338i, new s2(str)) + ",saveId:" + z16 + '!', null);
        z2Var.N3("remove", false);
        return oh5.f0.f319900a;
    }
}
