package ft2;

/* loaded from: classes10.dex */
public class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f233530d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w0 f233531e;

    public v0(w0 w0Var, boolean z16) {
        this.f233531e = w0Var;
        this.f233530d = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        h hVar = this.f233531e.f233536d;
        j jVar = hVar.f233418n;
        jVar.f233446g.remove(hVar);
        jVar.f233444e++;
        jVar.i();
        if (this.f233530d) {
            jVar.f233440a.d(hVar.f233411d, hVar.f233416i, 12288, null, true, -1, hVar.f233417m);
        }
    }
}
