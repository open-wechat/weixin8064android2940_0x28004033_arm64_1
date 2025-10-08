package ke;

import kotlin.Result;

/* loaded from: classes.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f288636d;

    public j0(kotlinx.coroutines.q qVar) {
        this.f288636d = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlinx.coroutines.q qVar = this.f288636d;
        if (((kotlinx.coroutines.r) qVar).m()) {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        }
    }
}
