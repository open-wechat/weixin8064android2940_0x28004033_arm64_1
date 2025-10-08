package nz4;

/* loaded from: classes7.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f315688d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar) {
        super(0);
        this.f315688d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f315688d.getIntent().getStringExtra("msg_talker");
    }
}
