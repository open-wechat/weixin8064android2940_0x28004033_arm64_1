package wj5;

/* loaded from: classes5.dex */
public final class d extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ti5.b f392515d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ti5.b f392516e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ti5.b bVar, ti5.b bVar2) {
        super(2);
        this.f392515d = bVar;
        this.f392516e = bVar2;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(kotlin.jvm.internal.o.b((ti5.m) obj, this.f392515d) && kotlin.jvm.internal.o.b((ti5.m) obj2, this.f392516e));
    }
}
