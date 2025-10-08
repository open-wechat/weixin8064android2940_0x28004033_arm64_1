package c35;

/* loaded from: classes.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f19423d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(s0 s0Var) {
        super(0);
        this.f19423d = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f19423d.getIntent().getIntExtra("INTENT_KEY_SELECT_CONTACT_FROM_SCENE", 0));
    }
}
