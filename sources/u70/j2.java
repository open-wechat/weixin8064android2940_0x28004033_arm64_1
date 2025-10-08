package u70;

/* loaded from: classes.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k2 f370506d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(k2 k2Var) {
        super(0);
        this.f370506d = k2Var;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f370506d.getIntent().getStringExtra("Contact_User");
        return stringExtra == null ? "" : stringExtra;
    }
}
