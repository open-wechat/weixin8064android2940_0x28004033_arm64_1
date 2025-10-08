package tw0;

/* loaded from: classes13.dex */
public abstract class b implements m {

    /* renamed from: a, reason: collision with root package name */
    public String f367406a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f367407b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f367408c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f367409d;

    public b(String bizUsername) {
        kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
        this.f367406a = bizUsername;
    }

    public void a() {
        this.f367409d = true;
    }

    public String b() {
        return String.valueOf(hashCode());
    }

    public final void c(nw0.f netScene) {
        kotlin.jvm.internal.o.g(netScene, "netScene");
        netScene.f314853f = new a(this, netScene.f314853f, netScene);
        netScene.a(nw0.b.f314845a);
    }
}
