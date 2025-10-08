package b45;

import nt0.n8;
import wq4.qg0;

/* loaded from: classes4.dex */
public class b6 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p53.w0 f11992d;

    public b6(u5 u5Var, p53.w0 w0Var) {
        this.f11992d = w0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        qg0 qg0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendMsgMgr", "onSceneEnd() called with: errType = [" + i16 + "], errCode = [" + i17 + "], errMsg = [" + str + "], scene = [" + n1Var + "]", null);
        n8.e().s(n1Var.getType(), this);
        p53.w0 w0Var = this.f11992d;
        if (i16 != 0 || i17 != 0) {
            w0Var.a(i16, i17, null, null);
        } else {
            if (!(n1Var instanceof ox0.t) || (qg0Var = ((ox0.t) n1Var).f322964f) == null) {
                return;
            }
            w0Var.a(i16, i17, qg0Var.f408252d, qg0Var.f408253e.f181696a);
        }
    }
}
