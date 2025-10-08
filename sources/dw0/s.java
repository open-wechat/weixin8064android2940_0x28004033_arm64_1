package dw0;

/* loaded from: classes7.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f216717d;

    public s(p pVar) {
        this.f216717d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        p pVar = this.f216717d;
        pVar.doScene(pVar.dispatcher(), pVar.f216690d);
    }
}
