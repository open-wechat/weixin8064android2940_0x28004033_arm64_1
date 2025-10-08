package p71;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import h9.k;
import h9.n;
import java.io.IOException;
import java.util.concurrent.Future;
import kotlin.jvm.internal.m0;

/* loaded from: classes8.dex */
public final class d implements k {

    /* renamed from: a */
    public final /* synthetic */ i9.h f325570a;

    /* renamed from: b */
    public final /* synthetic */ i9.h f325571b;

    /* renamed from: c */
    public final /* synthetic */ f f325572c;

    public d(i9.h hVar, f fVar) {
        this.f325571b = hVar;
        this.f325572c = fVar;
        this.f325570a = hVar;
    }

    @Override // h9.k
    public int a(byte[] bArr, int i16, int i17) {
        return this.f325570a.a(bArr, i16, i17);
    }

    @Override // h9.k
    public long b(n nVar) throws IOException {
        long jB = this.f325571b.b(nVar);
        Uri uri = nVar.f259990a;
        String string = uri != null ? uri.toString() : null;
        m2.j("MicroMsg.AppBrand.CancellableCacheLogic", "open#DataSource, url: " + string, null);
        Future future = (Future) m0.c(this.f325572c.f325576c).remove(string);
        if (future != null) {
            m2.j("MicroMsg.AppBrand.CancellableCacheLogic", "open#DataSource, url: " + string + ", cancel cache, success: " + future.cancel(true), null);
        }
        return jB;
    }

    @Override // h9.k
    public void close() throws IOException {
        this.f325570a.close();
    }

    @Override // h9.k
    public Uri getUri() {
        return this.f325570a.getUri();
    }
}
