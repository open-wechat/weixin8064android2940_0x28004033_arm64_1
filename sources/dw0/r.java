package dw0;

/* loaded from: classes7.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f216712d;

    public r(p pVar) {
        this.f216712d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        p pVar = this.f216712d;
        pVar.doScene(pVar.dispatcher(), pVar.f216690d);
    }
}
