package au0;

/* loaded from: classes5.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f9192d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(long j16) {
        super(1);
        this.f9192d = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a0 it = (a0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(it.f9183a);
        sb6.append(':');
        sb6.append(it.f9184b - this.f9192d);
        return sb6.toString();
    }
}
