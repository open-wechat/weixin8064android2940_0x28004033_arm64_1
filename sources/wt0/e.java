package wt0;

/* loaded from: classes8.dex */
public class e implements de5.h {

    /* renamed from: d */
    public final /* synthetic */ f f417017d;

    public e(f fVar) {
        this.f417017d = fVar;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "AppBrandSimpleImageLoaderDownloadThread";
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f417017d;
        c0.d(fVar.f417020f, fVar.f417023i, fVar.f417019e.f416999f);
        o0.a aVar = fVar.f417021g;
        if (aVar != null) {
            try {
                aVar.apply(((k) fVar.f417019e.f416999f).b(fVar.f417020f.f417028b));
            } catch (Throwable unused) {
            }
        }
        fVar.c();
    }
}
