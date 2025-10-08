package q82;

/* loaded from: classes14.dex */
public abstract class q implements b {

    /* renamed from: d, reason: collision with root package name */
    public final b f333673d;

    public q(b bVar) {
        this.f333673d = bVar;
    }

    @Override // q82.b
    public void v0(String songUniqueId) {
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        b bVar = this.f333673d;
        if (bVar != null) {
            bVar.v0(songUniqueId);
        }
    }

    @Override // q82.b
    public void w1(String songUniqueId) {
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        b bVar = this.f333673d;
        if (bVar != null) {
            bVar.w1(songUniqueId);
        }
    }
}
