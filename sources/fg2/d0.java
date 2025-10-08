package fg2;

/* loaded from: classes9.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f229051d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f fVar) {
        super(0);
        this.f229051d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        dc5.f fVar = this.f229051d.f229055b;
        if (fVar != null) {
            fVar.pause();
        }
        return oh5.f0.f319900a;
    }
}
