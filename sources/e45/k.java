package e45;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.chatting.dc;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;

/* loaded from: classes7.dex */
public final class k extends i10.i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // i10.i
    public cn.a J3() {
        return new ux4.d();
    }

    @Override // i10.i
    public String K3() {
        String strK = ((ux4.d) O3()).k();
        return strK == null ? "" : strK;
    }

    @Override // i10.i
    public boolean S3(y25.c action) {
        kotlin.jvm.internal.o.g(action, "action");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((d1) d05.z.f207384a.a(activity).a(d1.class)).J3(P3(), dc.d(action.f428831b));
        return true;
    }

    @Override // i10.i
    public void V3(String toUser) {
        kotlin.jvm.internal.o.g(toUser, "toUser");
        if (x8.K0(P3())) {
            return;
        }
        m2.j("MicroMsg.ForwardFinderLiveUIC", "transfer finder name card to %s", toUser);
        rn0.q qVarU = rn0.q.u(P3());
        if (qVarU != null) {
            ux4.d dVar = (ux4.d) O3();
            long j16 = dVar.getLong(dVar.f25376d + 0);
            ux4.d dVar2 = (ux4.d) O3();
            Object obj = com.tencent.mm.pluginsdk.model.app.t0.K(qVarU, "", "", toUser, "", null, null, "", "", new g73.a(j16, dVar2.getString(dVar2.f25376d + 1))).second;
            if (obj != null) {
                MsgRetransmitUI.G6(toUser, (Long) obj);
            }
        }
    }
}
