package li4;

import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f298306d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar) {
        super(0);
        this.f298306d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f298306d;
        return new c(new e(hVar), (WeakReference) ((oh5.n) hVar.f298308d).getValue());
    }
}
