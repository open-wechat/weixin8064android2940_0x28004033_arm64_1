package e45;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.chatting.dc;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import com.tencent.wework.api.IWWAPI;

/* loaded from: classes7.dex */
public final class m extends i10.i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // i10.i
    public cn.a J3() {
        return new ux4.f();
    }

    @Override // i10.i
    public String K3() {
        String strK = ((ux4.f) O3()).k();
        return strK == null ? "" : strK;
    }

    @Override // i10.i
    public boolean S3(y25.c action) {
        kotlin.jvm.internal.o.g(action, "action");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d1 d1Var = (d1) d05.z.f207384a.a(activity).a(d1.class);
        IWWAPI.WWAppType wWAppTypeD = dc.d(action.f428831b);
        d1Var.getClass();
        dc.r(d1Var.getActivity(), d1Var.getString(R.string.ifb), wWAppTypeD);
        return true;
    }

    @Override // i10.i
    public void V3(String toUser) {
        rn0.q qVarU;
        kotlin.jvm.internal.o.g(toUser, "toUser");
        if (x8.K0(P3()) || (qVarU = rn0.q.u(P3())) == null) {
            return;
        }
        ux4.f fVar = (ux4.f) O3();
        long j16 = fVar.getLong(fVar.f25376d + 0);
        ux4.f fVar2 = (ux4.f) O3();
        Object obj = com.tencent.mm.pluginsdk.model.app.t0.K(qVarU, "", "", toUser, "", null, null, "", "", new g73.a(j16, fVar2.getString(fVar2.f25376d + 1))).second;
        if (obj != null) {
            MsgRetransmitUI.G6(toUser, (Long) obj);
        }
    }
}
