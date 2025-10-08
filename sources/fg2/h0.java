package fg2;

/* loaded from: classes9.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f229066d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(int i16) {
        super(1);
        this.f229066d = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        f it = (f) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.f229054a == this.f229066d);
    }
}
