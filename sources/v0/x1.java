package v0;

/* loaded from: classes.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f377648d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(di5.l lVar) {
        super(1);
        this.f377648d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return this.f377648d.invoke(Long.valueOf(((Number) obj).longValue() / 1));
    }
}
