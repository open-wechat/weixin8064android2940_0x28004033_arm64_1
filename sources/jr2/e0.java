package jr2;

/* loaded from: classes12.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f283149d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f283150e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(k0 k0Var, long j16) {
        super(2);
        this.f283149d = k0Var;
        this.f283150e = j16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ah0.v.V(new d0(this.f283149d, ((Number) obj).intValue(), ((Number) obj2).intValue(), this.f283150e));
        return oh5.f0.f319900a;
    }
}
