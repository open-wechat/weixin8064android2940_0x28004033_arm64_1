package s1;

/* loaded from: classes10.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f351395d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p pVar) {
        super(1);
        this.f351395d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        s sVar = this.f351395d.f351412c;
        return Boolean.valueOf(sVar == null ? true : sVar.b(it));
    }
}
