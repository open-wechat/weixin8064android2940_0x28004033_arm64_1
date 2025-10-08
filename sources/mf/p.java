package mf;

/* loaded from: classes12.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f304698d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f304699e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(b0 b0Var, boolean z16) {
        super(0);
        this.f304698d = b0Var;
        this.f304699e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f304698d;
        boolean z16 = this.f304699e;
        b0Var.onKeyboardHeightChanged(z16, z16 ? b0Var.f304631i : 0, false);
        return oh5.f0.f319900a;
    }
}
