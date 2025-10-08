package wm2;

/* loaded from: classes2.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ x0 f393652d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(x0 x0Var) {
        super(0);
        this.f393652d = x0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f393652d.f393657d.getIntent().getStringExtra("KEY_FINDER_TARGET_TEMPLATE_ID");
        return stringExtra == null ? "" : stringExtra;
    }
}
