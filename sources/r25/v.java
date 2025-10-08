package r25;

/* loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f341732d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar) {
        super(0);
        this.f341732d = xVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f341732d.f341734d.getIntent().getBooleanExtra("Intent_key_show_iv_arrow", false));
    }
}
