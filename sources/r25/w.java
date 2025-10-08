package r25;

/* loaded from: classes.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f341733d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar) {
        super(0);
        this.f341733d = xVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f341733d.f341734d.getIntent().getBooleanExtra("Intent_KEY_SHOW_IV_MORE", false));
    }
}
