package mr4;

/* loaded from: classes9.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Comparable f306415d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Comparable comparable) {
        super(1);
        this.f306415d = comparable;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Integer.valueOf(rh5.a.b(Long.valueOf(((kr4.e) obj).f293775f), this.f306415d));
    }
}
