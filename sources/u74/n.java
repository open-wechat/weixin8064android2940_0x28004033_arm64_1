package u74;

import oh5.f0;

/* loaded from: classes9.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o f370802d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar) {
        super(0);
        this.f370802d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        Runnable runnable = (Runnable) this.f370802d.f370803d.get();
        if (runnable != null) {
            runnable.run();
        }
        return f0.f319900a;
    }
}
