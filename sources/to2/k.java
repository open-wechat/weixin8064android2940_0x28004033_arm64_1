package to2;

/* loaded from: classes2.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f366269d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(long j16) {
        super(1);
        this.f366269d = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l75.a it = (l75.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.f296476a == this.f366269d);
    }
}
