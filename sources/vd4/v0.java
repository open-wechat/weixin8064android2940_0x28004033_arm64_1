package vd4;

import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class v0 extends k2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f381138d;

    public v0(p1 p1Var) {
        this.f381138d = p1Var;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        m2.j("MicroMsg.VoIPRenderMgr", "onAppBackground: ", null);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        hd4.c cVarL;
        StringBuilder sb6 = new StringBuilder("render in onAppForeground: ");
        p1 p1Var = this.f381138d;
        sb6.append(p1Var.h());
        sb6.append(" || ");
        sb6.append(p1Var.g());
        m2.j("MicroMsg.VoIPRenderMgr", sb6.toString(), null);
        boolean z16 = false;
        if (str != null && wk5.n0.y(str, "com.tencent.mm", false)) {
            z16 = true;
        }
        if (!z16 || (cVarL = yc4.v.fa().l("CAMERA")) == null) {
            return;
        }
        cVarL.b(new u0(p1Var));
    }
}
