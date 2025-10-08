package f12;

/* loaded from: classes3.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f225562d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(String str) {
        super(1);
        this.f225562d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String host = (String) obj;
        kotlin.jvm.internal.o.g(host, "host");
        return Boolean.valueOf(kotlin.jvm.internal.o.b(host, this.f225562d));
    }
}
