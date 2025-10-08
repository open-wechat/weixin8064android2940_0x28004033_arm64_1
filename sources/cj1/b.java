package cj1;

/* loaded from: classes10.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f23987d;

    public b(e eVar) {
        this.f23987d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVar = this.f23987d;
        if (eVar.f23994b.isDiscovering()) {
            eVar.f23994b.cancelDiscovery();
        }
    }
}
