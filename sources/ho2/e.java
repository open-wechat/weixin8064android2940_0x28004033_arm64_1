package ho2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.e2;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;

/* loaded from: classes.dex */
public final class e implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f263774a;

    public e(h0 h0Var) {
        this.f263774a = h0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.e2
    public final void onDismiss() {
        m2.j("FinderLawLicensePopupView", "#dialog on dismiss", null);
        h0 h0Var = this.f263774a;
        Continuation continuation = (Continuation) h0Var.f292782d;
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        }
        h0Var.f292782d = null;
    }
}
