package kd5;

/* loaded from: classes10.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f288550d;

    public a(c cVar) {
        this.f288550d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f288550d.f288552a.cancel();
    }
}
