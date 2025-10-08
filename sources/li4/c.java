package li4;

import java.lang.ref.WeakReference;
import ji4.o0;
import mh4.l0;

/* loaded from: classes9.dex */
public final class c extends ci4.e {

    /* renamed from: g */
    public final WeakReference f298303g;

    /* renamed from: h */
    public final oh5.g f298304h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l0 config, WeakReference delegate) {
        super(config);
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f298303g = delegate;
        this.f298304h = oh5.h.a(new b(this));
    }

    @Override // ci4.e
    public ci4.h a() {
        return (i) ((oh5.n) this.f298304h).getValue();
    }

    @Override // ci4.e
    public void d() {
        i iVar = (i) ((oh5.n) this.f298304h).getValue();
        d dVar = (d) this.f298303g.get();
        iVar.f298311b = dVar != null ? ((o0) dVar).e() : null;
        ci4.i iVar2 = iVar.f298312c;
        if (iVar2 != null) {
            ((ci4.p) iVar2).w(false);
        }
    }
}
