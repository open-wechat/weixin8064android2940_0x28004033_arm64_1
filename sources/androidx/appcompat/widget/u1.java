package androidx.appcompat.widget;

/* loaded from: classes12.dex */
public class u1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SearchView f5586d;

    public u1(SearchView searchView) {
        this.f5586d = searchView;
    }

    @Override // java.lang.Runnable
    public void run() {
        k4.c cVar = this.f5586d.V;
        if (cVar == null || !(cVar instanceof k2)) {
            return;
        }
        cVar.c(null);
    }
}
