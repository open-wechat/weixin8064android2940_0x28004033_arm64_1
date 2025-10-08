package hb5;

/* loaded from: classes11.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f260487d;

    public g(String str) {
        this.f260487d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        g.b.b("async look up send", new Object[0]);
        j.b(this.f260487d, j.f260490b.f260475i, false, true);
    }
}
