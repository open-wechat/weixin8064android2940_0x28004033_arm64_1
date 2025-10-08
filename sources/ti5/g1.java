package ti5;

/* loaded from: classes14.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sj5.c f364882d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(sj5.c cVar) {
        super(1);
        this.f364882d = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sj5.c it = (sj5.c) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(!it.d() && kotlin.jvm.internal.o.b(it.e(), this.f364882d));
    }
}
