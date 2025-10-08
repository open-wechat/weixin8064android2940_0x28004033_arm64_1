package sh1;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f356356d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f356357e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f356358f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(com.tencent.mm.ui.widget.dialog.r3 r3Var, di5.l lVar, int i16) {
        super(0);
        this.f356356d = r3Var;
        this.f356357e = lVar;
        this.f356358f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        this.f356356d.dismiss();
        this.f356357e.invoke(Boolean.valueOf(this.f356358f == 0));
        return oh5.f0.f319900a;
    }
}
