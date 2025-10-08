package b43;

/* loaded from: classes6.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f11916d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f11917e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(z zVar, String str) {
        super(0);
        this.f11916d = zVar;
        this.f11917e = str;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f11916d;
        boolean z16 = zVar.f11935k;
        String str = this.f11917e;
        if (z16 && zVar.f11934j) {
            z.c(zVar, str);
        } else {
            zVar.f11932h.add(str);
        }
        return oh5.f0.f319900a;
    }
}
