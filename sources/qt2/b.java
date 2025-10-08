package qt2;

/* loaded from: classes10.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f339732d;

    public b(a aVar) {
        this.f339732d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        e75.e eVar = this.f339732d.C;
        eVar.getClass();
        try {
            eVar.f219588s = true;
            eVar.d();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("DragSelectTouchListener", th6, "forceDragStop err", new Object[0]);
        }
    }
}
