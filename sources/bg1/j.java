package bg1;

/* loaded from: classes14.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f15457d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f15458e;

    public j(e eVar, int i16) {
        this.f15458e = eVar;
        this.f15457d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        zf1.b bVar = this.f15458e.Q;
        if (bVar != null) {
            ((jg1.c) bVar).a(this.f15457d);
        }
    }
}
