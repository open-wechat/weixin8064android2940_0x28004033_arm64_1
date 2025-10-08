package g10;

/* loaded from: classes7.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g f234922d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar) {
        super(0);
        this.f234922d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f234922d.getIntent().getStringExtra("received_card_name");
        return stringExtra == null ? "" : stringExtra;
    }
}
