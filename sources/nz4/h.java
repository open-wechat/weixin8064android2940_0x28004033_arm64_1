package nz4;

/* loaded from: classes7.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k f315674d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar) {
        super(0);
        this.f315674d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f315674d.getIntent().getLongExtra("app_msg_id", -1L));
    }
}
