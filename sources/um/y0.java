package um;

/* loaded from: classes7.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z0 f374247d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(z0 z0Var) {
        super(0);
        this.f374247d = z0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f374247d.getIntent().getStringExtra("Single_Chat_Talker");
    }
}
