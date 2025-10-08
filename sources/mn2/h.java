package mn2;

/* loaded from: classes5.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f305961d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(long j16) {
        super(1);
        this.f305961d = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g it = (g) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.f305958a == this.f305961d);
    }
}
