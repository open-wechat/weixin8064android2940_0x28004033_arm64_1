package u2;

/* loaded from: classes12.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final k0 f369071d = new k0();

    public k0() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String str;
        oh5.b bVar;
        a aVar = (a) obj;
        a childValue = (a) obj2;
        kotlin.jvm.internal.o.g(childValue, "childValue");
        if (aVar == null || (str = aVar.f368995a) == null) {
            str = childValue.f368995a;
        }
        if (aVar == null || (bVar = aVar.f368996b) == null) {
            bVar = childValue.f368996b;
        }
        return new a(str, bVar);
    }
}
