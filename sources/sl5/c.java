package sl5;

import bm5.l;
import bm5.m;
import java.io.IOException;

/* loaded from: classes14.dex */
public class c extends am5.g {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f357274g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, boolean z16, m mVar, l lVar, j jVar) {
        super(z16, mVar, lVar);
        this.f357274g = jVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        tl5.d dVar;
        j jVar = this.f357274g;
        synchronized (jVar.f357305d) {
            dVar = jVar.f357315n;
        }
        jVar.i(true, dVar, -1L, null);
    }
}
