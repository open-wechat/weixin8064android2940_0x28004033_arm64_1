package gl0;

/* loaded from: classes11.dex */
public final class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f254126d;

    public k1(String str) {
        this.f254126d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t tVar = t0.f254211j;
        t0.f254212k.i().collectPullUp(this.f254126d);
    }
}
