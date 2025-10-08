package c72;

import android.view.View;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.tools.w3;

/* loaded from: classes13.dex */
public final class o0 implements w3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f20122d;

    public o0(y0 y0Var) {
        this.f20122d = y0Var;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        View view;
        y0 y0Var = this.f20122d;
        com.tencent.mm.sdk.platformtools.m2.j(y0Var.f20194b, "onKeyboardHeightChanged, height:" + i16 + ", isResized:" + z16 + ",editing:" + y0Var.f20193a.F, null);
        x xVar = y0Var.f20193a;
        if (!xVar.F || (view = y0Var.f20197e) == null) {
            return;
        }
        int iC = i16 + nk.c(xVar.A3());
        if (iC < 0) {
            iC = 0;
        }
        view.setPadding(0, 0, 0, iC);
    }
}
