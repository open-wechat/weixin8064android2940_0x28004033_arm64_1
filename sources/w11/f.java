package w11;

import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class f implements a {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f388297a;

    public f(e21.b bVar) {
        this.f388297a = new WeakReference(bVar);
    }

    @Override // w11.a
    public void invalidate() {
        e21.b bVar = (e21.b) this.f388297a.get();
        if (bVar == null) {
            return;
        }
        bVar.b();
    }
}
