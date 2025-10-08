package ef4;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class p3 implements com.tencent.mm.ui.widget.dialog.e2 {

    /* renamed from: a */
    public final /* synthetic */ z3 f221063a;

    public p3(z3 z3Var) {
        this.f221063a = z3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.e2
    public final void onDismiss() {
        vc5.g.c("WeCoinSubscribePanel", "dialog on dismiss");
        z3 z3Var = this.f221063a;
        if (z3Var.f221149q == null) {
            vc5.g.c("WeCoinSubscribePanel", "continuation == null)");
            return;
        }
        if (z3Var.f221150r) {
            return;
        }
        vc5.g.c("WeCoinSubscribePanel", "dialog dismiss & cancel");
        Continuation continuation = z3Var.f221149q;
        if (continuation != null) {
            continuation.resumeWith(Result.m311constructorimpl(null));
        }
        z3Var.f221149q = null;
    }
}
