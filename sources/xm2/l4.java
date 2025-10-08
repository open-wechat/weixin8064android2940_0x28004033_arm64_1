package xm2;

import java.io.IOException;
import java.util.List;
import wq4.q04;

/* loaded from: classes4.dex */
public final class l4 implements l65.k {

    /* renamed from: a, reason: collision with root package name */
    public final String f425033a;

    /* renamed from: b, reason: collision with root package name */
    public fo.d f425034b;

    public l4(q04 media) {
        kotlin.jvm.internal.o.g(media, "media");
        this.f425033a = "MicroMsg.FinderVideoThumbFetcherFactory";
        fo.d dVar = new fo.d();
        this.f425034b = dVar;
        try {
            dVar.setDataSource(media.getString(0));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(this.f425033a, e16, "", new Object[0]);
        }
    }

    @Override // l65.k
    public void a(List times, di5.p callback) {
        kotlin.jvm.internal.o.g(times, "times");
        kotlin.jvm.internal.o.g(callback, "callback");
        ah0.v.K("FinderNormalVideoThumbFetcher_requestFrames", true, new k4(times, this, callback));
    }

    @Override // l65.k
    public void b(long j16) {
    }

    @Override // l65.k
    public void destroy() throws IOException {
        try {
            fo.d dVar = this.f425034b;
            if (dVar != null) {
                dVar.release();
            }
            this.f425034b = null;
        } catch (Exception unused) {
        }
    }

    @Override // l65.k
    public void setSize(int i16, int i17) {
    }
}
