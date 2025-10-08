package wa2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class f implements oj0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f390124a;

    public f(i iVar) {
        this.f390124a = iVar;
    }

    @Override // oj0.f
    public void a(long j16) {
        m2.j(this.f390124a.getTAG(), "reportReadCacheTime time: " + j16, null);
    }

    @Override // oj0.f
    public void b(long j16) {
        m2.j(this.f390124a.getTAG(), "reportDownloadTime time: " + j16, null);
    }
}
