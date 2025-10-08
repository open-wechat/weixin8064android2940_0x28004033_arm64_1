package sk2;

/* loaded from: classes2.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f356998d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(u uVar) {
        super(0);
        this.f356998d = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f356998d.getIntent().getBooleanExtra("allow_pull_top", false));
    }
}
