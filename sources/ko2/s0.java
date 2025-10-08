package ko2;

import com.tencent.mm.ui.widget.dialog.e2;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s0 implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f292700a;

    public s0(kotlin.jvm.internal.h0 h0Var) {
        this.f292700a = h0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.e2
    public final void onDismiss() {
        kotlin.jvm.internal.h0 h0Var = this.f292700a;
        Continuation continuation = (Continuation) h0Var.f292782d;
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        }
        h0Var.f292782d = null;
    }
}
