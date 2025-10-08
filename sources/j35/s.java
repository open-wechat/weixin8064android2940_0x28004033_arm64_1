package j35;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f276572d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar) {
        super(0);
        this.f276572d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f276572d.getIntent().getStringExtra("key_tipWord");
    }
}
