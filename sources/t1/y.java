package t1;

/* loaded from: classes12.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f360212d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(di5.l lVar) {
        super(1);
        this.f360212d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        s invalid = (s) obj;
        kotlin.jvm.internal.o.g(invalid, "invalid");
        m mVar = (m) this.f360212d.invoke(invalid);
        synchronized (z.f360214b) {
            z.f360215c = z.f360215c.j(mVar.d());
        }
        return mVar;
    }
}
