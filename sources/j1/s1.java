package j1;

import android.view.Choreographer;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes12.dex */
public final class s1 implements Choreographer.FrameCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f275786d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f275787e;

    public s1(kotlinx.coroutines.q qVar, di5.l lVar) {
        this.f275786d = qVar;
        this.f275787e = lVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j16) {
        Object objM311constructorimpl;
        t1 t1Var = t1.f275795d;
        di5.l lVar = this.f275787e;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(lVar.invoke(Long.valueOf(j16)));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        ((kotlinx.coroutines.r) this.f275786d).resumeWith(objM311constructorimpl);
    }
}
