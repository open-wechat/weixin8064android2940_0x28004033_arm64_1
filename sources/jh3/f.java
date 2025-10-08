package jh3;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f280043d;

    public f(j jVar) {
        this.f280043d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f280043d;
        jVar.f280049a = qo4.b.e(jVar.f280051c.getContext());
        y yVar = jVar.f280052d;
        if (yVar != null) {
            yVar.f280073o = jVar.f280049a;
        }
    }
}
