package u32;

import android.content.Context;
import com.tencent.mm.plugin.finder.feed.ui.commentimage.FinderCommentImageFlowUI;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.tools.m4;

/* loaded from: classes2.dex */
public final class t0 implements m4 {

    /* renamed from: a */
    public final /* synthetic */ w0 f369486a;

    /* renamed from: b */
    public final /* synthetic */ c75.s0 f369487b;

    public t0(w0 w0Var, c75.s0 s0Var) {
        this.f369486a = w0Var;
        this.f369487b = s0Var;
    }

    @Override // com.tencent.mm.ui.tools.m4
    public final void a() {
        h52.n nVar = this.f369486a.f369525g;
        boolean z16 = true;
        if (!nVar.f259143f && ((h52.x) ((oh5.n) nVar.f259147j).getValue()).f259165i != 1) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        Context context = this.f369487b.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        BaseMvvmActivity baseMvvmActivityA = lb3.a.a(context);
        if (baseMvvmActivityA == null) {
            return;
        }
        if (baseMvvmActivityA instanceof FinderCommentImageFlowUI) {
            ((FinderCommentImageFlowUI) baseMvvmActivityA).V6();
        } else {
            baseMvvmActivityA.finish();
        }
    }
}
