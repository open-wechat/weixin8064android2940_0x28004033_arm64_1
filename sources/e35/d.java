package e35;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f218317d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k kVar) {
        super(0);
        this.f218317d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f218317d.getIntent().getStringExtra("chatroomName");
        return stringExtra == null ? "" : stringExtra;
    }
}
