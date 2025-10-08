package qb2;

/* loaded from: classes3.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f334212d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f334213e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f334214f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(f0 f0Var, int i16, String str) {
        super(0);
        this.f334212d = f0Var;
        this.f334213e = i16;
        this.f334214f = str;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var = this.f334212d;
        if (f0Var.f334326c == 5) {
            int i16 = this.f334213e;
            if (i16 > 0) {
                com.tencent.mm.plugin.finder.live.view.k0 k0Var = f0Var.f334325b;
                if (k0Var != null) {
                    k0Var.updateVerificationButtonState(f0.b(f0Var, this.f334214f, i16), false);
                }
            } else {
                com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = f0Var.f334325b;
                if (k0Var2 != null) {
                    k0Var2.updateVerificationButtonState(f0Var.f334332i, true);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
