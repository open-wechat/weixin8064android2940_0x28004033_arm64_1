package tl5;

import pl5.c1;
import pl5.n0;

/* loaded from: classes14.dex */
public final class j extends c1 {

    /* renamed from: d, reason: collision with root package name */
    public final String f365743d;

    /* renamed from: e, reason: collision with root package name */
    public final long f365744e;

    /* renamed from: f, reason: collision with root package name */
    public final bm5.m f365745f;

    public j(String str, long j16, bm5.m mVar) {
        this.f365743d = str;
        this.f365744e = j16;
        this.f365745f = mVar;
    }

    @Override // pl5.c1
    public long a() {
        return this.f365744e;
    }

    @Override // pl5.c1
    public n0 b() {
        String str = this.f365743d;
        if (str == null) {
            return null;
        }
        try {
            return n0.a(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @Override // pl5.c1
    public bm5.m c() {
        return this.f365745f;
    }
}
