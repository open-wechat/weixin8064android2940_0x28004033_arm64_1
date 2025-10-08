package l8;

/* loaded from: classes15.dex */
public class b implements g8.m {

    /* renamed from: a */
    public final /* synthetic */ c f296477a;

    public b(c cVar, a aVar) {
        this.f296477a = cVar;
    }

    @Override // g8.m
    public boolean b() {
        return true;
    }

    @Override // g8.m
    public long c(long j16) {
        c cVar = this.f296477a;
        if (j16 == 0) {
            return cVar.f296479b;
        }
        long j17 = (cVar.f296481d.f296526i * j16) / 1000000;
        long j18 = cVar.f296480c;
        long j19 = cVar.f296479b;
        long j26 = (((j17 * (j18 - j19)) / cVar.f296483f) - 30000) + j19;
        if (j26 >= j19) {
            j19 = j26;
        }
        return j19 >= j18 ? j18 - 1 : j19;
    }

    @Override // g8.m
    public long g() {
        return (this.f296477a.f296483f * 1000000) / r0.f296481d.f296526i;
    }
}
