package jo1;

import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public final class e implements Callable {

    /* renamed from: d */
    public final /* synthetic */ f f281562d;

    public e(f fVar) {
        this.f281562d = fVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object objPeek = this.f281562d.f281563d.peek();
        kotlin.jvm.internal.o.d(objPeek);
        return ((d) objPeek).a();
    }
}
