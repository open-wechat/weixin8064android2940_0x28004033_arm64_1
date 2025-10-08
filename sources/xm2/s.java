package xm2;

/* loaded from: classes14.dex */
public final class s extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f425159d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar) {
        super(2);
        this.f425159d = tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        if (((Number) obj2).intValue() + ((Number) obj).intValue() == 0) {
            t tVar = this.f425159d;
            tVar.a(tVar.f425186h, "onPreloadComplete");
        }
        return oh5.f0.f319900a;
    }
}
