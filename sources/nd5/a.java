package nd5;

/* loaded from: classes15.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f310507d;

    public a(c cVar) {
        this.f310507d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f310507d.f310509a.cancel();
    }
}
