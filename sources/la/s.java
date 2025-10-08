package la;

import java.lang.ref.ReferenceQueue;

/* loaded from: classes14.dex */
public final class s extends m {

    /* renamed from: n, reason: collision with root package name */
    public final ReferenceQueue f296957n;

    public s(z zVar, int i16, int i17) {
        super(zVar, i16, i17);
        this.f296957n = new ReferenceQueue();
    }

    @Override // la.m
    public void d() {
        while (this.f296957n.poll() != null) {
        }
    }

    @Override // la.m
    public void e() {
        a(this.f296957n);
    }

    @Override // la.m
    public m j() {
        return this;
    }
}
