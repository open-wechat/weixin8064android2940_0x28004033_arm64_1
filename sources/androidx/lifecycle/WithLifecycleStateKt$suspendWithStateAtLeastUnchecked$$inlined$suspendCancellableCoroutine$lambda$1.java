package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;

@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001\u00a8\u0006\u0002\u00b8\u0006\u0000"}, d2 = {"androidx/lifecycle/WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1", "Landroidx/lifecycle/v;", "lifecycle-runtime-ktx_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes4.dex */
public final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$$inlined$suspendCancellableCoroutine$lambda$1 implements v {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f7269d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f7270e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f7271f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f7272g;

    public WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$$inlined$suspendCancellableCoroutine$lambda$1(kotlinx.coroutines.q qVar, o oVar, n nVar, di5.a aVar, boolean z16, kotlinx.coroutines.o0 o0Var) {
        this.f7269d = qVar;
        this.f7270e = oVar;
        this.f7271f = nVar;
        this.f7272g = aVar;
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, m event) {
        Object objM311constructorimpl;
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(event, "event");
        int i16 = l.f7309a[this.f7271f.ordinal()];
        m mVar = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : m.ON_RESUME : m.ON_START : m.ON_CREATE;
        kotlinx.coroutines.q qVar = this.f7269d;
        o oVar = this.f7270e;
        if (event != mVar) {
            if (event == m.ON_DESTROY) {
                oVar.c(this);
                s sVar = new s();
                Result.Companion companion = Result.INSTANCE;
                ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(ResultKt.createFailure(sVar)));
                return;
            }
            return;
        }
        oVar.c(this);
        di5.a aVar = this.f7272g;
        try {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(aVar.invoke());
        } catch (Throwable th6) {
            Result.Companion companion3 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        ((kotlinx.coroutines.r) qVar).resumeWith(objM311constructorimpl);
    }
}
