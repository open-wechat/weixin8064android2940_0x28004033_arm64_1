package wm2;

/* loaded from: classes2.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ x0 f393654d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(x0 x0Var) {
        super(0);
        this.f393654d = x0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f393654d.f393657d.getIntent().getStringExtra("KEY_FINDER_POST_TOPIC_WORD");
        return stringExtra == null ? "" : stringExtra;
    }
}
