package h9;

import android.net.Uri;
import java.io.IOException;

/* loaded from: classes8.dex */
public final class k0 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final n f259975a;

    /* renamed from: b, reason: collision with root package name */
    public final k f259976b;

    /* renamed from: c, reason: collision with root package name */
    public final j0 f259977c;

    /* renamed from: d, reason: collision with root package name */
    public volatile Object f259978d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f259979e;

    /* renamed from: f, reason: collision with root package name */
    public volatile long f259980f;

    public k0(k kVar, Uri uri, int i16, j0 j0Var) {
        this.f259976b = kVar;
        this.f259975a = new n(uri, 1);
        this.f259977c = j0Var;
    }

    @Override // h9.e0
    public final void a() throws IOException {
        m mVar = new m(this.f259976b, this.f259975a);
        try {
            if (!mVar.f259987g) {
                mVar.f259984d.b(mVar.f259985e);
                mVar.f259987g = true;
            }
            this.f259978d = ((x8.g) this.f259977c).b(this.f259976b.getUri(), mVar);
        } finally {
            this.f259980f = mVar.f259989i;
            j9.d0.e(mVar);
        }
    }

    @Override // h9.e0
    public final boolean b() {
        return this.f259979e;
    }

    @Override // h9.e0
    public final void c() {
        this.f259979e = true;
    }
}
