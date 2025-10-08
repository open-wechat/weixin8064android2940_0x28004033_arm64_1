package ci4;

import java.util.List;
import ph5.b0;

/* loaded from: classes9.dex */
public abstract class q implements j, n {

    /* renamed from: a, reason: collision with root package name */
    public final m f23943a;

    public q(m type) {
        kotlin.jvm.internal.o.g(type, "type");
        this.f23943a = type;
    }

    @Override // ci4.j
    public List getItems() {
        return b0.c(this);
    }

    @Override // ci4.n
    public m getType() {
        return this.f23943a;
    }
}
