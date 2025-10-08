package dz0;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class u6 implements af4.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f217430a;

    public u6(kotlin.jvm.internal.h0 h0Var) {
        this.f217430a = h0Var;
    }

    @Override // af4.o
    public void a(int i16, int i17, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "#weCoinChargeDialog callback onFailed errorType=" + i16 + " errorCode=" + i17 + " errorMsg=" + str, null);
        kotlin.jvm.internal.h0 h0Var = this.f217430a;
        Continuation continuation = (Continuation) h0Var.f292782d;
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.FALSE, 0)));
        }
        h0Var.f292782d = null;
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "#weCoinChargeDialog callback onSuccess", null);
        kotlin.jvm.internal.h0 h0Var = this.f217430a;
        Continuation continuation = (Continuation) h0Var.f292782d;
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.TRUE, 0)));
        }
        h0Var.f292782d = null;
    }
}
