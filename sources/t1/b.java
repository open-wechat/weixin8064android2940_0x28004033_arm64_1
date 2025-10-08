package t1;

/* loaded from: classes12.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f360114d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f360115e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(di5.l lVar, di5.l lVar2) {
        super(1);
        this.f360114d = lVar;
        this.f360115e = lVar2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int i16;
        s invalid = (s) obj;
        kotlin.jvm.internal.o.g(invalid, "invalid");
        synchronized (z.f360214b) {
            i16 = z.f360216d;
            z.f360216d = i16 + 1;
        }
        return new e(i16, invalid, this.f360114d, this.f360115e);
    }
}
