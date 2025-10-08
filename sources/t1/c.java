package t1;

/* loaded from: classes12.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f360118d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(di5.l lVar) {
        super(1);
        this.f360118d = lVar;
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
        return new j(i16, invalid, this.f360118d);
    }
}
