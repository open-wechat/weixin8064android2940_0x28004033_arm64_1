package androidx.compose.ui.platform;

import android.view.Choreographer;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes8.dex */
public final class l1 implements Choreographer.FrameCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f6293d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f6294e;

    public l1(kotlinx.coroutines.q qVar, m1 m1Var, di5.l lVar) {
        this.f6293d = qVar;
        this.f6294e = lVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j16) {
        Object objM311constructorimpl;
        di5.l lVar = this.f6294e;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(lVar.invoke(Long.valueOf(j16)));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        ((kotlinx.coroutines.r) this.f6293d).resumeWith(objM311constructorimpl);
    }
}
