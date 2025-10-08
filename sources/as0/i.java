package as0;

/* loaded from: classes6.dex */
public final class i extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f8864d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ os0.l f8865e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(y yVar, os0.l lVar) {
        super(2);
        this.f8864d = yVar;
        this.f8865e = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        kotlinx.coroutines.l.d(this.f8864d.getMainScope(), null, null, new h(this.f8865e, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), null), 3, null);
        return oh5.f0.f319900a;
    }
}
