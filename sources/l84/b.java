package l84;

import oh5.f0;

/* loaded from: classes9.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c f296685d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(0);
        this.f296685d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        Runnable runnable = (Runnable) this.f296685d.f296692d.get();
        if (runnable != null) {
            runnable.run();
        }
        return f0.f319900a;
    }
}
