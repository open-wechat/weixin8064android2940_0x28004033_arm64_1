package e45;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;

/* loaded from: classes7.dex */
public final class n extends i10.i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // i10.i
    public cn.a J3() {
        return new ux4.g();
    }

    @Override // i10.i
    public String K3() {
        String strK = ((ux4.g) O3()).k();
        return strK == null ? "" : strK;
    }

    @Override // i10.i
    public boolean S3(y25.c action) {
        kotlin.jvm.internal.o.g(action, "action");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((d1) d05.z.f207384a.a(activity).a(d1.class)).L3(action);
        return true;
    }

    @Override // i10.i
    public void V3(String toUser) {
        rn0.q qVarU;
        kotlin.jvm.internal.o.g(toUser, "toUser");
        if (x8.K0(P3()) || (qVarU = rn0.q.u(P3())) == null) {
            return;
        }
        ux4.g gVar = (ux4.g) O3();
        long j16 = gVar.getLong(gVar.f25376d + 0);
        ux4.g gVar2 = (ux4.g) O3();
        Object obj = com.tencent.mm.pluginsdk.model.app.t0.K(qVarU, "", "", toUser, "", null, null, "", "", new g73.a(j16, gVar2.getString(gVar2.f25376d + 1))).second;
        if (obj != null) {
            MsgRetransmitUI.G6(toUser, (Long) obj);
        }
    }
}
