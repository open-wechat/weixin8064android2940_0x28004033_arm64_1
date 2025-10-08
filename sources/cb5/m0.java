package cb5;

/* loaded from: classes14.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f21968d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(h hVar) {
        super(1);
        this.f21968d = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h hVar = this.f21968d;
        if (hVar.f21925i) {
            hVar.f21925i = false;
            hVar.f21917a.removeCallbacks(hVar.f21924h);
            hVar.f21923g.forceFinished(true);
            hVar.f21922f.invoke();
        }
        return oh5.f0.f319900a;
    }
}
