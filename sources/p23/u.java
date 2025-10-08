package p23;

/* loaded from: classes8.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323908d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323909e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f323910f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(r0 r0Var, int i16, String str) {
        super(0);
        this.f323908d = r0Var;
        this.f323909e = i16;
        this.f323910f = str;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar = (di5.l) this.f323908d.f323891l.remove(Integer.valueOf(this.f323909e));
        if (lVar != null) {
            lVar.invoke(this.f323910f);
        }
        return oh5.f0.f319900a;
    }
}
