package ed1;

import android.content.Context;
import android.net.Uri;
import h9.k;
import h9.m0;
import h9.n;
import h9.q;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class a implements k {

    /* renamed from: a, reason: collision with root package name */
    public final c f220491a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f220492b;

    public a(Context context, m0 m0Var, c baseDataSource, q realDataSource, int i16, i iVar) {
        realDataSource = (i16 & 8) != 0 ? new q(context, m0Var, baseDataSource) : realDataSource;
        o.g(baseDataSource, "baseDataSource");
        o.g(realDataSource, "realDataSource");
        this.f220491a = baseDataSource;
        this.f220492b = realDataSource;
    }

    @Override // h9.k
    public int a(byte[] bArr, int i16, int i17) {
        return this.f220492b.a(bArr, i16, i17);
    }

    @Override // h9.k
    public long b(n nVar) {
        return this.f220492b.b(nVar);
    }

    @Override // h9.k
    public void close() {
        this.f220492b.close();
    }

    @Override // h9.k
    public Uri getUri() {
        return this.f220492b.getUri();
    }
}
