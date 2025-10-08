package androidx.fragment.app;

/* loaded from: classes12.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f6987d;

    public f(g gVar) {
        this.f6987d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f6987d;
        gVar.f6992a.endViewTransition(gVar.f6993b);
        gVar.f6994c.a();
    }
}
