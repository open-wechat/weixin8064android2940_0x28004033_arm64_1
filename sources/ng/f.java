package ng;

import android.view.Choreographer;

/* loaded from: classes8.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g f311008d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(0);
        this.f311008d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        g gVar = this.f311008d;
        synchronized (gVar.f310996f) {
            gVar.f311012n = Choreographer.getInstance();
            if (gVar.f310997g) {
                Choreographer choreographer = gVar.f311012n;
                kotlin.jvm.internal.o.d(choreographer);
                choreographer.postFrameCallback(gVar.f311013o);
            }
        }
        return oh5.f0.f319900a;
    }
}
