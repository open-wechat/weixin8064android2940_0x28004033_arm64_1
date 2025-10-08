package bq4;

import com.tencent.mm.pluginsdk.model.c3;
import com.tencent.mm.pluginsdk.model.i0;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes6.dex */
public final class n implements t1 {

    /* renamed from: a */
    public final /* synthetic */ s f17431a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.pluginsdk.ui.otherway.u f17432b;

    public n(s sVar, com.tencent.mm.pluginsdk.ui.otherway.u uVar) {
        this.f17431a = sVar;
        this.f17432b = uVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        i0 i0Var;
        c3 c3Var = this.f17431a.f17409a.f178988k;
        if (c3Var == null || (i0Var = c3Var.f178972c) == null) {
            return;
        }
        ((y60.f) i0Var).a(false, this.f17432b);
    }
}
