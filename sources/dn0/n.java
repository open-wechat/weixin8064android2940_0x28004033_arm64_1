package dn0;

/* loaded from: classes13.dex */
public final class n extends pm0.c {

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f215076t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f215077u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(int i16, int i17, int i18) {
        super(0, 0, 0, 0, i16, i17, 15, null);
        this.f215076t = i16;
        this.f215077u = i18;
    }

    @Override // pm0.c
    public rm0.a f() {
        return wm0.d.f393530a.a() ? new rm0.e(this.f328709a, this.f328710b, this.f328711c, this.f328712d, this.f215076t, this.f328714f) : new rm0.c(this.f328709a, this.f328710b, this.f328711c, this.f328712d, this.f215076t, this.f328714f);
    }

    @Override // pm0.c
    public lm0.c g() {
        if (this.f215077u != 1) {
            return this.f328718j;
        }
        rm0.a aVar = this.f328715g;
        if (aVar != null) {
            return aVar.f346939i;
        }
        return null;
    }
}
