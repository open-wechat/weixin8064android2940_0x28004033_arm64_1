package um;

/* loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ a0 f374202d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(a0 a0Var) {
        super(0);
        this.f374202d = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f374202d.getIntent().getStringExtra("chatroomName");
        return stringExtra == null ? "" : stringExtra;
    }
}
