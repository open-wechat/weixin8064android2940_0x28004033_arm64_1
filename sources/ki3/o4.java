package ki3;

/* loaded from: classes13.dex */
public final class o4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f290171d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(r4 r4Var) {
        super(0);
        this.f290171d = r4Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("notice: configProvider is null  ");
        r4 r4Var = this.f290171d;
        sb6.append(r4Var.f290247h);
        sb6.append("  ");
        sb6.append(r4Var.f290246g);
        sb6.append(' ');
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemuxPlugin", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
