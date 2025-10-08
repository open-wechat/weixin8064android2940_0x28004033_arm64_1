package vi2;

/* loaded from: classes2.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f382278d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(p2 p2Var) {
        super(0);
        this.f382278d = p2Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f382278d.getIntent().getIntExtra("KEY_ACTION_TYPE", 0));
    }
}
