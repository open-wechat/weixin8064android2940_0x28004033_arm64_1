package mn2;

/* loaded from: classes10.dex */
public final class k extends cc4.a {

    /* renamed from: n, reason: collision with root package name */
    public final r64.a f305976n;

    public k(r64.a mediaInfo) {
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        this.f305976n = mediaInfo;
        this.f22830d = 0L;
        this.f22831e = mediaInfo.f342871g;
        this.f22832f = (r2 - 0) / 1000.0f;
    }

    @Override // cc4.a
    public long a() {
        r64.a aVar = this.f305976n;
        return aVar.f342878n + aVar.f342879o;
    }

    @Override // cc4.a
    public float b() {
        return 1.0f;
    }

    @Override // cc4.a
    public long c() {
        return this.f305976n.f342878n;
    }

    @Override // cc4.a
    public long d() {
        return this.f305976n.f342871g;
    }

    @Override // cc4.a
    public boolean e() {
        String path = this.f305976n.f342884t;
        kotlin.jvm.internal.o.f(path, "path");
        return path.length() == 0;
    }
}
