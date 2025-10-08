package au0;

/* loaded from: classes9.dex */
public final class j implements e {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.u0 f9214d;

    public j(com.tencent.mm.modelbase.u0 onSceneEnd) {
        kotlin.jvm.internal.o.g(onSceneEnd, "onSceneEnd");
        this.f9214d = onSceneEnd;
    }

    public int hashCode() {
        return this.f9214d.hashCode();
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        g event = (g) obj;
        kotlin.jvm.internal.o.g(event, "event");
        if (event.f9196a == f.f9194e) {
            this.f9214d.onSceneEnd(event.f9197b, event.f9198c, event.f9199d, event.f9200e);
        }
    }
}
