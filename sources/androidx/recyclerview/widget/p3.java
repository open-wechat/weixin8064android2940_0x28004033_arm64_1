package androidx.recyclerview.widget;

/* loaded from: classes14.dex */
public class p3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f7872d;

    public p3(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f7872d = staggeredGridLayoutManager;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f7872d.n();
    }
}
