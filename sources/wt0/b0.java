package wt0;

/* loaded from: classes8.dex */
public class b0 implements de5.h {

    /* renamed from: d */
    public final /* synthetic */ c0 f417000d;

    public b0(c0 c0Var) {
        this.f417000d = c0Var;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "AppBrandSimpleImageLoaderDownloadThread";
    }

    @Override // java.lang.Runnable
    public void run() {
        c0 c0Var = this.f417000d;
        c0.d(c0Var.f417005d, c0Var.f417006e, c0Var.f417010i);
        p pVar = c0Var.f417008g.f416997d;
        pVar.f417039a.post(new a0(this));
    }
}
