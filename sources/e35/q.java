package e35;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z f218342d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(z zVar) {
        super(0);
        this.f218342d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f218342d.getIntent().getBooleanExtra("addGroupManager", false));
    }
}
