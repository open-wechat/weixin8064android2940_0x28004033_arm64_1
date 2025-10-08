package j35;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f276570d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar) {
        super(0);
        this.f276570d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        t tVar = this.f276570d;
        return Integer.valueOf(tVar.getIntent().getIntExtra("Select_Conv_Type", tVar.f276573d));
    }
}
