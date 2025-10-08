package y42;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class x0 extends o {
    @Override // y42.k
    public void m() {
        FinderJumpInfo finderJumpInfo;
        NativeInfo native_info;
        String necessary_params;
        l0 l0Var = this.f429587b;
        if (l0Var == null || (finderJumpInfo = l0Var.f429607a) == null || (native_info = finderJumpInfo.getNative_info()) == null) {
            return;
        }
        if (!(native_info.getNative_type() == 25)) {
            native_info = null;
        }
        if (native_info == null || (necessary_params = native_info.getNecessary_params()) == null) {
            return;
        }
        try {
            mh4.v0 v0Var = (mh4.v0) bv4.n0.c(mh4.v0.class);
            int iOptInt = new lf0.g(necessary_params).optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
            lf0.g gVar = new lf0.g();
            gVar.h("necessaryParams", necessary_params);
            ((sb0.w1) v0Var).Ma(iOptInt, 14, gVar);
        } catch (Exception unused) {
        }
    }

    @Override // y42.k
    public int q() {
        return 1;
    }
}
