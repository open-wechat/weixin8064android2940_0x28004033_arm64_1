package ps2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.w3;

/* loaded from: classes3.dex */
public final class g implements w3 {

    /* renamed from: d */
    public final /* synthetic */ m f330538d;

    public g(m mVar) {
        this.f330538d = mVar;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        m2.j("MicroMsg.FTS.FTSHotSearchUIC", "onKeyboardHeight height:" + i16 + " isResized:" + z16, null);
        m mVar = this.f330538d;
        ((qs2.h) ((oh5.n) mVar.f330547f).getValue()).f339524e = i16;
        ft4.f fVarD3 = mVar.D3();
        if (fVarD3 != null) {
            fVarD3.v(new os2.c(i16));
        }
    }
}
