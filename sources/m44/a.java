package m44;

/* loaded from: classes7.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l44.z f302459d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f302460e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f302461f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f302462g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(l44.z zVar, int i16, String str, boolean z16) {
        super(0);
        this.f302459d = zVar;
        this.f302460e = i16;
        this.f302461f = str;
        this.f302462g = z16;
    }

    @Override // di5.a
    public Object invoke() {
        this.f302459d.onResult(this.f302460e, this.f302461f, this.f302462g);
        return oh5.f0.f319900a;
    }
}
