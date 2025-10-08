package d4;

/* loaded from: classes11.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f4.a f208057d;

    /* renamed from: e */
    public final /* synthetic */ Object f208058e;

    public r(s sVar, f4.a aVar, Object obj) {
        this.f208057d = aVar;
        this.f208058e = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f208057d.accept(this.f208058e);
    }
}
