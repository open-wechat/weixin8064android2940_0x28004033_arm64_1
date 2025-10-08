package k03;

/* loaded from: classes13.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f285396d;

    /* renamed from: e */
    public final /* synthetic */ d f285397e;

    public c(d dVar, String str) {
        this.f285397e = dVar;
        this.f285396d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f285397e;
        b.a(dVar.f285400f, this.f285396d, dVar.f285399e);
    }
}
