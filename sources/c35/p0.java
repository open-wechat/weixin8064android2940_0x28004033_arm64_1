package c35;

/* loaded from: classes.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s0 f19425d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(s0 s0Var) {
        super(0);
        this.f19425d = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f19425d.getIntent().getIntExtra("INTENT_KEY_SELECT_CONTACT_FROM_SCENE_SUB_TYPE", 0));
    }
}
