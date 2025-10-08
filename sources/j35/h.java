package j35;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t f276545d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(t tVar) {
        super(0);
        this.f276545d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f276545d.getIntent().getBooleanExtra("key_canSelectOpenIM", false));
    }
}
