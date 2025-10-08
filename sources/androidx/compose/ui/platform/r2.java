package androidx.compose.ui.platform;

/* loaded from: classes11.dex */
public final class r2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f6398d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h5.b f6399e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f6400f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(boolean z16, h5.b bVar, String str) {
        super(0);
        this.f6398d = z16;
        this.f6399e = bVar;
        this.f6400f = str;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f6398d) {
            h5.b bVar = this.f6399e;
            bVar.getClass();
            String key = this.f6400f;
            kotlin.jvm.internal.o.g(key, "key");
            bVar.f259101a.g(key);
        }
        return oh5.f0.f319900a;
    }
}
