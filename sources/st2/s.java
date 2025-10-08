package st2;

/* loaded from: classes10.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f358926d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar) {
        super(0);
        this.f358926d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        t tVar = this.f358926d;
        return Integer.valueOf((((tVar.f358927a.getHeight() - tVar.f358931e) - tVar.f358932f) - tVar.f358929c) - tVar.f358930d);
    }
}
