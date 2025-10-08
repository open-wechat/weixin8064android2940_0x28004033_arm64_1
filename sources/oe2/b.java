package oe2;

/* loaded from: classes10.dex */
public final class b implements rh.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f318890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f318891e;

    public b(int i16, d dVar) {
        this.f318890d = i16;
        this.f318891e = dVar;
    }

    @Override // rh.a
    public void a(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DefaultBitmapMemoryCache", "[systemTrim] level(" + i16 + ") trim to " + this.f318890d, null);
        this.f318891e.f318910a.clear();
    }

    @Override // rh.a
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DefaultBitmapMemoryCache", "[backgroundTrim] trim to " + this.f318890d, null);
        this.f318891e.f318910a.clear();
    }
}
