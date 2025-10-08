package my2;

import com.tencent.ilink.IlinkContext;
import com.tencent.mm.app.l2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class z implements l2 {
    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        f0 f0Var = f0.f307728a;
        m2.j("MicroMsg.ILinkInitMgr", "iLink onAppBackground:" + str, null);
        IlinkContext.getInstance().foregroundChanged(false);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        f0 f0Var = f0.f307728a;
        m2.j("MicroMsg.ILinkInitMgr", "iLink onAppForeground:" + str, null);
        IlinkContext.getInstance().foregroundChanged(true);
    }
}
