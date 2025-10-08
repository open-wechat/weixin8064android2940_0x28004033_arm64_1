package eb5;

/* loaded from: classes14.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f220336d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f220337e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f220338f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wa5.v f220339g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(a1 a1Var, String str, float f16, wa5.v vVar) {
        super(0);
        this.f220336d = a1Var;
        this.f220337e = str;
        this.f220338f = f16;
        this.f220339g = vVar;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f220336d.f220152b + ". " + this.f220337e + ". animated running. fraction=" + this.f220338f + ", userTransform=" + wa5.w.c(this.f220339g);
    }
}
