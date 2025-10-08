package u74;

import oh5.f0;

/* loaded from: classes9.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g f370783d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(0);
        this.f370783d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        Runnable runnable = (Runnable) this.f370783d.f370784d.get();
        if (runnable != null) {
            runnable.run();
        }
        return f0.f319900a;
    }
}
