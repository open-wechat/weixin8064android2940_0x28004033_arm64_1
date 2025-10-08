package ag1;

/* loaded from: classes14.dex */
public final class q implements z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f3044a;

    public q(Object obj) {
        this.f3044a = obj;
    }

    @Override // ag1.z
    public void a(Object obj) {
        if (obj instanceof Runnable) {
            ((Runnable) obj).run();
        }
    }

    @Override // ag1.z
    public Object run() {
        return this.f3044a;
    }
}
