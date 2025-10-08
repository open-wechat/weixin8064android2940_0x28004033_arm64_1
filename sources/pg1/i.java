package pg1;

/* loaded from: classes7.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Runnable f326995d;

    /* renamed from: e */
    public final /* synthetic */ int f326996e;

    /* renamed from: f */
    public final /* synthetic */ k f326997f;

    public i(k kVar, Runnable runnable, int i16) {
        this.f326997f = kVar;
        this.f326995d = runnable;
        this.f326996e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f326997f.c(this.f326995d, this.f326996e - 1);
    }
}
