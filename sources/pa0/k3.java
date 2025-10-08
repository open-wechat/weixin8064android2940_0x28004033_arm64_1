package pa0;

import f74.a5;
import java.util.concurrent.CopyOnWriteArraySet;
import vj.w8;

@cv4.b
/* loaded from: classes9.dex */
public final class k3 extends bv4.w implements w8 {

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet f326006d = new CopyOnWriteArraySet();

    /* renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArraySet f326007e = new CopyOnWriteArraySet();

    /* renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArraySet f326008f;

    public k3() {
        new CopyOnWriteArraySet();
        this.f326008f = new CopyOnWriteArraySet();
    }

    public void aa(a5 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f326006d.add(listener);
    }

    public boolean da(a5 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        return this.f326006d.remove(listener);
    }
}
