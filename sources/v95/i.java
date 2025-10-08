package v95;

/* loaded from: classes10.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f380501d;

    public i(j jVar) {
        this.f380501d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f380501d;
        if (jVar.f380502a) {
            return;
        }
        jVar.f380503b.f200457r.setVisibility(0);
        jVar.f380503b.f200463x.setVisibility(4);
    }
}
