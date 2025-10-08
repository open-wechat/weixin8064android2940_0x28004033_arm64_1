package ni5;

/* loaded from: classes14.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ti5.d f311638d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f311639e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(ti5.d dVar, int i16) {
        super(0);
        this.f311638d = dVar;
        this.f311639e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        Object obj = this.f311638d.V().get(this.f311639e);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return (ti5.l1) obj;
    }
}
