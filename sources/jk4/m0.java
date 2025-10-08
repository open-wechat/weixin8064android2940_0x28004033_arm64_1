package jk4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.w3;

/* loaded from: classes3.dex */
public final class m0 implements w3 {

    /* renamed from: d */
    public final /* synthetic */ o0 f280743d;

    public m0(o0 o0Var) {
        this.f280743d = o0Var;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        m2.j(d05.o.TAG, "onKeyboardHeight height:" + i16 + " isResized:" + z16, null);
        ft4.f fVarD3 = this.f280743d.D3();
        if (fVarD3 != null) {
            fVarD3.v(new qh4.a(i16, z16));
        }
    }
}
